public class Playlist {
    private Musica primeira;

    public void adicionarMusica(String titulo, String artista) {
        Musica nova = new Musica(titulo, artista);
        if (primeira == null) {
            primeira = nova;
        } else {
            Musica atual = primeira;
            while (atual.proxima != null) {
                atual = atual.proxima;
            }
            atual.proxima = nova;
        }
        System.out.println("Música adicionada com sucesso.");
    }

    public void removerMusica(String titulo) {
        if (primeira == null) {
            System.out.println("Playlist vazia.");
            return;
        }

        if (primeira.titulo.equalsIgnoreCase(titulo)) {
            primeira = primeira.proxima;
            System.out.println("Música removida.");
            return;
        }

        Musica anterior = primeira;
        Musica atual = primeira.proxima;
        while (atual != null) {
            if (atual.titulo.equalsIgnoreCase(titulo)) {
                anterior.proxima = atual.proxima;
                System.out.println("Música removida.");
                return;
            }
            anterior = atual;
            atual = atual.proxima;
        }
        System.out.println("Música não encontrada.");
    }

    public void buscarMusica(String titulo) {
        Musica atual = primeira;
        while (atual != null) {
            if (atual.titulo.equalsIgnoreCase(titulo)) {
                System.out.println("Música encontrada: " + atual);
                return;
            }
            atual = atual.proxima;
        }
        System.out.println("Música não encontrada.");
    }

    public void listarMusicas() {
        if (primeira == null) {
            System.out.println("Playlist vazia.");
            return;
        }
        System.out.println("\n--- Playlist ---");
        Musica atual = primeira;
        while (atual != null) {
            System.out.println(atual);
            atual = atual.proxima;
        }
        System.out.println("-----------------\n");
    }
}