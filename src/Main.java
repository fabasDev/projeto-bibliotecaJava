import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcaoEscolhida = 0;

        Usuario usuario1 = new Usuario();
        usuario1.progresso = 0;

        double totalDeLivros = 8;
        double livrosLidos = 0;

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
        highPerformanceBrowserNetworking.titulo = "NetworkinHigh Performance Browserg";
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


        System.out.println("Bem vindo a biblioteca: TRILHA JAVA, " + usuario1.nomeUsuario);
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
                scanner.next();System.out.println("\nPressione ENTER para voltar ao menu...");
                scanner.nextLine();
                scanner.nextLine();
            }
            //Este duplo scanner serve para clicar enter ir direto ao menu, e não precisar digitar um numero e enter.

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
                System.out.println("\nPressione ENTER para voltar ao menu...");
                scanner.nextLine();
                scanner.nextLine();
            }

            else if (opcaoEscolhida == 2) {
                System.out.println("\n1- Entendendo algoritmos");
                System.out.println("2- Lógica de programação");
                System.out.println("3- Pro Git");
                System.out.println("4- NetworkinHigh Performance Browserg");
                System.out.println("5- Head first Java");
                System.out.println("6- Learning SQL");
                System.out.println("7- Designing Data-Intensive Applications");
                System.out.println("8- AI engineering");
                System.out.println("\nDigite o número do livro você leu: ");
                int numeroLivroEscolhido = scanner.nextInt();

                if (numeroLivroEscolhido == 1) {
                    entendendoAlgoritmos.lido = true;
                    livrosLidos++;
                    usuario1.progresso = (livrosLidos / totalDeLivros) * 100;
                    System.out.println("\nStatus alterado para lido.");
                } else if (numeroLivroEscolhido == 2) {
                    logicaDeProgramacao.lido = true;
                    System.out.println("\nStatus alterado para lido.");
                } else if (numeroLivroEscolhido == 3) {
                    proGit.lido = true;
                    System.out.println("\nStatus alterado para lido.");
                } else if (numeroLivroEscolhido == 4) {
                    highPerformanceBrowserNetworking.lido = true;
                    System.out.println("\nStatus alterado para lido.");
                } else if (numeroLivroEscolhido == 5) {
                    headFirstJava.lido = true;
                    System.out.println("\nStatus alterado para lido.");
                } else if (numeroLivroEscolhido == 6) {
                    learningSql.lido = true;
                    System.out.println("\nStatus alterado para lido.");
                } else if (numeroLivroEscolhido == 7) {
                    designingDataIntensiveApplications.lido = true;
                    System.out.println("\nStatus alterado para lido.");
                } else if (numeroLivroEscolhido == 8) {
                    aiEngineering.lido = true;
                    System.out.println("\nStatus alterado para lido.");
                } else {
                    System.out.println("\nNúmero inválido.");
                }

                System.out.println("\nPressione ENTER para voltar ao menu...");
                scanner.nextLine();
                scanner.nextLine();

            }

            else if (opcaoEscolhida == 3) {
                System.out.println("\n********************************************************************");
                System.out.println("Progresso de: " + usuario1.nomeUsuario.toUpperCase() + "\n");
                System.out.println("livros lidos: " + (int) livrosLidos + " de " + (int) totalDeLivros + " Livros");
                System.out.println("Progresso: " + usuario1.progresso + "%");
                System.out.println("********************************************************************");
            }

        }


    }
}
