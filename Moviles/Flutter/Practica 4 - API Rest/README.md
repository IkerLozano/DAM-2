# Práctica 6 - API de Los Simpson (Flutter)

## Ejecutar en VS Code
1. Abre esta carpeta en VS Code (con la extensión Flutter instalada).
2. En la terminal: `flutter create --platforms=android .`
3. `flutter pub get`
4. En `android/app/src/main/AndroidManifest.xml`, encima de `<application`, añade:
   `<uses-permission android:name="android.permission.INTERNET"/>`
5. Arranca un emulador Android y pulsa F5.

`flutter create` puede añadir `test/widget_test.dart` de ejemplo: bórralo.

## Estructura
- `lib/models`: clase Personaje
- `lib/services`: llamadas a la API
- `lib/screens`: listado y detalle
- `lib/widgets`: tarjeta del listado
