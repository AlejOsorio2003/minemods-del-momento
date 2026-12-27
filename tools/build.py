"""Regenera pack/index.toml, el hash de pack/pack.toml y el zip importable en Prism.

Uso (desde la raiz del repo):  python tools/build.py [version]

Ejecutalo cada vez que agregues, quites o cambies un archivo dentro de pack/.
"""
import hashlib
import pathlib
import sys
import zipfile

ROOT = pathlib.Path(__file__).resolve().parent.parent
PACK = ROOT / "pack"
INSTANCE = ROOT / "prism-instance"
ZIP_OUT = ROOT / "MineMods-del-momento-prism.zip"

PACK_NAME = "MineMods del momento"
AUTHOR = "AlejOsorio2003"
MINECRAFT = "26.4.1"
FABRIC = "0.20.1"


def sha256(path: pathlib.Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def build_index() -> str:
    lines = ['hash-format = "sha256"', ""]
    for f in sorted(PACK.rglob("*")):
        if not f.is_file() or f.name in ("pack.toml", "index.toml"):
            continue
        rel = f.relative_to(PACK).as_posix()
        lines.append("[[files]]")
        lines.append(f'file = "{rel}"')
        lines.append(f'hash = "{sha256(f)}"')
        if rel.endswith(".pw.toml"):
            lines.append("metafile = true")
        lines.append("")
    index = PACK / "index.toml"
    index.write_text("\n".join(lines), encoding="utf-8", newline="\n")
    return sha256(index)


def current_version() -> str:
    pack = PACK / "pack.toml"
    if pack.exists():
        for line in pack.read_text(encoding="utf-8").splitlines():
            if line.startswith("version"):
                return line.split("=", 1)[1].strip().strip('"')
    return "1.0.0"


def write_pack(index_hash: str, version: str) -> None:
    text = f'''name = "{PACK_NAME}"
author = "{AUTHOR}"
version = "{version}"
pack-format = "packwiz:1.1.0"

[index]
file = "index.toml"
hash-format = "sha256"
hash = "{index_hash}"

[versions]
minecraft = "{MINECRAFT}"
fabric = "{FABRIC}"
'''
    (PACK / "pack.toml").write_text(text, encoding="utf-8", newline="\n")


def build_zip() -> None:
    with zipfile.ZipFile(ZIP_OUT, "w", zipfile.ZIP_DEFLATED) as z:
        for f in sorted(INSTANCE.rglob("*")):
            if f.is_file():
                z.write(f, f.relative_to(INSTANCE).as_posix())


if __name__ == "__main__":
    version = sys.argv[1] if len(sys.argv) > 1 else current_version()
    write_pack(build_index(), version)
    build_zip()
    print(f"pack.toml v{version} e index.toml regenerados; zip: {ZIP_OUT.name}")
