package Clases;

public class CicloWhile {
    int rangoI;
    int rangoF;
    int incremento;


    public CicloWhile(int n, int fi, int inc) {
        rangoI = n;
        rangoF = fi;
        incremento = inc;

    }

    public void whileHechizo() {
        while (rangoI <= rangoF) {
            System.out.println(rangoI);
            rangoI += incremento;
        }

        System.out.println("Fin del ciclo");
}

}