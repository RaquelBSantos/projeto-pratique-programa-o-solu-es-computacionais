import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {

    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime horario;
    private String descricao;

    // Construtor
    public Evento(String nome, String endereco, String categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getCategoria() {
        return categoria;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public String getDescricao() {
        return descricao;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        return "Evento: " + nome + "\n" +
               "  - Categoria: " + categoria + "\n" +
               "  - Local: " + endereco + "\n" +
               "  - Data/Hora: " + horario.format(formatter) + "\n" +
               "  - Descrição: " + descricao + "\n";
    }
}