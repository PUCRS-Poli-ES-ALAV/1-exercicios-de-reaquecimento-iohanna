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
   public double calculofracao(int n) {
      if (n == 1) return 1.0;
      return (1.0/n) + calculofracao(n - 1);
   }
}