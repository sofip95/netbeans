package todoCode;

public class while1 {
      public static void main(String[] args){
      int c=0;
      int p=0;
      int t=0;
      int f=0;
      
      while (c<=10){
          if(c%2==0){
              p++;
          }
          if(c%3==0){
              t++;
          }
          if(c%5==0){
              f++;
          }
          System.out.println("Vuelta numero: "+c);
          c++;
          
        }
          System.out.println("El total de vueltas multiplos de 2 fueron: "+p+" de 3 fueron: "+t+" y de 5 fueron: "+f);
       
      }
}
