# Sistema de Gestión Empresarial para Servicios de Reparación (Java + MySQL)

Aplicación de escritorio desarrollada en **Java (NetBeans)** con base de datos **MySQL (XAMPP/phpMyAdmin)** para gestionar un negocio de servicios de reparación (PCs, celulares, impresoras, etc.).  
Incluye **roles y permisos** (Administrador, Capturista y Técnico), gestión completa de clientes/equipos/usuarios y reportes con **exportación a PDF** y **gráficas** para control y análisis.

> Proyecto realizado con fines educativos.

## Funcionalidades

### Administrador
- Inicio de sesión y acceso a panel de administración.
- Gestión de usuarios: alta/edición, asignación de rol y estado (activo/inactivo).
- Reasignación de sector, baja y restauración de contraseñas.
- Acceso a funcionalidades de Capturista y Técnico.

### Capturista
- Registro de clientes y gestión de su información.
- Registro/asociación de equipos a reparar con observaciones.
- Descarga de listados y registros en **PDF**.
- Consulta de observaciones del técnico al finalizar la reparación.

### Técnico
- Gestión de equipos con filtros por estatus (nuevo ingreso, reparado, no reparado, entregado, en revisión, etc.).
- Carga de observaciones y cambio de estatus del equipo.
- Visualización de **gráficas estadísticas** por estatus y marcas.

## Stack
- **Lenguaje:** Java (NetBeans)
- **Base de datos:** MySQL (XAMPP) + phpMyAdmin
- **Reportes:** Exportación a PDF (según librerías incluidas en el proyecto)
- **Requisito:** Java Runtime Environment **1.7** (según el proyecto)
- **Sistema operativo:** Windows (por la demo en `.exe`)

## Estructura del repositorio
- `src/` + `nbproject/`: **código fuente** del proyecto (NetBeans)
- `demo/`: **versión lista para probar** (ejecutable + recursos)

## Cómo correrlo (Demo rápida)

### 1) Levantar servicios (XAMPP)
1. Abrí **XAMPP**.
2. Presioná **START** en **Apache** y **MySQL**.

### 2) Crear e importar la base de datos
1. En el navegador entrá a: `http://localhost/`
2. Abrí **phpMyAdmin**.
3. Click en **Nueva** (arriba a la izquierda).
4. En **Nombre de la base de datos**, escribí: `bd_ds` y presioná **Crear**.
5. Entrá a la base `bd_ds` y andá a la pestaña **Importar**.
6. Seleccioná el archivo: `bd_ds.sql` (incluido en el repositorio).
7. Presioná **Importar**.

### 3) Ejecutar la aplicación
1. Entrá a la carpeta `demo/`
2. Ejecutá el archivo: `NF_System.exe`

> Si al abrir te pide Java o falla por runtime, instalá **JRE 1.7** (Java Runtime Environment 1.7).

## Ejecutar desde el código (NetBeans) (opcional)
- Abrí el proyecto en **NetBeans** y ejecutalo.
- Verificá la configuración de conexión a MySQL (host/puerto/usuario/password).  
  En XAMPP suele ser `localhost`, usuario `root` y contraseña vacía.

## Credenciales demo
- **Usuario:** `admin`  
- **Password:** `admin`

## Notas
- Proyecto ideal para practicar **POO**, roles/permisos, persistencia con DB, reportes y estadísticas.


## Screenshots
📌 Capturas de pantalla del sistema disponibles en mi LinkedIn: www.linkedin.com/in/nahuelflorentin-dev

## Licencia
Este proyecto está bajo licencia MIT. Ver archivo `LICENSE`.
