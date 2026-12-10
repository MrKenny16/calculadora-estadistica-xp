set -e
mkdir -p out
javac -encoding UTF-8 -d out $(find src/main/java src/test/java -name "*.java")
java -cp out xp.estadistica.EjecutorPruebas
