# Builds the APK: app/build/outputs/apk/debug/app-debug.apk
set -e
V=9.8.1
if [ ! -x "$HOME/gradle-$V/bin/gradle" ]; then
  curl -sSfL -o /tmp/gradle.zip "https://services.gradle.org/distributions/gradle-$V-bin.zip"
  unzip -q -o /tmp/gradle.zip -d "$HOME"
fi
base64 -d debug.keystore.b64 > debug.keystore
"$HOME/gradle-$V/bin/gradle" assembleDebug --no-daemon --console=plain -q
echo "BUILD OK"
