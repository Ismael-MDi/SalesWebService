Configuración necesaria antes de correr la aplicación
Si descarga el proyecto para probarlo en una red local con su propio servidor, es indispensable actualizar la dirección IP en dos archivos específicos para permitir la comunicación:

NetworkModule.kt: Modifique la dirección IP en la función provideBaseUrl por la IP privada actual de su computadora (por ejemplo, http://192.168.1.XX:3000/).

network_security_config.xml: Actualice la etiqueta <domain> con esa misma dirección IP para que el sistema operativo Android autorice el tráfico HTTP sin cifrar en el entorno de desarrollo.

En caso de utilizar el emulador nativo de Android Studio en lugar de un dispositivo físico, puede establecer la dirección http://10.0.2.2:3000/ en el NetworkModule, la cual actúa como un puente directo hacia el localhost de la computadora.

Funcionalidades principales del sistema
Gestión de catálogos: Permite listar, buscar mediante código, registrar y eliminar registros correspondientes a las secciones de Productos y Clientes.

Soporte de persistencia local (Modo Offline): El sistema implementa una caché interna que permite consultar la información previamente almacenada en el teléfono incluso si el dispositivo pierde por completo la conexión a internet.

Sincronización en la nube: Integra un flujo de datos reactivo que conecta la interfaz con Firebase Firestore, logrando que cualquier cambio realizado en el servidor remoto se actualice en tiempo real en la pantalla de la aplicación.
