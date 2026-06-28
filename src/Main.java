import model.*;
import service.*;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        prepFisicoService prepFisicoService = new prepFisicoService();
        TreinadorService treinadorService = new TreinadorService();
        ClubeService clubeService = new ClubeService();
        CategoriaService categoriaService = new CategoriaService();
        AtletaService atletaService = new AtletaService();
        FormularioService pseService = new FormularioService();
        FadigaService fadigaService = new FadigaService();

        int resposta = 0;

        while (resposta != 7) {
            System.out.println("\n==========================================");
            System.out.println("  SISTEMA DE MONITORAMENTO DE ATLETAS");
            System.out.println("==========================================");
            System.out.println("1 - Treinadores");
            System.out.println("2 - Preparadores Físicos");
            System.out.println("3 - Clubes");
            System.out.println("4 - Categorias");
            System.out.println("5 - Atletas");
            System.out.println("6 - PSE / Fadiga");
            System.out.println("7 - Sair");
            System.out.print("Escolha: ");
            resposta = entrada.nextInt();
            entrada.nextLine();

            switch (resposta) {

                case 1 -> menuTreinador(entrada, treinadorService);
                case 2 -> menuPrepFisico(entrada, prepFisicoService);
                case 3 -> menuClube(entrada, clubeService, treinadorService, prepFisicoService);
                case 4 -> menuCategoria(entrada, categoriaService, clubeService);
                case 5 -> menuAtleta(entrada, atletaService, categoriaService);
                case 6 -> menuPSE(entrada, atletaService, pseService, fadigaService);
                case 7 -> System.out.println("Encerrando o sistema.");
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    // treinador
    static void menuTreinador(Scanner entrada, TreinadorService treinadorService) {
        System.out.println("\n--- TREINADORES ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Atualizar");
        System.out.println("3 - Deletar");
        System.out.println("4 - Listar");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
        int op = entrada.nextInt();
        entrada.nextLine();

        switch (op) {
            case 1 -> {
                System.out.print("Nome do treinador: ");
                String nome = entrada.nextLine();
                Treinador t = treinadorService.cadastrar(nome);
                System.out.println(" Treinador cadastrado: " + t);
            }
            case 2 -> {
                listarTreinadores(treinadorService);
                System.out.print("ID do treinador a atualizar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                System.out.print("Novo nome: ");
                String novoNome = entrada.nextLine();
                Treinador atualizado = treinadorService.atualizar(id, novoNome);
                System.out.println(atualizado != null
                        ? "Treinador atualizado: " + atualizado
                        : "Treinador não encontrado!");
            }
            case 3 -> {
                listarTreinadores(treinadorService);
                System.out.print("ID do treinador a deletar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                boolean ok = treinadorService.deletar(id);
                System.out.println(ok ? "Treinador deletado!" : "Treinador não encontrado!");
            }
            case 4 -> listarTreinadores(treinadorService);
            case 0 -> System.out.println("Voltando...");
            default -> System.out.println("Opção inválida!");
        }
    }

    static void listarTreinadores(TreinadorService treinadorService) {
        System.out.println("\n-- Treinadores cadastrados --");
        List<Treinador> lista = treinadorService.listarTreinadores();
        if (lista.isEmpty()) {
            System.out.println("Nenhum treinador cadastrado.");
        } else {
            for (Treinador t : lista) {
                System.out.println(t.getId() + " - " + t.getNomeTreinador());
            }
        }
    }

    // prep fisico
    static void menuPrepFisico(Scanner entrada, prepFisicoService prepFisicoService) {
        System.out.println("\n--- PREPARADORES FÍSICOS ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Atualizar");
        System.out.println("3 - Deletar");
        System.out.println("4 - Listar");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
        int op = entrada.nextInt();
        entrada.nextLine();

        switch (op) {
            case 1 -> {
                System.out.print("Nome do preparador: ");
                String nome = entrada.nextLine();
                PrepFisico p = prepFisicoService.cadastrar(nome);
                System.out.println(" Preparador cadastrado: " + p);
            }
            case 2 -> {
                listarPreps(prepFisicoService);
                System.out.print("ID do preparador a atualizar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                System.out.print("Novo nome: ");
                String novoNome = entrada.nextLine();
                PrepFisico atualizado = prepFisicoService.atualizar(id, novoNome);
                System.out.println(atualizado != null
                        ? " Preparador atualizado: " + atualizado
                        : "Preparador não encontrado!");
            }
            case 3 -> {
                listarPreps(prepFisicoService);
                System.out.print("ID do preparador a deletar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                boolean ok = prepFisicoService.deletar(id);
                System.out.println(ok ? " Preparador deletado!" : "Preparador não encontrado!");
            }
            case 4 -> listarPreps(prepFisicoService);
            case 0 -> System.out.println("Voltando...");
            default -> System.out.println("Opção inválida!");
        }
    }

    static void listarPreps(prepFisicoService prepFisicoService) {
        System.out.println("\n-- Preparadores cadastrados --");
        List<PrepFisico> lista = prepFisicoService.listarPrepFisicos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum preparador cadastrado.");
        } else {
            for (PrepFisico p : lista) {
                System.out.println(p.getId() + " - " + p.getNomePrepFisico());
            }
        }
    }

   // clube
    static void menuClube(Scanner entrada, ClubeService clubeService,
                          TreinadorService treinadorService, prepFisicoService prepFisicoService) {
        System.out.println("\n--- CLUBES ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Atualizar");
        System.out.println("3 - Deletar");
        System.out.println("4 - Listar");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
        int op = entrada.nextInt();
        entrada.nextLine();

        switch (op) {
            case 1 -> {
                System.out.print("Nome do clube: ");
                String nome = entrada.nextLine();

                List<Treinador> treinadores = treinadorService.listarTreinadores();
                if (treinadores.isEmpty()) {
                    System.out.println("Nenhum treinador cadastrado! Cadastre primeiro.");
                    break;
                }
                System.out.println("\n-- Treinadores --");
                for (Treinador t : treinadores) {
                    System.out.println(t.getId() + " - " + t.getNomeTreinador());
                }
                System.out.print("ID do treinador: ");
                Long idT = entrada.nextLong();
                entrada.nextLine();

                List<PrepFisico> preps = prepFisicoService.listarPrepFisicos();
                if (preps.isEmpty()) {
                    System.out.println("Nenhum preparador cadastrado! Cadastre primeiro.");
                    break;
                }
                System.out.println("\n-- Preparadores --");
                for (PrepFisico p : preps) {
                    System.out.println(p.getId() + " - " + p.getNomePrepFisico());
                }
                System.out.print("ID do preparador: ");
                Long idP = entrada.nextLong();
                entrada.nextLine();

                Treinador treinador = treinadorService.buscarPorId(idT);
                PrepFisico prep = prepFisicoService.buscarPorId(idP);

                if (treinador == null || prep == null) {
                    System.out.println("Profissional não encontrado!");
                    break;
                }
                Clube clube = clubeService.cadastrar(nome, treinador, prep);
                System.out.println(" Clube cadastrado: " + clube);
            }
            case 2 -> {
                listarClubes(clubeService);
                System.out.print("ID do clube a atualizar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                System.out.print("Novo nome: ");
                String novoNome = entrada.nextLine();
                Clube atualizado = clubeService.atualizar(id, novoNome);
                System.out.println(atualizado != null
                        ? "Clube atualizado: " + atualizado
                        : "Clube não encontrado!");
            }
            case 3 -> {
                listarClubes(clubeService);
                System.out.print("ID do clube a deletar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                boolean ok = clubeService.deletar(id);
                System.out.println(ok ? " Clube deletado!" : "Clube não encontrado!");
            }
            case 4 -> listarClubes(clubeService);
            case 0 -> System.out.println("Voltando...");
            default -> System.out.println("Opção inválida!");
        }
    }

    static void listarClubes(ClubeService clubeService) {
        System.out.println("\n-- Clubes cadastrados --");
        List<Clube> lista = clubeService.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum clube cadastrado.");
        } else {
            for (Clube c : lista) {
                System.out.println(c.getId() + " - " + c.getNomeClube());
            }
        }
    }

   // categoria
    static void menuCategoria(Scanner entrada, CategoriaService categoriaService, ClubeService clubeService) {
        System.out.println("\n--- CATEGORIAS ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Atualizar");
        System.out.println("3 - Deletar");
        System.out.println("4 - Listar");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
        int op = entrada.nextInt();
        entrada.nextLine();

        switch (op) {
            case 1 -> {
                List<Clube> clubes = clubeService.listarTodos();
                if (clubes.isEmpty()) {
                    System.out.println("Nenhum clube cadastrado! Cadastre primeiro.");
                    break;
                }
                listarClubes(clubeService);
                System.out.print("ID do clube: ");
                Long idClube = entrada.nextLong();
                entrada.nextLine();
                Clube clube = clubeService.buscarPorId(idClube);
                if (clube == null) {
                    System.out.println("Clube não encontrado!");
                    break;
                }
                System.out.println("Categoria:");
                String cat = escolherCategoria(entrada);
                Categoria categoria = categoriaService.cadastrar(cat, clube);
                System.out.println("Categoria cadastrada: " + categoria);
            }
            case 2 -> {
                listarCategorias(categoriaService);
                System.out.print("ID da categoria a atualizar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                System.out.println("Nova categoria:");
                String novaCat = escolherCategoria(entrada);
                Categoria atualizada = categoriaService.atualizar(id, novaCat);
                System.out.println(atualizada != null
                        ? " Categoria atualizada: " + atualizada
                        : "Categoria não encontrada!");
            }
            case 3 -> {
                listarCategorias(categoriaService);
                System.out.print("ID da categoria a deletar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                boolean ok = categoriaService.deletar(id);
                System.out.println(ok ? "Categoria deletada!" : "Categoria não encontrada!");
            }
            case 4 -> listarCategorias(categoriaService);
            case 0 -> System.out.println("Voltando...");
            default -> System.out.println("Opção inválida!");
        }
    }

    static String escolherCategoria(Scanner entrada) {
        System.out.println("1 - Sub-12");
        System.out.println("2 - Sub-13");
        System.out.println("3 - Sub-14");
        System.out.println("4 - Sub-15");
        System.out.println("5 - Sub-17");
        System.out.println("6- Sub-20");
        System.out.print("Escolha: ");
        int op = entrada.nextInt();
        entrada.nextLine();
        return switch (op) {
            case 1 -> "Sub-12";
            case 2 -> "Sub-13";
            case 3 -> "Sub-14";
            case 4 -> "Sub-15";
            case 5 -> "Sub-17";
            case 6 -> "Sub-20";
            default -> "Sem categoria";
        };
    }

    // listar categorias
    static void listarCategorias(CategoriaService categoriaService) {
        System.out.println("\n-- Categorias cadastradas --");
        List<Categoria> lista = categoriaService.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
        } else {
            for (Categoria c : lista) {
                System.out.println(c.getId() + " - " + c.getNome());
            }
        }
    }

    // atleta
    static void menuAtleta(Scanner entrada, AtletaService atletaService, CategoriaService categoriaService) {
        System.out.println("\n--- ATLETAS ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Atualizar");
        System.out.println("3 - Deletar");
        System.out.println("4 - Listar");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
        int op = entrada.nextInt();
        entrada.nextLine();

        switch (op) {
            case 1 -> {
                List<Categoria> categorias = categoriaService.listarTodos();
                if (categorias.isEmpty()) {
                    System.out.println("Nenhuma categoria cadastrada! Cadastre primeiro.");
                    break;
                }
                listarCategorias(categoriaService);
                System.out.print("ID da categoria: ");
                Long idCat = entrada.nextLong();
                entrada.nextLine();
                Categoria cat = categoriaService.buscarPorId(idCat);
                if (cat == null) {
                    System.out.println("Categoria não encontrada!");
                    break;
                }
                System.out.print("Nome do atleta: ");
                String nome = entrada.nextLine();
                System.out.print("Idade: ");
                int idade = entrada.nextInt();
                entrada.nextLine();
                Atleta atleta = atletaService.cadastrar(nome, idade, cat);
                System.out.println("Atleta cadastrado: " + atleta);
            }
            case 2 -> {
                listarAtletas(atletaService);
                System.out.print("ID do atleta a atualizar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                System.out.print("Novo nome: ");
                String novoNome = entrada.nextLine();
                System.out.print("Nova idade: ");
                int novaIdade = entrada.nextInt();
                entrada.nextLine();
                Atleta atualizado = atletaService.atualizar(id, novoNome, novaIdade);
                System.out.println(atualizado != null
                        ? " Atleta atualizado: " + atualizado
                        : "Atleta não encontrado!");
            }
            case 3 -> {
                listarAtletas(atletaService);
                System.out.print("ID do atleta a deletar: ");
                Long id = entrada.nextLong();
                entrada.nextLine();
                boolean ok = atletaService.deletar(id);
                System.out.println(ok ? " Atleta deletado!" : "Atleta não encontrado!");
            }
            case 4 -> listarAtletas(atletaService);
            case 0 -> System.out.println("Voltando...");
            default -> System.out.println("Opção inválida!");
        }
    }

    // listar atleta
    static void listarAtletas(AtletaService atletaService) {
        System.out.println("\n-- Atletas cadastrados --");
        List<Atleta> lista = atletaService.listarAtletas();
        if (lista.isEmpty()) {
            System.out.println("Nenhum atleta cadastrado.");
        } else {
            for (Atleta a : lista) {
                System.out.println(a.getIdAtleta() + " - " + a.getNomeAtleta());
            }
        }
    }

// PSE e Fadiga
    static void menuPSE(Scanner entrada, AtletaService atletaService,
                        FormularioService pseService, FadigaService fadigaService) {
        System.out.println("\n--- PSE / FADIGA ---");
        System.out.println("1 - Preencher PSE");
        System.out.println("2 - Ver nível de fadiga");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
        int op = entrada.nextInt();
        entrada.nextLine();

        switch (op) {
            case 1 -> {
                listarAtletas(atletaService);
                System.out.print("ID do atleta: ");
                Long idAtleta = entrada.nextLong();
                entrada.nextLine();
                Atleta atletaSelecionado = atletaService.buscarPorId(idAtleta);
                if (atletaSelecionado == null) {
                    System.out.println("Atleta não encontrado!");
                    break;
                }

                System.out.println("Tipo de atividade:");
                System.out.println("1 - Treino tático");
                System.out.println("2 - Treino físico");
                System.out.println("3 - Jogo");
                System.out.println("4 - Treino técnico");
                System.out.print("Escolha: ");
                int opcaoAtividade = entrada.nextInt();
                entrada.nextLine();
                String tipoAtividade = switch (opcaoAtividade) {
                    case 1 -> "Treino tático";
                    case 2 -> "Treino físico";
                    case 3 -> "Jogo";
                    case 4 -> "Treino técnico";
                    default -> "Outro";
                };

                System.out.print("Horas de sono: ");
                int horasSono = entrada.nextInt(); entrada.nextLine();
                System.out.print("Qualidade do sono (1-10): ");
                int qualidadeSono = entrada.nextInt(); entrada.nextLine();
                System.out.print("Duração do treino (minutos): ");
                int duracaoTreino = entrada.nextInt(); entrada.nextLine();
                System.out.print("Intensidade (1-10): ");
                int intensidade = entrada.nextInt(); entrada.nextLine();
                System.out.print("Fadiga geral (1-10): ");
                int fadigaGeral = entrada.nextInt(); entrada.nextLine();
                System.out.print("Dor muscular (1-10): ");
                int dorMuscular = entrada.nextInt(); entrada.nextLine();
                System.out.print("Local da dor (ou 'nenhum'): ");
                String localDor = entrada.nextLine();
                System.out.print("Humor (1-10): ");
                int humor = entrada.nextInt(); entrada.nextLine();
                System.out.print("Motivação (1-10): ");
                int motivacao = entrada.nextInt(); entrada.nextLine();
                System.out.print("Observação: ");
                String observacao = entrada.nextLine();

                FormularioPSE formulario = pseService.cadastrar(
                        atletaSelecionado, tipoAtividade,
                        horasSono, qualidadeSono,
                        duracaoTreino, intensidade,
                         fadigaGeral, dorMuscular, localDor,
                        humor, motivacao, observacao
                );
                System.out.println("PSE preenchido: " + formulario);
            }
            case 2 -> {
                List<Atleta> atletasLista = atletaService.listarAtletas();
                if (atletasLista.isEmpty()) {
                    System.out.println("Nenhum atleta cadastrado!");
                    break;
                }
                System.out.println("\n-- Nível de fadiga --");
                for (Atleta a : atletasLista) {
                    List<FormularioPSE> formularios = pseService.listarPorAtleta(a.getIdAtleta());
                    if (!formularios.isEmpty()) {
                        FormularioPSE ultimo = formularios.get(formularios.size() - 1);
                        String nivel = fadigaService.calcularNivelFadiga(ultimo);
                        System.out.println(a.getNomeAtleta() + " → " + nivel);
                    } else {
                        System.out.println(a.getNomeAtleta() + " → Sem PSE preenchido");
                    }
                }
            }
            case 0 -> System.out.println("Voltando...");
            default -> System.out.println("Opção inválida!");
        }
    }
}