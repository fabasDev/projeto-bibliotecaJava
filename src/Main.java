import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcaoEscolhida = 0;

        Usuario usuario1 = new Usuario();
        usuario1.progresso = 0;

        Livro entendendoAlgoritmos = new Livro();
        entendendoAlgoritmos.titulo = "Entendendo Algoritmos";
        entendendoAlgoritmos.autor = "Aditya Bhargava";
        entendendoAlgoritmos.genero = "Algoritmos";
        entendendoAlgoritmos.anoDeLancamento = 2016;
        entendendoAlgoritmos.avaliacao = 4.4;

        Livro logicaDeProgramacao = new Livro();
        logicaDeProgramacao.titulo = "Lógica de Programação";
        logicaDeProgramacao.autor = "Forbellone e Eberspächer";
        logicaDeProgramacao.genero = "Lógica de programação";
        logicaDeProgramacao.anoDeLancamento = 1993;
        logicaDeProgramacao.avaliacao = 4.8;

        Livro proGit = new Livro();
        proGit.titulo = "Pro Git";
        proGit.autor = "Scott Chacon e Ben Straub";
        proGit.genero = "Git/GitHub";
        proGit.anoDeLancamento = 2009;
        proGit.avaliacao = 4.2;

        Livro highPerformanceBrowserNetworking = new Livro();
        highPerformanceBrowserNetworking.titulo = "High Performance Browser Networking";
        highPerformanceBrowserNetworking.autor = "Ilya Grigorik";
        highPerformanceBrowserNetworking.genero = "Internet/Redes";
        highPerformanceBrowserNetworking.anoDeLancamento = 2013;
        highPerformanceBrowserNetworking.avaliacao = 4.5;

        Livro headFirstJava = new Livro();
        headFirstJava.titulo = "Head First Java";
        headFirstJava.autor = "Kathy Sierra e Bert Bates";
        headFirstJava.genero = "Java";
        headFirstJava.anoDeLancamento = 2003;
        headFirstJava.avaliacao = 4.6;

        Livro aiEngineering = new Livro();
        aiEngineering.titulo = "AI Engineering";
        aiEngineering.autor = "Chip Huyen";
        aiEngineering.genero = "IA";
        aiEngineering.anoDeLancamento = 2025;
        aiEngineering.avaliacao = 4.4;


        Livro learningSql = new Livro();
        learningSql.titulo = "Learning SQL";
        learningSql.autor = "Alan Beaulieu";
        learningSql.genero = "Banco de dados";
        learningSql.anoDeLancamento = 2005;
        learningSql.avaliacao = 4.0;

        Livro designingDataIntensiveApplications = new Livro();
        designingDataIntensiveApplications.titulo = "Designing Data-Intensive Applications";
        designingDataIntensiveApplications.autor = "Martin Kleppmann";
        designingDataIntensiveApplications.genero = "Dados";
        designingDataIntensiveApplications.anoDeLancamento = 2017;
        designingDataIntensiveApplications.avaliacao = 4.7;


        System.out.println("Bem vindo a biblioteca: TRILHA JAVA!");
        System.out.println("\n Digite seu nome para acessar sua biblioteca: ");
        usuario1.nomeUsuario = scanner.nextLine();

        while (opcaoEscolhida != 4) {
            System.out.println("\n1- Listar livros na ordem sugerida");
            System.out.println("2- Marcar livro como lido");
            System.out.println("3- Acompanhar progresso");
            System.out.println("4- Sair");
            System.out.println("\nEscolha uma opção de 1 a 4: ");
            opcaoEscolhida = scanner.nextInt();

            if (opcaoEscolhida <= 0 || opcaoEscolhida >4) {
                System.out.println("\nOpção inválida, você deve escolher uma opção de 1 a 4\n");
                System.out.println("\"Digite qualquer tecla e de ENTER para voltar ao menu... \"");
                scanner.next();
            }

            else if (opcaoEscolhida == 1) {
                System.out.println("\n************************************************");
                entendendoAlgoritmos.exibeFichaDoLivro();
                logicaDeProgramacao.exibeFichaDoLivro();
                proGit.exibeFichaDoLivro();
                highPerformanceBrowserNetworking.exibeFichaDoLivro();
                headFirstJava.exibeFichaDoLivro();
                learningSql.exibeFichaDoLivro();
                designingDataIntensiveApplications.exibeFichaDoLivro();
                aiEngineering.exibeFichaDoLivro();
                System.out.println("************************************************\n");
                System.out.println("Digite qualquer tecla e de ENTER para voltar ao menu... ");
                scanner.next();
            }

        }


    }
}
