#!/bin/bash
# Script de compilación para la aplicación ACT2-T4-PMDM-MAPSAPI

set -e  # Salir en caso de error

echo "╔════════════════════════════════════════════════════════╗"
echo "║  ACT2-T4-PMDM-MAPSAPI - Script de Compilación         ║"
echo "╚════════════════════════════════════════════════════════╝"
echo ""

# Detectar sistema operativo
if [[ "$OSTYPE" == "msys" || "$OSTYPE" == "cygwin" ]]; then
    GRADLE="./gradlew.bat"
else
    GRADLE="./gradlew"
fi

# Función para imprimir colores
print_info() {
    echo "ℹ️  $1"
}

print_success() {
    echo "✅ $1"
}

print_error() {
    echo "❌ $1"
}

# Menú de opciones
echo "Selecciona una opción:"
echo ""
echo "1. Limpiar y compilar (Clean Build)"
echo "2. Compilar Debug APK"
echo "3. Compilar Release APK"
echo "4. Instalar en dispositivo"
echo "5. Ejecutar tests"
echo "6. Mostrar ayuda de Gradle"
echo ""
read -p "Opción [1-6]: " option

case $option in
    1)
        echo ""
        print_info "Limpiando proyecto..."
        $GRADLE clean
        print_info "Compilando proyecto..."
        $GRADLE build
        print_success "Compilación completada"
        ;;
    2)
        echo ""
        print_info "Compilando APK Debug..."
        $GRADLE assembleDebug
        print_success "APK Debug compilado"
        echo ""
        echo "Ubicación: app/build/outputs/apk/debug/app-debug.apk"
        ;;
    3)
        echo ""
        print_info "Compilando APK Release..."
        $GRADLE assembleRelease
        print_success "APK Release compilado"
        echo ""
        echo "Ubicación: app/build/outputs/apk/release/app-release.apk"
        ;;
    4)
        echo ""
        print_info "Instalando en dispositivo..."
        $GRADLE installDebug
        print_success "APK instalado correctamente"
        ;;
    5)
        echo ""
        print_info "Ejecutando tests..."
        $GRADLE test
        print_success "Tests completados"
        ;;
    6)
        echo ""
        $GRADLE --help
        ;;
    *)
        print_error "Opción no válida"
        exit 1
        ;;
esac

echo ""
echo "╔════════════════════════════════════════════════════════╗"
echo "║  ✅ Proceso completado                                 ║"
echo "╚════════════════════════════════════════════════════════╝"

