import java.util.Scanner;

public class calculamedia {
    public static void main(String[] args){
       double[] notas = new double[8];
       Scanner entrada = new Scanner(System.in);

        for(int x=0;x<=8;x++){
           System.out.println("Digite a nota"+x+":");
           notas[x] = entrada.nextDouble(); 
        } 
        //Cálculo medias biumestrais
        double bim1=(notas[1]+notas[2])/2;
        double bim2=(notas[3]+notas[4])/2;
        double bim3=(notas[5]+notas[6])/2;
        double bim4=(notas[7]+notas[8])/2;
        
        //Cálculos médias senestrais
        double sem1=(bim1+bim2)/2;
        double sem2=(bim3+bim4)/2;

        //Cálculos médias final
        double mediafinal=(sem1+sem2)/2;

        System.out.println("____________________________________");
        System.out.println("1º bimestre: %.1f%n"+bim1);
        System.out.println("2º bimestre: %.1f%n"+bim2);
        System.out.println("3º bimestre: %.1f%n"+bim3);
        System.out.println("4º bimestre: %.1f%n"+bim4);
        System.out.println("____________________________________");
        System.out.println("1º semestre: %.1f%n"+sem1);
        System.out.println("2º semestre: %.1f%n"+sem2);
        System.out.println("____________________________________");
        System.out.println("media final: %.1f%n"+mediafinal);
        System.out.println("____________________________________");
        entrada.close();
    }
}        