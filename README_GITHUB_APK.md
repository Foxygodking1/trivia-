# EL GRAN DESAFÍO — Proyecto Android + compilación automática

Este repositorio contiene el proyecto Android y un flujo de GitHub Actions para
construir una APK de prueba automáticamente.

## Subirlo a GitHub

1. Descarga y descomprime este ZIP.
2. Abre tu repositorio `El-Gran-Desafio` en GitHub.
3. Pulsa **Add file → Upload files**.
4. Sube TODO lo que está dentro de esta carpeta descomprimida, incluyendo la
   carpeta oculta `.github` (contiene el flujo que compila la APK).
5. Pulsa **Commit changes** y confirma en la rama `main` (o `master`).

Importante: los archivos del proyecto deben quedar en la raíz del repositorio.
No subas únicamente el ZIP y no omitas `.github`.

## Generar y descargar la APK

- Al subir cambios a `main` o `master`, GitHub Actions inicia la compilación.
- También puedes iniciarla manualmente:
  1. Abre la pestaña **Actions** del repositorio.
  2. Selecciona **Construir APK - El Gran Desafío**.
  3. Pulsa **Run workflow** y confirma.
- Espera a que el trabajo termine con marca verde.
- Abre la ejecución terminada, baja a **Artifacts** y descarga
  `El-Gran-Desafio-APK`.
- Descomprime el artefacto: dentro estará `app-debug.apk`.

## Requisitos y notas

- El flujo usa Java 17, Android SDK 35 y Gradle 8.9.
- La APK generada es una APK debug para instalar y probar.
- Para distribuirla públicamente como versión final, se debe crear una APK
  firmada con una clave de publicación y proteger esa clave como secreto.
- Este paquete incluye el código fuente y la automatización; no contiene una
  APK ya compilada.
