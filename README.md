# UNIVERSIDAD DE LAS FUERZAS ARMADAS "ESPE"
## INGENIERÍA EN TECNOLOGÍAS DE LA INFORMACIÓN
## PROGRAMACION AVANZADA
## TAREA 2: AUTÓNOMO Comparar la eficiencia y legibilidad de distintos paradigmas de programación mediante la resolución de un problema algorítmico complejo.
## NOMBRE: PÉREZ MORENO FRANCIS LEONELA


### INTRODUCCIÓN  
El presente trabajo tiene como objetivo implementar y comparar dos paradigmas de programación: el paradigma imperativo y el paradigma funcional, utilizando Spring Boot como framework de desarrollo. 
Para ello se desarrolló una aplicación que procesa un inventario de 10.000 equipos tecnológicos, permitiendo filtrar, agrupar y analizar información relacionada con los equipos activos adquiridos durante
los últimos cinco años. La solución implementada sigue una arquitectura por capas compuesta por Controlador (Controller), Servicio (Service), Entidad (Entity) y Servicio de Inteligencia Artificial (AI Service),
siguiendo las buenas prácticas vistas en clase.

### ARQUITECTURA DEL PROYECTO
La solución sigue una arquitectura por capas:
* **Controller:** Exposición de endpoints REST.
* **Dto:** Desacopla la capa de presentación de la capa de persistencia.
* **Persistence:** Gestión de entidades y acceso a datos.
* **Service:** Implementación de la lógica de negocio.

### PROBLEMA RESUELTO
A partir de un conjunto de 10.000 registros de hardware, el sistema realiza:
* Filtrado de equipos activos adquiridos durante los últimos 5 años.
* Agrupación por categoría (Laptop, PC y Servidor).
* Cálculo del valor total por categoría.
* Cálculo del precio promedio por categoría.
* Identificación del equipo más caro por categoría.

### COMPARACIÓN DE PARADIGMAS
| Aspecto                | Imperativo     | Funcional      |
| ---------------------- | -------------- | -------------- |
| Líneas de código       | Mayor cantidad | Menor cantidad |
| Legibilidad            | Media          | Alta           |
| Mantenimiento          | Más complejo   | Más sencillo   |
| Procesamiento de datos | Manual         | Declarativo    |

### CONCLUSIONES
* El paradigma imperativo proporciona un control detallado sobre el flujo de ejecución.
* El paradigma funcional permite desarrollar soluciones más compactas y legibles.
* Streams API facilita las operaciones de filtrado, agrupación y agregación de datos.
* Ambos enfoques producen resultados equivalentes, pero el paradigma funcional mejora la mantenibilidad del código.
