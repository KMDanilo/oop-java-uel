import java.util.ArrayList;
import java.security.SecureRandom;

public class Senhas {
   private ArrayList<Integer> senhas = new ArrayList<>();
   private SecureRandom aleatorio = new SecureRandom();

   public void novasenha(){
      int novasenha = aleatorio.nextInt(1000)+1;
      senhas.add(novasenha);
      System.out.println("Senha: " + novasenha);
   }

   public void excluirfila(int senha){
      if(senhas.remove(Integer.valueOf(senha))){
         System.out.println("Senha " + senha + " removida");
      }else{
         System.out.println("Senha não encontrada");
      }
   }

   public void atenderusuario(){
      if(senhas.isEmpty()){
         System.out.println("Fila vazia");
      }else{
         int senhaatendida = senhas.remove(0);
         System.out.printf("Senha atendida: %d\n", senhaatendida);
      }
   }

   public void buscarposicao(int senha){
      int posicao = senhas.indexOf(senha);
      if(posicao != -1){// -1 eh padrao java
         System.out.printf("A senha %d está na posição %d\n", senha, posicao + 1);
      }else{
         System.out.println("Senha não encontrada");
      }
   }

   public void imprimir(){
      if(senhas.isEmpty()){
         System.out.println("Vazio");
      }else{
         System.out.println("Senhas: ");
         for(int i = 0; i < senhas.size(); i++){
            int senha = senhas.get(i);
            System.out.println(senha + " ");//senha e um espaco do lado
         }
         System.out.println();//pra ficar mais formatado
      }
   }
}
