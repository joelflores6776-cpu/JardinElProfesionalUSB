# Jardín El Profesional – USB Android Tool

Proyecto Android nativo inicial para diagnóstico USB/OTG y registro de servicio.

## Incluye
- Información del equipo anfitrión.
- Detección de dispositivos USB mediante Android USB Host API.
- Registro de marca/modelo del equipo cliente.
- Confirmación de autorización y resultado observado.
- Informe técnico compartible sin almacenar credenciales.

## Límites
No revela ni extrae PIN, patrón o contraseña, no elimina FRP ni protecciones antirrobo. La detección USB no significa que ADB/Fastboot estén disponibles. El anfitrión debe admitir USB host/OTG y el cable debe ser compatible.

## Generar APK con GitHub Actions
1. Sube TODO el contenido del proyecto al repositorio, conservando las carpetas.
2. Abre **Actions** y ejecuta **Build Android APK**.
3. Al finalizar correctamente, descarga el artefacto **Jardin-El-Profesional-USB-APK**.
4. Dentro del ZIP estará `app-debug.apk`.

Este archivo ZIP contiene código fuente; no es un APK ya compilado.
