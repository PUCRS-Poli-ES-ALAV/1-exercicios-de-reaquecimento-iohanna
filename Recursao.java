public class Recursao {

//1. Desenvolva algoritmos recursivos para os seguintes problemas e implemente-os (em Java, por exemplo):
   //1. Multiplicação de dois números naturais, através de somas sucessivas (Ex.: 6 ∗ 4 = 4 + 4 + 4 + 4 + 4 + 4).
   //resposta aqui:
    public static int multiplicacao(int a, int b) {
      if(a == 0) return 0;
      return b + multiplicacao(a -1, b);
   }
   //1. Soma de dois números naturais, através de incrementos sucessivos (Ex.: 3 + 2 = + + (+ + + 1)).
   //resposta aqui:
   public static int somasucessiva(int a, int b) {
      if(a == 0) return b;
      return soma(a + 1, b - 1);
   }

   //1. Cálculo de 1 + 1/2 + 1/3 + 1/4 + ... + 1/N.
   //resposta aqui:
   public static double calculofracao(int n) {
      if (n == 1) return 1.0;
      return (1.0/n) + calculofracao(n - 1);
   }

   //1. Gerador da sequência dada por:
   //      * F(1) = 1
   //      * F(2) = 2
   //      * F(n) = 2 ∗ F(n − 1) + 3 ∗ F(n − 2).
   //resposta aqui:
   public static int sequencia(int n) { 
      if(n == 1) return 1;
      if(n == 2) return 2;
      return 2 * sequencia(n - 1) + 3 * sequencia(n - 2);
   }

   //1.  Gerador de Sequência de Ackerman:
   //      * A(m, n) = n + 1, se m = 0
   //      * A(m, n) = A(m − 1, 1), se m != 0 e n = 0
   //      * A(m, n) = A(m − 1, A(m, n − 1)), se m != 0 e n != 0.
   //resposta aqui:
   public static sequenciaAckerman(int m, int n) {
      if(m == 0) return n + 1;
      if(m != 0 && n == 0) return sequenciaAckerman(m - 1, 1);
      return sequenciaAckerman(m -1, sequenciaAckerman(m, n -1));
   }
}