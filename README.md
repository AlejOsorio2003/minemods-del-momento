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
| MineMods Extras | 1.2.0 | este repo (código en `extras-mod/`) |

## Instalación en Prism Launcher

1. Descarga [`MineMods-del-momento-prism.zip`](https://github.com/AlejOsorio2003/minemods-del-momento/raw/main/MineMods-del-momento-prism.zip).
2. En Prism: **Add Instance → Import** y elige el zip, o pega directamente esta URL:
   `https://github.com/AlejOsorio2003/minemods-del-momento/raw/main/MineMods-del-momento-prism.zip`
   > ⚠️ Usa exactamente esa URL, con `/raw/`. Si copias la dirección del navegador al abrir el archivo en GitHub (`/blob/`), Prism recibe una página web en lugar del zip y muestra *"No se pudo abrir el archivo zip del modpack proporcionado"*.
3. Abre la instancia. Antes de arrancar Minecraft aparece la ventana de packwiz, que descarga o actualiza los mods.

Requisitos: Prism Launcher 9 o posterior y **Java 25**. Prism puede descargarlo solo: *Settings → Java → Auto-detect / Download*.

## MineMods Extras

Mod propio del pack que ajusta Sound Mimic y Void Draw:

- **Inmortalidad mientras grabas o pintas.** Con la pantalla de grabación (Sound Mimic) o la de pintar (Void Draw) abierta no recibes daño. `/kill` y caer al vacío siguen funcionando.
- **Lluvia y explosiones se pueden grabar.** Sound Mimic las ignoraba por "spam" (`weather.*`, `entity.generic.explode`).
- **Discos de música se pueden grabar, hasta 30 s.** El resto de sonidos sigue con los 6 s de Sound Mimic. El disco de referencia se carga 30 s para escucharlo y comparar, y tu grabación sustituye a la canción entera. Las grabaciones largas (~1,3 MB) viajan divididas en varios paquetes (Fabric API).
- **Menos exigencia de parecido.** Por defecto basta un 25 % de parecido (Sound Mimic trae 50 %).

Se configura en `config/minemods-extras.properties`, que se crea al abrir el juego:

```properties
passThreshold=25.0          # % de parecido necesario (0-100)
requireMatch=true           # false = cualquier grabación que se oiga aprueba
invulnerableWhileBusy=true  # sin daño mientras grabas o pintas
recordDiscs=true            # permitir grabar discos
```

**Quién manda en cada opción:**

| Opción | La decide |
|--------|-----------|
| `requireMatch`, `passThreshold` | **Quien hospeda la partida.** El servidor se las impone a todos al conectarse; al salir, cada uno vuelve a las suyas (en un solo jugador mandas tú). |
| `invulnerableWhileBusy` | Quien hospeda la partida. |
| `recordDiscs` | Cada jugador en su PC. |

Estos valores de parecido reemplazan a `passThreshold` y `requireMatch` de `soundmimic.properties`. Para volver a ignorar un sonido concreto, añádelo a `ignoredSounds` en `config/soundmimic.properties` (por ejemplo `ignoredSounds=weather.*`).

Compilar (necesita JDK 25): `cd extras-mod && ./gradlew build` y copiar `build/libs/minemods-extras-*.jar` a `pack/mods/`.

## Si aparece "Server returned HTTP response code: 403"

La API de GitHub limita a 60 consultas por hora sin sesión. Las instancias importadas desde el 27-12-2026 ya no la usan: la versión de packwiz-installer sale de `bootstrap/packwiz-installer-release.json`. Si importaste antes, vuelve a importar la instancia, o en *Edit → Settings → Custom commands* añade `--bootstrap-update-url https://raw.githubusercontent.com/AlejOsorio2003/minemods-del-momento/main/bootstrap/packwiz-installer-release.json` después de `packwiz-installer-bootstrap.jar`.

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
bootstrap/         versión fija de packwiz-installer (evita el límite de la API de GitHub)
tools/build.py     regenera el índice, los hashes y el zip (reproducible: mismo contenido, mismos bytes)
tools/test_build.py  tests de build.py (python tools/test_build.py)
extras-mod/        código fuente de MineMods Extras (Fabric Loom)
licenses/          licencias de los componentes redistribuidos
```

## Licencias

Sound Mimic (felixxx_luar), Void Draw, MineMods Extras y packwiz-installer-bootstrap se distribuyen bajo la licencia MIT; los textos están en `licenses/`.
Fabric API y Essential no están en el repo: se descargan desde Modrinth.
