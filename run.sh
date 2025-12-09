#!/bin/bash

clear
echo "=========================================="
echo "   🏦 JavaGlobal Bank - Sistema Cajero"
echo "=========================================="
echo ""

# Compilar si hay cambios
if [ *.java -nt *.class ] 2>/dev/null; then
    echo "🔨 Compilando cambios..."
    javac -cp ".:sqlite-jdbc-3.43.0.0.jar" *.java
    if [ $? -ne 0 ]; then
        echo "❌ Error en compilación"
        exit 1
    fi
    echo "✅ Compilación exitosa"
    echo ""
fi

# Ejecutar
java -cp ".:sqlite-jdbc-3.43.0.0.jar" Main
