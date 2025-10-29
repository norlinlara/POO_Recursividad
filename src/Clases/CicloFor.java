package Clases;

public class CicloFor {
    int inicio;
    int fin;
    int incremento;

    public CicloFor(int in,int fi, int incre){
        inicio= in;
        fin=fi;
        incremento=incre;

    }
     public void forHechizo(){
        if(inicio >= fin){
            System.out.println("Cliclo Finalizado!");
            return;
        }

         System.out.println(inicio);

        inicio=inicio+incremento;
        forHechizo();

     }
}
