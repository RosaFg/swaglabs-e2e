# Arranca Appium con las variables de entorno cargadas (útil si la terminal se abrió antes de definirlas)
$env:JAVA_HOME = [Environment]::GetEnvironmentVariable('JAVA_HOME','User')
$env:ANDROID_HOME = [Environment]::GetEnvironmentVariable('ANDROID_HOME','User')
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
$env:Path = "$env:JAVA_HOME\bin;$env:ANDROID_HOME\platform-tools;$env:APPDATA\npm;$env:Path"
appium --address 127.0.0.1 --port 4723 --allow-cors
