#!/data/data/com.termux/files/usr/bin/bash
OUT="reporte_auditoria.txt"
echo "=== 1. GIT Y RAMA ===" > "$OUT"
git status -s >> "$OUT" 2>&1
git remote -v >> "$OUT" 2>&1

echo -e "\n=== 2. WORKFLOWS GITHUB ACTIONS ===" >> "$OUT"
find .github -type f 2>/dev/null >> "$OUT"

echo -e "\n=== 3. CONFIGURACION ANDROID (IDENTIDAD Y SDK) ===" >> "$OUT"
find . -maxdepth 4 \( -name "build.gradle*" -o -name "AndroidManifest.xml" -o -name "strings.xml" \) >> "$OUT"

echo -e "\n=== 4. ACTIVIDADES KOTLIN/JAVA DE INICIO ===" >> "$OUT"
find . -path "*/src/main/*" \( -name "*.kt" -o -name "*.java" \) >> "$OUT"

echo -e "\n=== 5. SOPORTE CHD / FORMATOS EN CMAKE Y C++ ===" >> "$OUT"
grep -rn "chd" CMakeLists.txt pcsx2/CDVD/ 2>/dev/null | head -n 40 >> "$OUT"

cat "$OUT"
