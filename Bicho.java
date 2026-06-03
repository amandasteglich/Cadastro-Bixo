
/**
 * Escreva uma descrição da classe Bicho aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class Bicho
{
    private String nome;
    private int idade;
    private String cor;
    
    public Bicho(String nome, int idade, String cor){
        this.nome = nome;
        this.idade = idade;
        this.cor = cor;
    }
    
    public String getNome(){
        return nome;
    }
    
    public int getIdade(){
        return idade;
    }
    
    public String getCor(){
        return cor;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setIdade(int idade){
        this.idade = idade;
    }
    
    public void setCor(String cor){
        this.cor = cor;
    }
    
    public String toString(){
        return "Nome: " + nome + 
               " | Idade: " + idade + 
               " | Cor: " + cor;
    }    
}