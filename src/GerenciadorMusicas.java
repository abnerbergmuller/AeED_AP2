import java.util.Scanner;

class NoMusica {
    String titulo;
    String artista;
    String album;
    int duracao;
    NoMusica proximo;
    NoMusica anterior;

    public NoMusica(String titulo, String artista, String album, int duracao) {
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.duracao = duracao;
        this.proximo = null;
        this.anterior = null;
    }

    public void exibirDetalhes() {
        int minutos = duracao / 60;
        int segundos = duracao % 60;
        System.out.println("\n♪ Tocando agora:");
        System.out.println("Título: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Álbum: " + album);
        System.out.println("Duração: " + minutos + ":" + String.format("%02d", segundos));
    }
}

class ListaDuplamenteEncadeada {
    private NoMusica cabeca;
    private NoMusica cauda;
    private NoMusica atual;

    public ListaDuplamenteEncadeada() {
        this.cabeca = null;
        this.cauda = null;
        this.atual = null;
    }

    public void adicionarNoInicio(String titulo, String artista, String album, int duracao) {
        NoMusica novaMusica = new NoMusica(titulo, artista, album, duracao);

        if (cabeca == null) {
            cabeca = novaMusica;
            cauda = novaMusica;
            atual = novaMusica;
        } else {
            novaMusica.proximo = cabeca;
            cabeca.anterior = novaMusica;
            cabeca = novaMusica;
        }
        System.out.println("✓ Música adicionada no início: " + titulo);
    }

    public void adicionarNoFim(String titulo, String artista, String album, int duracao) {
        NoMusica novaMusica = new NoMusica(titulo, artista, album, duracao);

        if (cauda == null) {
            cabeca = novaMusica;
            cauda = novaMusica;
            atual = novaMusica;
        } else {
            cauda.proximo = novaMusica;
            novaMusica.anterior = cauda;
            cauda = novaMusica;
        }
        System.out.println("✓ Música adicionada no fim: " + titulo);
    }

    public void adicionarNaPosicao(String titulo, String artista, String album, int duracao, int posicao) {
        if (posicao <= 1) {
            adicionarNoInicio(titulo, artista, album, duracao);
            return;
        }

        NoMusica temp = cabeca;
        int contador = 1;

        while (temp != null && contador < posicao - 1) {
            temp = temp.proximo;
            contador++;
        }

        if (temp == null) {
            adicionarNoFim(titulo, artista, album, duracao);
            return;
        }

        if (temp.proximo == null) {
            adicionarNoFim(titulo, artista, album, duracao);
            return;
        }

        NoMusica novaMusica = new NoMusica(titulo, artista, album, duracao);
        novaMusica.proximo = temp.proximo;
        novaMusica.anterior = temp;
        temp.proximo.anterior = novaMusica;
        temp.proximo = novaMusica;

        System.out.println("✓ Música adicionada na posição " + posicao + ": " + titulo);
    }

    public void removerPorTitulo(String titulo) {
        if (cabeca == null) {
            System.out.println("✗ Playlist vazia.");
            return;
        }

        NoMusica temp = cabeca;

        while (temp != null && !temp.titulo.equalsIgnoreCase(titulo)) {
            temp = temp.proximo;
        }

        if (temp == null) {
            System.out.println("✗ Música não encontrada: " + titulo);
            return;
        }

        if (temp == cabeca && temp == cauda) {
            cabeca = null;
            cauda = null;
            atual = null;
        } else if (temp == cabeca) {
            cabeca = cabeca.proximo;
            cabeca.anterior = null;
            if (atual == temp) {
                atual = cabeca;
            }
        } else if (temp == cauda) {
            cauda = cauda.anterior;
            cauda.proximo = null;
            if (atual == temp) {
                atual = cauda;
            }
        } else {
            temp.anterior.proximo = temp.proximo;
            temp.proximo.anterior = temp.anterior;
            if (atual == temp) {
                atual = temp.proximo;
            }
        }

        System.out.println("✓ Música removida: " + titulo);
    }

    public void proximaMusica() {
        if (atual == null) {
            System.out.println("✗ Playlist vazia.");
            return;
        }

        if (atual.proximo != null) {
            atual = atual.proximo;
            System.out.println("→ Avançando para: " + atual.titulo);
        } else {
            System.out.println("✗ Você já está na última música.");
        }
    }

    public void musicaAnterior() {
        if (atual == null) {
            System.out.println("✗ Playlist vazia.");
            return;
        }

        if (atual.anterior != null) {
            atual = atual.anterior;
            System.out.println("← Voltando para: " + atual.titulo);
        } else {
            System.out.println("✗ Você já está na primeira música.");
        }
    }

    public void tocarMusica() {
        if (atual == null) {
            System.out.println("✗ Playlist vazia.");
            return;
        }
        atual.exibirDetalhes();
    }

    public void listarMusicas() {
        if (cabeca == null) {
            System.out.println("✗ Playlist vazia.");
            return;
        }

        System.out.println("\n========== PLAYLIST ==========");
        NoMusica temp = cabeca;
        int posicao = 1;

        while (temp != null) {
            String marcador = (temp == atual) ? " ♪ [TOCANDO]" : "";
            int minutos = temp.duracao / 60;
            int segundos = temp.duracao % 60;
            System.out.println(posicao + ". " + temp.titulo + " - " + temp.artista +
                             " (" + minutos + ":" + String.format("%02d", segundos) + ")" + marcador);
            temp = temp.proximo;
            posicao++;
        }
        System.out.println("==============================\n");
    }

    public void ordenarPorTitulo() {
        if (cabeca == null || cabeca.proximo == null) {
            System.out.println("✓ Playlist já está ordenada ou vazia.");
            return;
        }

        boolean trocou;
        do {
            trocou = false;
            NoMusica temp = cabeca;

            while (temp.proximo != null) {
                if (temp.titulo.compareToIgnoreCase(temp.proximo.titulo) > 0) {
                    String tituloTemp = temp.titulo;
                    String artistaTemp = temp.artista;
                    String albumTemp = temp.album;
                    int duracaoTemp = temp.duracao;

                    temp.titulo = temp.proximo.titulo;
                    temp.artista = temp.proximo.artista;
                    temp.album = temp.proximo.album;
                    temp.duracao = temp.proximo.duracao;

                    temp.proximo.titulo = tituloTemp;
                    temp.proximo.artista = artistaTemp;
                    temp.proximo.album = albumTemp;
                    temp.proximo.duracao = duracaoTemp;

                    trocou = true;
                }
                temp = temp.proximo;
            }
        } while (trocou);

        System.out.println("✓ Playlist ordenada por título.");
    }

    public void ordenarPorArtista() {
        if (cabeca == null || cabeca.proximo == null) {
            System.out.println("✓ Playlist já está ordenada ou vazia.");
            return;
        }

        boolean trocou;
        do {
            trocou = false;
            NoMusica temp = cabeca;

            while (temp.proximo != null) {
                if (temp.artista.compareToIgnoreCase(temp.proximo.artista) > 0) {
                    String tituloTemp = temp.titulo;
                    String artistaTemp = temp.artista;
                    String albumTemp = temp.album;
                    int duracaoTemp = temp.duracao;

                    temp.titulo = temp.proximo.titulo;
                    temp.artista = temp.proximo.artista;
                    temp.album = temp.proximo.album;
                    temp.duracao = temp.proximo.duracao;

                    temp.proximo.titulo = tituloTemp;
                    temp.proximo.artista = artistaTemp;
                    temp.proximo.album = albumTemp;
                    temp.proximo.duracao = duracaoTemp;

                    trocou = true;
                }
                temp = temp.proximo;
            }
        } while (trocou);

        System.out.println("✓ Playlist ordenada por artista.");
    }

    public void buscarPorTitulo(String titulo) {
        if (cabeca == null) {
            System.out.println("✗ Playlist vazia.");
            return;
        }

        NoMusica temp = cabeca;
        boolean encontrou = false;

        System.out.println("\n========== RESULTADOS DA BUSCA ==========");
        while (temp != null) {
            if (temp.titulo.toLowerCase().contains(titulo.toLowerCase())) {
                int minutos = temp.duracao / 60;
                int segundos = temp.duracao % 60;
                System.out.println("• " + temp.titulo + " - " + temp.artista +
                                 " (" + minutos + ":" + String.format("%02d", segundos) + ")");
                encontrou = true;
            }
            temp = temp.proximo;
        }

        if (!encontrou) {
            System.out.println("✗ Nenhuma música encontrada com: " + titulo);
        }
        System.out.println("=========================================\n");
    }
}

public class GerenciadorMusicas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaDuplamenteEncadeada playlist = new ListaDuplamenteEncadeada();
        int opcao;

        do {
            System.out.println("\n========== GERENCIADOR DE MÚSICAS ==========");
            System.out.println("1. Próxima música");
            System.out.println("2. Música anterior");
            System.out.println("3. Ordenar playlist por título");
            System.out.println("4. Ordenar playlist por artista");
            System.out.println("5. Tocar música (exibir detalhes)");
            System.out.println("6. Adicionar música no início");
            System.out.println("7. Adicionar música no fim");
            System.out.println("8. Adicionar música em posição específica");
            System.out.println("9. Remover música");
            System.out.println("10. Listar músicas");
            System.out.println("11. Buscar música por título");
            System.out.println("0. Sair");
            System.out.println("============================================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    playlist.proximaMusica();
                    break;

                case 2:
                    playlist.musicaAnterior();
                    break;

                case 3:
                    playlist.ordenarPorTitulo();
                    break;

                case 4:
                    playlist.ordenarPorArtista();
                    break;

                case 5:
                    playlist.tocarMusica();
                    break;

                case 6:
                    System.out.print("Título: ");
                    String titulo1 = scanner.nextLine();
                    System.out.print("Artista: ");
                    String artista1 = scanner.nextLine();
                    System.out.print("Álbum: ");
                    String album1 = scanner.nextLine();
                    System.out.print("Duração (segundos): ");
                    int duracao1 = scanner.nextInt();
                    scanner.nextLine();
                    playlist.adicionarNoInicio(titulo1, artista1, album1, duracao1);
                    break;

                case 7:
                    System.out.print("Título: ");
                    String titulo2 = scanner.nextLine();
                    System.out.print("Artista: ");
                    String artista2 = scanner.nextLine();
                    System.out.print("Álbum: ");
                    String album2 = scanner.nextLine();
                    System.out.print("Duração (segundos): ");
                    int duracao2 = scanner.nextInt();
                    scanner.nextLine();
                    playlist.adicionarNoFim(titulo2, artista2, album2, duracao2);
                    break;

                case 8:
                    System.out.print("Posição: ");
                    int posicao = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Título: ");
                    String titulo3 = scanner.nextLine();
                    System.out.print("Artista: ");
                    String artista3 = scanner.nextLine();
                    System.out.print("Álbum: ");
                    String album3 = scanner.nextLine();
                    System.out.print("Duração (segundos): ");
                    int duracao3 = scanner.nextInt();
                    scanner.nextLine();
                    playlist.adicionarNaPosicao(titulo3, artista3, album3, duracao3, posicao);
                    break;

                case 9:
                    System.out.print("Digite o título da música a remover: ");
                    String tituloRemover = scanner.nextLine();
                    playlist.removerPorTitulo(tituloRemover);
                    break;

                case 10:
                    playlist.listarMusicas();
                    break;

                case 11:
                    System.out.print("Digite o título (ou parte) para buscar: ");
                    String tituloBusca = scanner.nextLine();
                    playlist.buscarPorTitulo(tituloBusca);
                    break;

                case 0:
                    System.out.println("\nEncerrando o gerenciador. Até logo!");
                    break;

                default:
                    System.out.println("✗ Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
