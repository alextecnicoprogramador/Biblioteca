public class Livro {
    private String titulo;
    private String autor;
    protected boolean disponivel;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public void emprestar() throws Emprestado {
        if (disponivel) {
            System.out.printf("Emprestando livro %s do autor %s.\n", getTitulo(), getAutor());
            disponivel = false;
        } else {
            System.out.println(new Emprestado(titulo));
            //System.out.println(new Emprestado("O livro " + getTitulo() + " já está emprestado."));
        }

    }

    public void devolver() {
        System.out.printf("Recebendo livro %s do autor %s.\n", getTitulo(), getAutor());
        disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "Titulo = " + titulo +
                " - Autor = " + autor +
                " - Disponivel = " + disponivel +
                '}';
    }
}
