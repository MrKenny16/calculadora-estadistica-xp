$ErrorActionPreference = "Stop"
New-Item -ItemType Directory -Force -Path out | Out-Null
$archivos = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $archivos
java -cp out xp.estadistica.EjecutorPruebas
