# Instrucciones para generar el reporte de Pruebas Negativas

## Nombre del archivo de salida

`2026.C2.PrebasNegativas.NombreCompleto.matricula.pdf`

> Reemplaza `NombreCompleto` con tu nombre y apellido, y `matricula` con tu número de matrícula real antes de entregar.

---

## Contexto

Este reporte documenta la práctica de **Pruebas Negativas** realizada sobre el sitio web
[demoblaze.com](https://www.demoblaze.com) usando las herramientas Java, JUnit 5 y Selenium WebDriver.

El reporte debe explicarse de manera sencilla, sin tecnicismos, para que cualquier persona pueda
entender qué se hizo, por qué se hizo y qué se encontró. No uses emojis ni caracteres decorativos.

---

## Instrucciones para el asistente de IA

Genera un documento en español, en tono formal pero accesible. No uses lenguaje técnico sin antes
explicarlo.

**IMPORTANTE — Manejo de capturas de pantalla:**
El documento incluye capturas de pantalla reales guardadas en la carpeta `screenshots/`. Dado que
no se adjuntan las imágenes directamente, en cada lugar donde corresponda insertar una imagen,
escribe un bloque de texto claramente visible con el siguiente formato exacto:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: <nombre_exacto_del_archivo.png>
Descripción: <describe brevemente qué muestra esa captura según el contexto>
```

El usuario localizará el archivo en la carpeta `screenshots/` y lo pegará manualmente en ese lugar
del documento Word antes de exportar a PDF.

---

### 1. Portada

Incluye los siguientes datos centrados en la página:

- Nombre de la institución
- Nombre de la materia
- Título del reporte: **Pruebas Negativas sobre demoblaze.com**
- Nombre completo del estudiante
- Matrícula
- Fecha de entrega: 2 de marzo de 2026
- Número de grupo: C2

---

### 2. Introducción

Escribe tres o cuatro párrafos que expliquen lo siguiente:

- Qué es una prueba de software y para qué sirve.
- Qué diferencia hay entre una prueba positiva y una prueba negativa. Una prueba positiva verifica
  que el sistema funciona bien cuando el usuario hace lo correcto. Una prueba negativa verifica
  que el sistema se comporta de forma controlada cuando algo sale mal o cuando el usuario hace
  algo incorrecto o inesperado.
- Por qué es importante realizar pruebas negativas en aplicaciones web. Si un sistema no maneja
  correctamente los errores, puede fallar de formas inesperadas o generar información errónea.
- De qué trata el sitio demoblaze.com y por qué es útil para practicar este tipo de pruebas.

---

### 3. Descripción de las Pruebas

---

#### 3.1 Prueba 1: Manejo de alertas al intentar agregar un producto inexistente

**Objetivo de la prueba:**
Verificar que el sistema no muestra información de producto ni permite agregar al carrito cuando
se intenta acceder a un producto que no existe.

**Flujo paso a paso:**
1. Se abre el navegador y se carga el sitio demoblaze.com.
2. Se escribe en la barra de direcciones una URL con un identificador de producto que no existe
   en la tienda (identificador número 9999).
3. Se espera a que la página cargue por completo.
4. Se revisa si aparece el nombre del producto y si existe el botón para agregar al carrito.
5. Se hace clic en el botón de agregar al carrito para observar la respuesta del sistema.
6. Se registra el resultado y se toma la captura de pantalla.

**Resultado esperado:**
El sistema no debe mostrar un nombre de producto válido. Si muestra el texto "undefined", eso
confirma que el producto no existe en la base de datos.

**Capturas de pantalla:**

Después del paso 3 — página cargada con producto inexistente:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba1_ProductoInexistente_01_pagina_cargada.png
Descripción: Pantalla del navegador mostrando la página del producto con ID 9999,
             donde el nombre aparece como "undefined" porque el producto no existe.
```

Después del paso 4 — antes de hacer clic en "Add to cart":

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba1_ProductoInexistente_02_antes_de_clic.png
Descripción: Pantalla justo antes de hacer clic en el botón "Add to cart" sobre
             el producto inexistente, mostrando el estado de la página.
```

Después del paso 5 — resultado final con la alerta del sistema:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba1_ProductoInexistente_03_resultado_final.png
Descripción: Pantalla mostrando el resultado tras intentar agregar el producto
             inexistente, incluyendo cualquier alerta o mensaje del sistema.
```

---

#### 3.2 Prueba 2: Validación de ausencia al enviar formulario de contacto vacío

**Objetivo de la prueba:**
Verificar que el sistema muestra alguna advertencia o no procesa el envío cuando el formulario
de contacto se envía sin llenar ningún campo.

**Flujo paso a paso:**
1. Se abre la página principal de demoblaze.com.
2. Se hace clic en el enlace llamado "Contact" que aparece en la barra de navegación.
3. Aparece una ventana emergente con un formulario que tiene campos de correo, nombre y mensaje.
4. Sin escribir nada en ningún campo, se hace clic en el botón "Send message".
5. Se verifica si el sistema muestra una advertencia o si el formulario permanece abierto.
6. Se toma la captura de pantalla del resultado.

**Resultado esperado:**
El sistema debe mostrar una alerta indicando que faltan datos, o bien el formulario no debe
cerrarse ni enviarse, para evitar mensajes vacíos.

**Capturas de pantalla:**

Después del paso 1 — página principal cargada:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba2_ContactoVacio_01_pagina_principal.png
Descripción: Pantalla de la página principal de demoblaze.com desde donde
             se inicia la navegación hacia el formulario de contacto.
```

Después del paso 2 — ventana de contacto abierta y vacía:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba2_ContactoVacio_02_modal_abierto.png
Descripción: Ventana emergente del formulario de contacto abierta y con todos
             los campos vacíos, justo antes de intentar enviarlo.
```

Después del paso 4 — resultado tras intentar enviar vacío:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba2_ContactoVacio_03_resultado_envio.png
Descripción: Pantalla mostrando el resultado después de hacer clic en "Send message"
             con el formulario completamente vacío.
```

---

#### 3.3 Prueba 3: Verificar comportamiento cuando no hay datos en el carrito

**Objetivo de la prueba:**
Verificar que el sistema muestra el carrito vacío y no permite eliminar productos cuando no se ha
agregado ninguno.

**Flujo paso a paso:**
1. Se abre directamente la página del carrito de compras en demoblaze.com.
2. Se espera a que la tabla del carrito cargue.
3. Se eliminan todos los productos existentes en el carrito uno por uno.
4. Se verifica que al quedar vacío, no existen botones de eliminación disponibles.
5. Se toma la captura de pantalla final.

**Resultado esperado:**
El carrito debe mostrarse vacío, sin filas de productos ni botones de eliminación.

**Capturas de pantalla:**

Después del paso 2 — estado inicial del carrito:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba3_CarritoVacio_01_carrito_inicial.png
Descripción: Pantalla del carrito de compras al ingresar, mostrando el estado
             inicial con los productos que pudieran existir antes de limpiar.
```

Después del paso 4 — carrito completamente vacío:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba3_CarritoVacio_02_resultado_carrito_vacio.png
Descripción: Pantalla del carrito de compras después de eliminar todos los productos,
             mostrando la tabla vacía y la ausencia de botones de eliminación.
```

---

#### 3.4 Prueba 4: Confirmar que no aparece alerta sin haber hecho clic en añadir al carrito

**Objetivo de la prueba:**
Verificar que el sistema no genera ninguna ventana de alerta de forma espontánea cuando el usuario
simplemente visita la página de un producto sin realizar ninguna acción.

**Flujo paso a paso:**
1. Se abre la página de un producto específico de demoblaze.com (un teléfono Samsung).
2. Se espera a que la página cargue completamente y el nombre del producto sea visible.
3. No se hace clic en ningún botón.
4. Se espera durante tres segundos para detectar si el sistema genera alguna alerta automática.
5. Se registra si apareció o no una alerta.
6. Se toma la captura de pantalla final.

**Resultado esperado:**
No debe aparecer ninguna alerta. El sistema solo debe generar alertas como respuesta a acciones del
usuario, no de forma automática.

**Capturas de pantalla:**

Después del paso 2 — página del producto cargada sin ninguna acción:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba4_SinAlerta_01_pagina_producto.png
Descripción: Pantalla de la página del producto Samsung galaxy s6 recién cargada,
             sin haber realizado ninguna acción ni clic.
```

Después del paso 4 — confirmación de ausencia de alerta:

```
[ INSERTAR IMAGEN AQUÍ ]
Nombre del archivo: Prueba4_SinAlerta_02_sin_alerta_confirmado.png
Descripción: Pantalla de la misma página del producto después de esperar tres segundos,
             mostrando que no aparece ninguna alerta ni ventana emergente inesperada.
```

---

### 4. Resultados generales

Crea una tabla sencilla con los resultados de las cuatro pruebas. Completa la columna
"Resultado obtenido" con base en los siguientes hallazgos reales de la ejecución:

| Número | Nombre de la prueba | Resultado esperado | Resultado obtenido |
|--------|---------------------|--------------------|--------------------|
| 1 | Producto inexistente | No mostrar producto válido | Nombre mostrado: "undefined". El sistema aceptó la acción pero confirmó que no existe |
| 2 | Formulario vacío | Alerta o sin procesar | Mostró alerta: "Thanks for the message!!" sin validar los campos |
| 3 | Carrito vacío | Sin filas ni botones Delete | Al vaciar el carrito, ningún botón de eliminación quedó disponible |
| 4 | Sin clic en carrito | Sin alerta automática | No apareció ninguna alerta al solo visitar la página del producto |

---

### 5. Conclusión

Escribe tres o cuatro párrafos de reflexión sobre la práctica. Guíate con las siguientes ideas:

- Qué aprendiste al ejecutar pruebas negativas en una aplicación web real.
- Qué dificultades encontraste y cómo las superaste.
- Por qué crees que es importante que los desarrolladores de software contemplen escenarios de
  error desde el inicio del desarrollo, no solo al final.
- Cómo este tipo de pruebas ayuda a crear sistemas más confiables y seguros para los usuarios.

---

## Notas de formato para el documento final

- Usa una fuente legible de tamaño 12 para el cuerpo del texto.
- Los títulos de sección deben estar en tamaño 14 o 16, en negritas.
- En cada bloque `[ INSERTAR IMAGEN AQUÍ ]`, quita el bloque de texto y pega la imagen correspondiente
  de la carpeta `screenshots/`. Agrega debajo un pie de imagen con el nombre de la prueba y el paso.
- Numera las páginas en la parte inferior derecha.
- El documento debe tener márgenes de 2.5 cm en todos los lados.
- No incluyas índice o tabla de contenidos a menos que el docente lo solicite.
