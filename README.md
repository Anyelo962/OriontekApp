# OriontekApp — Requisitos y cómo ejecutar

Este documento explica los pasos mínimos para preparar el entorno y ejecutar la aplicación Android localmente.

## Requisitos

- macOS (instrucciones en este README suponen macOS, comandos adaptables a Linux/Windows).
- Java JDK 17 (OpenJDK 17) instalado y en `PATH`.
- Android Studio (recomendado: Arctic Fox o posterior; AGP 9+ funciona mejor con JDK 17).
- SDK de Android con plataformas: API 24–36 (al menos la `compileSdk` requerida por el proyecto, aquí `compileSdk = 36`).
- Al menos un emulador o un dispositivo Android con USB debugging activado.
- Conexión a Internet para descargar dependencias la primera vez (Gradle, bibliotecas, Hilt, etc.).

## Configuración rápida

1. Clonar el repo:

```bash
git clone https://github.com/Anyelo962/OriontekApp.git
cd OriontekApp
```

2. Configurar `local.properties` si no lo creó Android Studio automáticamente (ruta del SDK). En macOS, por ejemplo:

```
sdk.dir=/Users/<tu-usuario>/Library/Android/sdk
```

3. Abrir el proyecto con Android Studio (recomendado) o usar el Gradle wrapper desde terminal.

## Comandos útiles (terminal)

- Verificar que Gradle wrapper funciona e instalar dependencias:

```bash
./gradlew --version
./gradlew assembleDebug
```

- Ejecutar la app en emulador/dispositivo desde terminal (luego abrir en Android Studio o usar `installDebug`):

```bash
./gradlew installDebug
```

- Ejecutar tests unitarios:

```bash
./gradlew testDebugUnitTest
```

- Limpiar el proyecto:

```bash
./gradlew clean
```

## Notas sobre dependencias y herramientas

- El proyecto usa Hilt, KSP y Material3. Android Studio suele encargarse de la sincronización de dependencias.
- Si aparece un error relacionado con `kotlin`/`jvm` o con la versión de `java`, asegúrate de usar JDK 17.
- Si usas `sdkmanager` para instalar plataformas desde terminal:

```bash
sdkmanager "platforms;android-36" "platform-tools" "build-tools;36.0.0"
```

## Hilt / KSP

- No se necesita configuración manual adicional; solo sincronizar el proyecto para que Gradle descargue los procesadores.
- Si la primera compilación falla por generación de código, limpiar y reconstruir suele resolverlo:

```bash
./gradlew clean assembleDebug
```

## Recomendaciones de desarrollo

- Abrir el proyecto en Android Studio para aprovechar el inspector, emuladores y herramientas de debugging.
- Ejecutar `./gradlew testDebugUnitTest` regularmente para validar los cambios en la lógica.
- Mantener JDK 17 activo cuando trabajes con AGP 9+.

## Problemas comunes

- `AAPT: resource mipmap/ic_launcher not found`: puede aparecer si faltan iconos; este repo incluye recursos XML en `app/src/main/res` — reconstruir el proyecto los regenerará.
- Errores de Hilt/DI: verifica que el módulo `hilt-android` está sincronizado y que la anotación `@HiltAndroidApp` está presente en `OrionTekApplication`.

---
