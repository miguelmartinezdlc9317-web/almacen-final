# AlmacenFinal

## Descripción

AlmacenFinal es un sistema de gestión de usuarios desarrollado en Java. Permite registrar usuarios, iniciar sesión y administrar la información de las personas registradas mediante una interfaz gráfica.

## Funcionalidades

- Inicio de sesión con usuario y contraseña.
- Registro de nuevos usuarios.
- Validación de campos obligatorios.
- Confirmación de contraseña.
- Protección de contraseñas mediante hash.
- Visualización de usuarios registrados.
- Actualización de información de usuarios.
- Eliminación de usuarios.
- Cierre de sesión.

## Tecnologías utilizadas

- Java 21.
- Apache Maven.
- Java Swing.
- JDBC.
- Microsoft SQL Server Express.
- Visual Studio Code.

## Requisitos para ejecutar el proyecto

- JDK 21.
- Apache Maven.
- SQL Server Express.
- Visual Studio Code con soporte para Java.
- Sistema Windows de 64 bits para la autenticación integrada configurada en este proyecto.

## Configuración de la base de datos

1. Abrir SQL Server Management Studio.
2. Abrir el archivo `database/AlmacenFinal.sql`.
3. Ejecutar el script.
4. Verificar que se haya creado la base de datos `AlmacenFinal`.
5. Configurar SQL Server para utilizar TCP/IP en el puerto 1433.
6. Asegurarse de que el usuario de Windows tenga permisos para acceder a la base de datos.

## Configuración de conexión

El proyecto utiliza autenticación integrada de Windows.

- Servidor: `localhost:1433`
- Base de datos: `AlmacenFinal`
- Tipo de autenticación: Windows Integrated Authentication.

La biblioteca nativa necesaria para la autenticación se encuentra en `lib/native`.

## Ejecución del proyecto

1. Abrir la carpeta `almacen-final` en Visual Studio Code.
2. Abrir una terminal dentro del proyecto.
3. Ejecutar el comando:

   `mvn clean compile`

4. Abrir la sección **Run and Debug**.
5. Seleccionar la configuración `Ejecutar AlmacenFinal`.
6. Iniciar la aplicación.

## Estructura del proyecto

- `src/main/java`: contiene el código fuente.
- `conexion`: conexión con SQL Server.
- `dao`: operaciones de acceso a datos.
- `modelo`: clases del modelo.
- `seguridad`: utilidades para proteger contraseñas.
- `vista`: ventanas e interfaces gráficas.
- `database`: script SQL de creación de la base de datos.
- `lib/native`: biblioteca nativa para autenticación integrada.
- `pom.xml`: configuración de Maven.

## Autor

Proyecto académico desarrollado por Miguel Andrés para la tarea 4