import java.util.Scanner;

public class MediaAluno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double[] notas = new Double[8];

        //Receber as notas
        System.out.println ("Digite as notas do aluno");
        for(int i=0; i < notas.length;i++) {
            System.out.println("Nota" + (i+1) + ": ");
            notas [i]= scanner.nextDouble();
        }
        //Calcular a media Bimestral
        double bimestral1 = (notas[0] + notas[1]) / 2;
        double bimestral2 = (notas[2] + notas[3]) / 2;
        double bimestral3 = (notas[4] + notas[5]) / 2;
        double bimestral4 = (notas[6] + notas[7]) / 2;

        //Media Semestral
        double semestral1 = (bimestral1 + bimestral2) / 2;
        double semestral2 = (bimestral3 + bimestral4) / 2;

        //Media Final
        double mediafinal = (semestral1 + semestral2) / 2;

        //Exibir todos os resultados
        System.out.printf("1°bimestre:%.1f%n", bimestral1);
        System.out.printf("2°bimestre:%.1f%n", bimestral2);
        System.out.printf("1°semestre:%.1f%n", semestral1);
        System.out.println("---------------------------");
        System.out.printf("3°bimestre:%.1f%n", bimestral3);
        System.out.printf("4°bimestre:%.1f%n", bimestral4);
        System.out.printf("2°semestre:%.1f%n", semestral2);
        System.out.println("--------------------------");
        System.out.printf("Media Final:%.1f%n", mediafinal);
        scanner.close();
       }
   }
