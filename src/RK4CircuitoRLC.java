public class RK4CircuitoRLC {
    private static final double OMEGA_D = Math.sqrt(0.96);
    //Vector de derivadas F(t, Y) donde Y[0] = y1 (carga) e Y[1] = y2 (corriente)
    public static double[] evaluarSistema(double t, double[] Y) {
        double y1 = Y[0];
        double y2 = Y[1];

        //Escribe las expresiones para dy1/dt y dy2/dt segun tu sistema equivalente
        double dy1 = y2;
        double dy2 = -y1 - 0.4 * y2;

        return new double[]{dy1, dy2};
    }

    // Suma vectorial escalada: res[i] = A[i] + factor * B[i]
    public static double[] sumaEscalada(double[] A, double factor, double[] B) {
        int n = A.length;
        double[] res = new double[n];
        for (int i = 0; i < n; i++) {
            res[i] = A[i] + factor * B[i];
        }
        return res;
    }

    // Solucion analitica exacta para la carga q(t)
    public static double cargaExacta(double t) {
        return Math.exp(-0.2 * t) * (Math.cos(OMEGA_D * t) + (0.2 / OMEGA_D) * Math.sin(OMEGA_D * t));
    }

    public static void main(String[] neu) {
        double t0 = 0.0;
        double h = 0.2; // Variar este valor en sus experimentos (ej. 0.2, 0.1, 0.05)
        int nPuntos = 25; // Cantidad de puntos a calcular despues del punto inicial

        double[] Y = {1.0, 0.0}; // Condiciones iniciales: q(0) = 1.0, q'(0) = 0.0
        double t = t0;

        System.out.printf("%-4s %-8s %-14s %-14s %-14s %-14s%n",
                "n", "t_n", "y1 (Carga)", "y2 (Corr)", "q_exacta", "Error_Abs");
        System.out.println("------------------------------------------------------------------------");

        double qEx = cargaExacta(t);
        double errAbs = Math.abs(qEx - Y[0]);
        System.out.printf("%-4d %-8.2f %-14.6f %-14.6f %-14.6f %-14.8f%n",
                0, t, Y[0], Y[1], qEx, errAbs);

        for (int i = 0; i < nPuntos; i++) {
            double[] k1 = evaluarSistema(t, Y);
            double[] k2 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k1));
            double[] k3 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k2));

            //Calcula el vector pendiente k4
            double[] k4 = evaluarSistema(t + h, sumaEscalada(Y, h, k3));

            //Actualiza cada componente de Y[j] usando la formula ponderada de RK4
            for (int j = 0; j < Y.length; j++) {
                Y[j] = Y[j] + (h / 6.0) * (k1[j] + 2.0 * k2[j] + 2.0 * k3[j] + k4[j]);
            }

            t += h;
            qEx = cargaExacta(t);
            errAbs = Math.abs(qEx - Y[0]);

            System.out.printf("%-4d %-8.2f %-14.6f %-14.6f %-14.6f %-14.8f%n",
                    i + 1, t, Y[0], Y[1], qEx, errAbs);
        }
    }
}