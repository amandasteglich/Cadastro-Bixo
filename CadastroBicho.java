
/**
 * Escreva uma descrição da classe CadastroBixo aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class CadastroBicho {
    private Bicho[] vetor;
    private int index;

    public CadastroBicho(int tamanho) {
        vetor = new Bicho[tamanho];
        index = 0;
    }

    public boolean adicionaBicho(Bicho c) {
        if (index < vetor.length) {
            vetor[index] = c;
            index++;
            return true;
        }
        return false;
    }

    public void mostraTodos() {
        for (int i = 0; i < index; i++) {
            System.out.println("--- Posição " + i + " ---");
            System.out.println(vetor[i].toString());
        }
    }

    public int contaBichos() {
        return index;
    }

    public boolean procuraNome(String nome) {
        for (int i = 0; i < index; i++) {
            if (vetor[i].getNome().equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }

    public void removeNome(String nome) {
        for (int i = 0; i < index; i++) {
            if (vetor[i].getNome().equalsIgnoreCase(nome)) {
                for (int j = i; j < index - 1; j++) {
                    vetor[j] = vetor[j + 1];
                }
                index--;
                System.out.println("Bicho '" + nome + "' foi removido.");
                return;
            }
        }
        System.out.println("Bicho '" + nome + "' não foi encontrado.");
    }
}