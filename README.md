# Simulación de Circuito RLC Serie con RK4 Vectorial (Java)

Implementación en Java del método de **Runge-Kutta de 4to orden (RK4) vectorial** para simular la respuesta libre de un circuito RLC serie ($L = 1\text{ H}$, $R = 0.4\,\Omega$, $C = 1\text{ F}$) y contrastar los resultados numéricos con la solución analítica exacta.

## Obtención del Sistema Equivalente de Primer Orden

Partiendo de la ecuación diferencial de segundo orden para la carga $q(t)$:

$$q'' + 0.4\,q' + q = 0, \qquad q(0) = 1.0\text{ C}, \quad q'(0) = 0.0\text{ A}$$

1. **Despeje de la derivada de mayor orden ($q''$):**
   $$q'' = -q - 0.4\,q'$$

2. **Definición de variables de estado:**
   * $y_1(t) = q(t)$ (carga eléctrica en $\text{C}$)
   * $y_2(t) = q'(t) = \frac{dq}{dt}$ (corriente eléctrica en $\text{A}$)

3. **Sistema equivalente de primer orden y condiciones iniciales:**
   $$\begin{cases}
   y_1' = y_2 \\
   y_2' = -y_1 - 0.4\,y_2
   \end{cases}, \qquad \vec{Y}(0) = \begin{bmatrix} 1.0 \\ 0.0 \end{bmatrix}$$

4. **Solución analítica exacta para la carga:**
   $$q_{\text{exacta}}(t) = e^{-0.2t}\left(\cos(\omega_d t) + \frac{0.2}{\omega_d}\sin(\omega_d t)\right), \qquad \omega_d = \sqrt{0.96} \approx 0.979796\text{ rad/s}$$

## Requisitos

- **Java JDK** (versión 8 o superior)
- **Git** (opcional, para clonar el repositorio)

## Clonación, compilación y ejecución desde terminal

1. **Clonar el repositorio:**
   ```bash
   git clone <URL-DEL-REPOSITORIO>
   cd <NOMBRE-DEL-REPOSITORIO>
   ```

2. **Compilar el código fuente:**
   ```bash
   javac RK4CircuitoRLC.java
   ```

3. **Ejecutar el programa:**
   ```bash
   java RK4CircuitoRLC
   ```

## Pruebas con diferentes tamaños de paso ($h$)

Para evaluar el comportamiento de la simulación con distintos valores de $h$ (por ejemplo `0.2`, `0.1` y `0.05`) manteniendo `nPuntos = 25`:

1. Modifica la variable `h` dentro del método `main` en `RK4CircuitoRLC.java`:
   ```java
   double h = 0.1; // Ejemplos: 0.2, 0.1, 0.05
   ```
2. Compila y ejecuta nuevamente desde la terminal:
   ```bash
   javac RK4CircuitoRLC.java && java RK4CircuitoRLC
   ```
3. Utiliza los valores impresos en consola ($n$, $t_n$, $y_1(t_n)$, $y_2(t_n)$, $q_{\text{exacta}}(t_n)$ y $|q_{\text{exacta}}(t_n) - y_1(t_n)|$) para elaborar las tablas y gráficas comparativas de tu reporte.