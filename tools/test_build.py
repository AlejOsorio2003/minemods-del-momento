"""Tests de tools/build.py.  Uso: python tools/test_build.py"""
import os
import pathlib
import sys
import tempfile
import time
import unittest
import zipfile

sys.path.insert(0, str(pathlib.Path(__file__).resolve().parent))
import build  # noqa: E402


def make_instance(root: pathlib.Path) -> pathlib.Path:
    inst = root / "inst"
    (inst / "minecraft").mkdir(parents=True)
    (inst / "instance.cfg").write_bytes(b"[General]\nname=Test\n")
    (inst / "mmc-pack.json").write_bytes(b"{}\n")
    (inst / "minecraft" / "bootstrap.jar").write_bytes(b"PK fake jar bytes")
    return inst


def touch_all(inst: pathlib.Path, when: float) -> None:
    for f in inst.rglob("*"):
        if f.is_file():
            os.utime(f, (when, when))


class DeterministicZipTest(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory()
        self.root = pathlib.Path(self.tmp.name)
        self.inst = make_instance(self.root)

    def tearDown(self):
        self.tmp.cleanup()

    def build(self, name: str) -> bytes:
        out = self.root / name
        build.build_zip(self.inst, out)
        return out.read_bytes()

    def test_same_content_gives_identical_bytes_even_if_mtimes_change(self):
        touch_all(self.inst, time.time() - 86400 * 30)
        first = self.build("a.zip")
        touch_all(self.inst, time.time())
        second = self.build("b.zip")
        self.assertEqual(first, second)

    def test_changed_content_gives_a_different_zip(self):
        first = self.build("a.zip")
        (self.inst / "instance.cfg").write_bytes(b"[General]\nname=Otro\n")
        second = self.build("b.zip")
        self.assertNotEqual(first, second)

    def test_entries_use_fixed_date_and_normal_permissions(self):
        self.build("a.zip")
        with zipfile.ZipFile(self.root / "a.zip") as z:
            infos = z.infolist()
            self.assertEqual([i.filename for i in infos],
                             ["instance.cfg", "minecraft/bootstrap.jar", "mmc-pack.json"])
            for i in infos:
                self.assertEqual(i.date_time, build.ZIP_DATE)
                self.assertEqual(i.external_attr, 0o100644 << 16)
                self.assertEqual(i.compress_type, zipfile.ZIP_DEFLATED)
            self.assertEqual(z.read("minecraft/bootstrap.jar"), b"PK fake jar bytes")


if __name__ == "__main__":
    unittest.main(verbosity=2)
