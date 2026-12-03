# InterfazModular · Interfaz Android con componentes reutilizables

Proyecto de la **Tarea 6 – Creación de interfaz mediante componentes reutilizables (RA3)** del módulo de Desarrollo de Interfaces.

La pantalla principal se construye combinando **componentes XML independientes** mediante la etiqueta `<include>`, evitando duplicar código.

## Objetivo

- Diseñar una interfaz a partir de componentes reutilizables.
- Organizar la interfaz de forma modular.
- Reutilizar un mismo componente varias veces.
- Usar correctamente `LinearLayout`, `ScrollView`, márgenes y espaciado.

## Componentes

| Archivo | Descripción | Elementos internos |
|---|---|---|
| `header.xml` | Cabecera de la aplicación | Logo, título y subtítulo |
| `tarjeta_usuario.xml` | Tarjeta del usuario | Avatar, nombre, correo y botón |
| `tarjeta_producto.xml` | Tarjeta de producto | Imagen, nombre, precio y botón |

## Estructura del proyecto

```
app/src/main/
├── java/com/alvarorichelle/interfazmodular/
│   └── MainActivity.kt          # Rellena cada tarjeta de producto
└── res/
    ├── drawable/                # Iconos vectoriales
    └── layout/
        ├── activity_main.xml    # Pantalla principal
        ├── header.xml
        ├── tarjeta_usuario.xml
        └── tarjeta_producto.xml
```

## Cómo funciona

`activity_main.xml` es un `LinearLayout` vertical con la cabecera fija arriba y un `ScrollView` debajo. Dentro del `ScrollView` se incluye la tarjeta de usuario y **tres veces** la tarjeta de producto:

```xml
<include
    android:id="@+id/producto1"
    layout="@layout/tarjeta_producto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content" />
```

Cada `<include>` tiene un `id` distinto. `MainActivity.kt` los usa para cambiar el nombre y el precio de cada tarjeta:

```kotlin
private fun configurarProducto(idInclude: Int, nombre: String, precio: String) {
    val tarjeta = findViewById<View>(idInclude)
    tarjeta.findViewById<TextView>(R.id.tvNombre).text = nombre
    tarjeta.findViewById<TextView>(R.id.tvPrecio).text = precio
}
```

> **Nota:** la vista previa de Android Studio muestra las tres tarjetas de producto iguales, porque solo lee el XML y no ejecuta Kotlin. Al ejecutar la app en el emulador, cada una muestra sus datos.

## Productos mostrados

| Producto | Precio |
|---|---|
| Auriculares Bluetooth | 49,99 € |
| Teclado mecánico | 79,90 € |
| Ratón inalámbrico | 24,50 € |

## Tecnologías

- Android Studio
- Kotlin
- XML (`LinearLayout`, `ScrollView`, `ImageView`, `TextView`, `Button`, `<include>`)

## Cómo ejecutarlo

1. Clona el repositorio:
   ```bash
   git clone https://github.com/AlvaroRDJ/InterfazModular.git
   ```
2. Abre la carpeta con **Android Studio** (**File → Open…**).
3. Espera a que termine la sincronización de Gradle.
4. Selecciona un emulador y pulsa el botón verde **Run**.

## Autor

Álvaro Richelle · Desarrollo de Interfaces