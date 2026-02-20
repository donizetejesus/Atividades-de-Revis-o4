import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Playlist playlist = new Playlist();

        while (true) {
            System.out.println("\n=== GERENCIADOR DE PLAYLIST ===");
            System.out.println("1. Adicionar música");
            System.out.println("2. Remover música");
            System.out.println("3. Buscar música");
            System.out.println("4. Listar músicas");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = sc.nextLine();

            switch (opcao) {
                case "1":
                    System.out.print("Título da música: ");
                    String titulo = sc.nextLine();
                    System.out.print("Artista: ");
                    String artista = sc.nextLine();
                    playlist.adicionarMusica(titulo, artista);
                    break;
                case "2":
                    System.out.print("Título da música a remover: ");
                    titulo = sc.nextLine();
                    playlist.removerMusica(titulo);
                    break;
                case "3":
                    System.out.print("Título da música a buscar: ");
                    titulo = sc.nextLine();
                    playlist.buscarMusica(titulo);
                    break;
                case "4":
                    playlist.listarMusicas();
                    break;
                case "5":
                    System.out.println("Encerrando programa.");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}