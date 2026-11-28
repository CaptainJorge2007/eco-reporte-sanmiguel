# 🌱 Eco Reporte San Miguel

Sistema móvil y web para el reporte y geolocalización de focos de acumulación de residuos sólidos en el distrito de San Miguel.

**Proyecto de Taller de Investigación e Inv. Tec. — 2026**

---

## 🏗️ Arquitectura del sistema

┌──────────────┐    HTTP POST/GET    ┌──────────────┐       SQL       ┌──────────────┐
│  App Android │ ──────────────────▶ │  API PHP     │ ──────────────▶│  MySQL       │
│  (Java)      │ ◀────────────────── │  (XAMPP)     │ ◀──────────────│  (phpMyAdmin)│
└──────────────┘    JSON Response    └──────────────┘                 └──────────────┘


---

## 🛠️ Tecnologías

| Capa | Tecnología |
|------|-----------|
| Frontend móvil | Android Studio, Java |
| Backend | PHP 8.2 (XAMPP) |
| Base de datos | MySQL / MariaDB |
| Control de versiones | Git & GitHub |
| Formato de intercambio | JSON |

---

## 📂 Estructura del proyecto

eco-reporte-sanmiguel/
├── eco-reporte-api/              # Backend PHP (API REST)
│   ├── db.php                    # Conexión a MySQL
│   ├── login.php                 # Endpoint de autenticación
│   └── get_reportes.php          # Endpoint de consulta de reportes
├── EcoReporteSanMiguel/          # App Android (Java)
│   └── app/src/main/
│       ├── java/.../MainActivity.java        # Pantalla de login
│       ├── java/.../ReportesActivity.java    # Lista de reportes
│       └── res/layout/
│           ├── activity_main.xml             # Diseño del login
│           ├── activity_reportes.xml         # Diseño de la lista
│           └── item_reporte.xml              # Tarjeta de reporte
├── database.sql                  # Script de creación de BD + datos de prueba
└── README.md                     # Este archivo


---

## 🚀 Cómo ejecutar el proyecto

### 1. Base de datos
- Inicia **Apache** y **MySQL** en XAMPP.
- Abre `http://localhost/phpmyadmin`
- Crea una base de datos o importa el archivo `database.sql`.

### 2. API PHP
- Copia la carpeta `eco-reporte-api/` a `C:\xampp\htdocs\`
- Verifica en el navegador: `http://localhost/eco-reporte-api/get_reportes.php`
  - Deberías ver un JSON con los reportes de prueba.

### 3. App Android
- Abre la carpeta `EcoReporteSanMiguel/` en **Android Studio**.
- Haz clic en **Run** (▶️) para ejecutar en emulador o dispositivo físico.
- Credenciales de prueba:
  - **Correo:** `juan@correo.com`
  - **Contraseña:** `123456`

---

## 📸 Capturas de pantalla

| Login | Lista de reportes |
|-------|-------------------|
| 📱 | 📋 |

*(Agregar imágenes aquí en la versión final)*

---

## 🎯 Funcionalidades implementadas

- ✅ Autenticación de usuarios (ciudadano y admin)
- ✅ Visualización de reportes ambientales con estado (pendiente / en proceso / atendido)
- ✅ Geolocalización de focos de contaminación (latitud/longitud)
- ✅ Historial de reportes con fecha y autor
- ✅ Interfaz gamificada con colores por estado

---

## 🧠 Funcionalidades futuras

- 🔜 Registro de nuevos reportes desde la app (cámara + GPS)
- 🔜 Mapa interactivo con marcadores (Google Maps API)
- 🔜 Panel web administrativo para la municipalidad
- 🔜 Notificaciones push al cambiar el estado de un reporte
- 🔜 Gamificación con puntos y niveles (aprovechando desarrollo de juegos)

---

## 👤 Autor

**Jorge Bellido** — Estudiante de Desarrollo de Sistemas e Informática  
GitHub: [@CaptainJorge2007](https://github.com/CaptainJorge2007)

---

## 📚 Proyecto académico

Este proyecto se desarrolla como parte del curso **Taller de Investigación e Inv. Tec.**, con enfoque en soluciones tecnológicas para problemas ambientales en el distrito de San Miguel, Lima.