Conversacion con gemini sobre pruebas unitarias en Java con JUnit
Usuario:

Gemini: ¡Entendido! Como solicitas, generaré las pruebas unitarias utilizando exclusivamente JUnit 5, sin frameworks de mocking como Mockito.

Para lograr esto, he creado una pequeña clase interna (ItemStub) dentro del archivo de pruebas que implementa la interfaz Item. Esto nos permite simular el comportamiento de los artículos de forma controlada y sencilla.

Aquí tienes el archivo OrderTest.java completo con todos los casos de prueba necesarios para cubrir la especificación:
Pruebas Unitarias (Solo JUnit)


Puntos clave de estas pruebas:
Sin Mockito: He usado una clase interna ItemStub para crear instancias reales de Item que podemos controlar completamente.

Cobertura completa:

Constructor: Verifica que la lista no sea nula.

Excepciones: Verifica precio negativo y cantidad cero.

Lógica de negocio: Verifica la adición simple, la fusión de cantidades (mismo precio) y la separación de items (diferente precio).

Configuración: Usa setUp para reiniciar la orden antes de cada test, asegurando independencia.