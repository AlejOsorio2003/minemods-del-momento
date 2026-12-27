# MineMods del momento

Instancia de **Prism Launcher** para Minecraft **26.4.1** con **Fabric Loader 0.20.1**.
Los mods se sincronizan solos desde este repo cada vez que abres el juego (con [packwiz](https://packwiz.infra.link/)).

## Mods

| Mod | Versión | Origen |
|-----|---------|--------|
| Fabric API | 0.170.1+26.4.1 | Modrinth |
| Essential | 1.5.3 | Modrinth (solo cliente) |
| Sound Mimic | 1.0.3 (porteado a 26.4.1) | este repo (`pack/mods/`) |
| Void Draw | 1.6.0+26.4.1 | este repo (`pack/mods/`) |

## Instalación en Prism Launcher

1. Descarga [`MineMods-del-momento-prism.zip`](https://github.com/AlejOsorio2003/minemods-del-momento/raw/main/MineMods-del-momento-prism.zip).
2. En Prism: **Add Instance → Import** y elige el zip, o pega directamente esta URL:
   `https://github.com/AlejOsorio2003/minemods-del-momento/raw/main/MineMods-del-momento-prism.zip`
3. Abre la instancia. Antes de arrancar Minecraft aparece la ventana de packwiz, que descarga o actualiza los mods.

Requisitos: Prism Launcher 9 o posterior y **Java 25**. Prism puede descargarlo solo: *Settings → Java → Auto-detect / Download*.

## Actualizar el pack (para quien mantiene el repo)

1. Agrega, quita o reemplaza archivos en `pack/mods/`:
   - un mod que esté en Modrinth: crea un `nombre.pw.toml` (mira `fabric-api.pw.toml` como ejemplo);
   - un jar propio o porteado: copia el `.jar` directamente (solo si su licencia permite redistribuirlo).
2. Ejecuta `python tools/build.py 1.0.1` (sube la versión).
3. Haz commit y push. Los jugadores reciben los cambios la próxima vez que abran el juego.

## Estructura

```
pack/              packwiz pack (pack.toml, index.toml, mods/)
prism-instance/    plantilla de la instancia de Prism (origen del zip)
tools/build.py     regenera el índice, los hashes y el zip
licenses/          licencias de los componentes redistribuidos
```

## Licencias

Sound Mimic (felixxx_luar), Void Draw y packwiz-installer-bootstrap se distribuyen bajo la licencia MIT; los textos están en `licenses/`.
Fabric API y Essential no están en el repo: se descargan desde Modrinth.
