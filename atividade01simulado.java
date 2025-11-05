import java.util.Scanner;

public class atividade01simulado {
    public static void main(String[] args) {
        Scanner SC = new Scanner(System.in);
        System.out.println("nome do aluno");
        String NOME = SC.nextLine();
        System.out.println("nota01 escreva nota01:");
        double nota01 = SC.nextDouble();
        System.out.println("nota02 escreva nota02:");
        double nota02 = SC.nextDouble();
        System.out.println("nota03 escreva nota03:");
        double nota03 = SC.nextDouble();
        System.out.println("nota04 escreva nota04:");
        double nota04 = SC.nextDouble();
        System.out.println("nota05 escreva nota05:");
        double nota05 = SC.nextDouble();
        System.out.println("nota06 escreva nota06:");
        double nota06 = SC.nextDouble();
        System.out.println("nota07 escreva nota07:");
        double nota07 = SC.nextDouble();
        System.out.println("nota08 escreva nota08:");
        double nota08 = SC.nextDouble();
        double bimestre01=(nota01+nota02)/2;
        double bimestre02=(nota03+nota04)/2;
        double simestre01=(bimestre01+bimestre02)/2;
        double bimestre03= (nota05+nota06)/2;
        double bimestre04=(nota07+nota08)/2;
        double semestre02= (bimestre03+bimestre04)/2;
        double media=(simestre01+semestre02)/2;
        System.out.println(NOME+" 1° bimestre é:"+bimestre01 +"\n" +NOME +" 2° bimestre é:" + bimestre02 + "\n "+ NOME+" 3° bimestre é:" + bimestre03 +"\n"+NOME+ " 4° bimestre é:"+bimestre04);
        System.out.println(" 1° semestre é:"+simestre01);
        System.out.println(" 2° semestre é:"+semestre02);
        System.out.println("sua nota é:"+media);



    }
}
