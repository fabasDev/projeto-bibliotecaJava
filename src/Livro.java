public class Livro {
    String titulo;
    String autor;
    String genero;
    int anoDeLancamento;
    double avaliacao;

    void exibeFichaDoLivro(){
        System.out.println("\n- Livro " + titulo);
        System.out.println("Escrito por " + autor);
        System.out.println("Gênero: " + genero);
        System.out.println("Lançado em " + anoDeLancamento);
        System.out.println("Nota no Goodreads: " + avaliacao + "\n");
    }
}
