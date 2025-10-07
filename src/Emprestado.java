public class Emprestado extends Exception {

  public Emprestado(String message) {
    super("O livro '" + message + "' já está emprestado.");
    //super(message);
    }
}
