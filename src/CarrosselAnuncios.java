import java.util.Scanner;

class NoAnuncio {
    int id;
    String nomeEmpresa;
    String descricao;
    int exibicoes;
    NoAnuncio proximo;

    public NoAnuncio(int id, String nomeEmpresa, String descricao) {
        this.id = id;
        this.nomeEmpresa = nomeEmpresa;
        this.descricao = descricao;
        this.exibicoes = 0;
        this.proximo = null;
    }

    public void exibirAnuncio() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     ANÚNCIO EM EXIBIÇÃO           ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ ID: " + id);
        System.out.println("║ Empresa: " + nomeEmpresa);
        System.out.println("║ Descrição: " + descricao);
        System.out.println("║ Exibições: " + exibicoes);
        System.out.println("╚════════════════════════════════════╝\n");
    }
}

class ListaCircular {
    private NoAnuncio cabeca;
    private NoAnuncio atual;

    public ListaCircular() {
        this.cabeca = null;
        this.atual = null;
    }

    public void adicionarAnuncio(int id, String nomeEmpresa, String descricao) {
        NoAnuncio novoAnuncio = new NoAnuncio(id, nomeEmpresa, descricao);

        if (cabeca == null) {
            cabeca = novoAnuncio;
            novoAnuncio.proximo = cabeca;
            atual = cabeca;
        } else {
            NoAnuncio temp = cabeca;
            while (temp.proximo != cabeca) {
                temp = temp.proximo;
            }
            temp.proximo = novoAnuncio;
            novoAnuncio.proximo = cabeca;
        }
        System.out.println("✓ Anúncio adicionado: " + nomeEmpresa + " (ID: " + id + ")");
    }

    public void removerAnuncio(int id) {
        if (cabeca == null) {
            System.out.println("✗ Carrossel vazio.");
            return;
        }

        NoAnuncio temp = cabeca;
        NoAnuncio anterior = null;

        do {
            if (temp.id == id) {
                if (temp == cabeca && temp.proximo == cabeca) {
                    cabeca = null;
                    atual = null;
                    System.out.println("✓ Anúncio removido: ID " + id);
                    return;
                }

                if (temp == cabeca) {
                    NoAnuncio ultimo = cabeca;
                    while (ultimo.proximo != cabeca) {
                        ultimo = ultimo.proximo;
                    }
                    cabeca = cabeca.proximo;
                    ultimo.proximo = cabeca;
                    if (atual == temp) {
                        atual = cabeca;
                    }
                } else {
                    anterior.proximo = temp.proximo;
                    if (atual == temp) {
                        atual = temp.proximo;
                    }
                }

                System.out.println("✓ Anúncio removido: ID " + id);
                return;
            }
            anterior = temp;
            temp = temp.proximo;
        } while (temp != cabeca);

        System.out.println("✗ Anúncio com ID " + id + " não encontrado.");
    }

    public void exibirEAvancar() {
        if (atual == null) {
            System.out.println("✗ Carrossel vazio.");
            return;
        }

        atual.exibicoes++;
        atual.exibirAnuncio();
        atual = atual.proximo;
        System.out.println("→ Avançando para o próximo anúncio...");
    }

    public void listarCicloCompleto() {
        if (cabeca == null) {
            System.out.println("✗ Carrossel vazio.");
            return;
        }

        System.out.println("\n========== CICLO COMPLETO DE ANÚNCIOS ==========");
        NoAnuncio temp = cabeca;
        int posicao = 1;

        do {
            String marcador = (temp == atual) ? " [ATUAL]" : "";
            System.out.println(posicao + ". ID: " + temp.id + " | " + temp.nomeEmpresa +
                             " | Exibições: " + temp.exibicoes + marcador);
            temp = temp.proximo;
            posicao++;
        } while (temp != cabeca);

        System.out.println("================================================\n");
    }

    public void exibirComTempo(int segundos) {
        if (atual == null) {
            System.out.println("✗ Carrossel vazio.");
            return;
        }

        atual.exibicoes++;
        atual.exibirAnuncio();
        System.out.println("⏱ Tempo de exibição: " + segundos + " segundos");

        try {
            for (int i = segundos; i > 0; i--) {
                Thread.sleep(1000);
                if (i > 1) {
                    System.out.print(".");
                }
            }
            System.out.println("\n");
        } catch (InterruptedException e) {
            System.out.println("Interrompido.");
        }

        atual = atual.proximo;
        System.out.println("→ Avançando automaticamente...");
    }
}

public class CarrosselAnuncios {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaCircular carrossel = new ListaCircular();
        int opcao;

        do {
            System.out.println("\n========== PAINEL DIGITAL - CARROSSEL DE ANÚNCIOS ==========");
            System.out.println("1. Exibir e Avançar");
            System.out.println("2. Adicionar Anúncio");
            System.out.println("3. Remover Anúncio (por ID)");
            System.out.println("4. Listar Ciclo Completo");
            System.out.println("5. Exibir com Tempo Fixo (bônus)");
            System.out.println("0. Sair");
            System.out.println("============================================================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    carrossel.exibirEAvancar();
                    break;

                case 2:
                    System.out.print("ID do anúncio: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nome da Empresa: ");
                    String empresa = scanner.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = scanner.nextLine();
                    carrossel.adicionarAnuncio(id, empresa, descricao);
                    break;

                case 3:
                    System.out.print("Digite o ID do anúncio a remover: ");
                    int idRemover = scanner.nextInt();
                    scanner.nextLine();
                    carrossel.removerAnuncio(idRemover);
                    break;

                case 4:
                    carrossel.listarCicloCompleto();
                    break;

                case 5:
                    System.out.print("Tempo de exibição (segundos): ");
                    int tempo = scanner.nextInt();
                    scanner.nextLine();
                    carrossel.exibirComTempo(tempo);
                    break;

                case 0:
                    System.out.println("\nEncerrando o sistema. Até logo!");
                    break;

                default:
                    System.out.println("✗ Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
