import java.util.*;

public class JogoDaForca {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	List<String> palavras = new ArrayList<>(Arrays.asList("carro", "moto", "caminhao", "bicicleta", "aviao", "barco", "lancha"));
	

	Random random = new Random();

	int indice = random.nextInt(palavras.size());

	String palavra = palavras.get(indice);
	char[] progresso = new char[palavra.length()];
	Arrays.fill(progresso, '_');

	        int tentativas = 6;
        boolean ganhou = false;

        while (tentativas > 0 && !ganhou) {
            System.out.print("\nPalavra: ");
			for (char c : progresso) {
   			 System.out.print(c + " ");
			}
			System.out.println();
            System.out.print("Chute uma letra: ");
            char chute = sc.next().charAt(0);

            boolean acertou = false;
            for (int i = 0; i < palavra.length(); i++) {
                if (palavra.charAt(i) == chute) {
                    progresso[i] = chute;
                    acertou = true;
                }
            }

            if (!acertou) {
                tentativas--;
                System.out.println("Errou! Tentativas restantes: " + tentativas);
            }


            if (new String(progresso).equals(palavra)) {
                ganhou = true;
            }
        }

        if (ganhou) {
            System.out.println("\nParabéns! Você acertou a palavra: " + palavra);
        } else {
            System.out.println("\nFim de jogo! A palavra era: " + palavra);
        }

        sc.close();
    }
}
