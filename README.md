# eventosYA 🎫

**eventosYA** es una aplicación móvil moderna desarrollada en Android con Jetpack Compose, diseñada para la gestión y visualización de eventos en tiempo real. La aplicación ofrece una experiencia de usuario vibrante, segura y profesional, integrando servicios avanzados de Firebase.

---

## 🚀 Características Principales

### 🔐 Autenticación Robusta
- **Dual Login:** Inicio de sesión mediante correo/contraseña o Google Sign-In.
- **Credential Manager:** Implementación de la API moderna de Google para una autenticación más fluida.
- **Registro de Usuarios:** Creación de cuentas con validación en línea y almacenamiento de perfiles en Firestore.
- **Recuperación de Cuenta:** Soporte para restablecimiento de contraseña vía email.

### 📅 Panel de Administración (Admin Panel)
- **Gestión en Tiempo Real:** Lista de eventos sincronizada instantáneamente con Firebase Firestore.
- **Creación de Eventos:** Formulario interactivo con soporte para subir imágenes reales a Firebase Storage.
- **Patrón List-Detail:** Diseño optimizado que muestra una lista de eventos y sus detalles de forma fluida.
- **Eliminación Segura:** Diálogos de confirmación para evitar borrados accidentales.

### 💳 Gestión de Tickets
- **Historial de Órdenes:** Visualización de tickets adquiridos con estados dinámicos (Válido, Usado, Cancelado).
- **Diseño Estilizado:** Entradas con apariencia de ticket real e iconos descriptivos.

### 🎨 Experiencia de Usuario (UX/UI)
- **Material 3:** Interfaz moderna siguiendo las últimas líneas de diseño de Google.
- **Navegación Adaptativa:** Cambia automáticamente entre `BottomNavigationBar` (móvil) y `NavigationRail` (tablets/escritorio).
- **Personalización:** Soporte para **Color Dinámico** (Android 12+) y **Alto Contraste**.
- **Persistencia:** Las preferencias de tema se guardan localmente mediante **DataStore**.

---

## 🛠 Stack Tecnológico

- **Lenguaje:** Kotlin
- **UI:** Jetpack Compose (Material 3)
- **Arquitectura:** MVVM (Model-View-ViewModel)
- **Base de Datos:** Firebase Firestore
- **Almacenamiento:** Firebase Storage
- **Persistencia Local:** DataStore Preferences
- **Carga de Imágenes:** Coil
- **Inyección de Dependencias:** ViewModel Compose

---

## 📂 Estructura del Proyecto

```text
app/src/main/java/com/example/eventosya/
├── data/
│   ├── model/          # Modelos de datos (User, Event, Ticket)
│   └── preferences/    # Gestión de DataStore (ThemePreferences)
├── ui/
│   ├── screens/        # Pantallas de la aplicación
│   │   ├── login/      # Lógica e interfaz de Acceso
│   │   ├── register/   # Lógica e interfaz de Registro
│   │   └── admin/      # Panel de administración, eventos y tickets
│   └── theme/          # Configuración de Material 3 (Colores, Tipografía)
└── MainActivity.kt     # Punto de entrada y gestión de sesión
```

---

## ⚙️ Configuración y Ejecución

1. **Clonar el repositorio.**
2. **Firebase Setup:**
   - Crear un proyecto en [Firebase Console](https://console.firebase.google.com/).
   - Añadir una app Android con el package name `com.example.eventosya`.
   - Descargar `google-services.json` y colocarlo en la carpeta `app/`.
   - Habilitar **Authentication** (Email/Google), **Firestore** y **Storage**.
3. **SHA-1:** Generar la huella digital mediante `./gradlew signingReport` y añadirla a la configuración de la app en Firebase para habilitar Google Sign-In.
4. **Sincronizar Gradle** y ejecutar en un dispositivo o emulador.

---

## 📄 Licencia

Este proyecto fue desarrollado con fines educativos para la gestión de eventos.

---
Creado con ❤️ por **Cristian Jhonatan Mejia Huaman**
