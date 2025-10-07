//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{

    public static void main(String[] args) throws Emprestado {
        System.out.println("================================================");
        Livro[] livros = {
                new Livro("java","Jose"),
                new Livro("Python", "Adão")
        };

        System.out.println(livros[0]);
        livros[0].emprestar();
        System.out.println(livros[0]);
        livros[0].emprestar();
        System.out.println(livros[0]);
        livros[0].devolver();
        System.out.println(livros[0]);

        System.out.println("================================================");

        Livro livro1 = new Livro("HTML", "Edu");
        Livro livro2 = new Livro("C++","Jose");

        System.out.println(livro1);
        livro1.emprestar();
        System.out.println(livro1);
        livro1.emprestar();
        System.out.println(livro1);
        livro1.devolver();
        System.out.println(livro1);

    }
}