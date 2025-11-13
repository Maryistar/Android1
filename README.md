Las Maravillas del Mundo

Este proyecto fue desarrollado en Kotlin utilizando Jetpack Compose con el objetivo de crear una aplicación moderna y visualmente atractiva que muestra una galería de las maravillas del mundo.
El propósito principal fue practicar el manejo de componentes de Compose, la navegación entre pantallas y la visualización dinámica de datos.

Proceso de desarrollo

Primero, se creó un modelo de datos llamado Foto, que incluye un identificador, una descripción, una imagen y un encabezado para cada maravilla.
A partir de este modelo, se construyó una lista (listaFotos) que contiene la información y las imágenes de cada una de las maravillas mostradas en la aplicación.

Luego, se implementó la navegación utilizando NavHost y NavController.
La aplicación cuenta con tres pantallas principales:

HomeScreen: muestra un carrusel horizontal de imágenes dentro de tarjetas (Card). Cada imagen es clickeable y redirige a la pantalla de detalles.

Details: presenta la imagen ampliada, la descripción completa de la maravilla y un botón para regresar a la pantalla principal.

Settings: pantalla simple con texto informativo y un botón de retorno, pensada para agregar futuras configuraciones.
Para la interfaz gráfica se utilizó Material 3, aplicando un diseño limpio y ordenado con componentes como Scaffold, TopAppBar, Button, Text e Image.
Se añadieron detalles visuales como bordes redondeados, sombras y espaciados para mejorar la estética general.

Finalmente, el proyecto se ejecutó y probó desde Android Studio, verificando el correcto funcionamiento de la navegación, el desplazamiento del carrusel y la presentación de la información.

Resultado

La aplicación permite navegar entre las diferentes pantallas, visualizar las imágenes de las maravillas del mundo y consultar sus descripciones.
Es un proyecto sencillo pero completo, que demuestra el uso de Jetpack Compose, la organización de datos y la navegación dinámica en Android.
