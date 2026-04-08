package DesafioChamado;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
        ChamadoService chamado = new ChamadoService();
        Scanner scanner = new Scanner(System.in);
        int escolhadoUsuario = 0;
        while (escolhadoUsuario != 6){
        System.out.println("===== SISTEMA DE CHAMADOS =====");
        System.out.println("1 - Abrir chamado");
        System.out.println("2 - Listar chamados");
        System.out.println("3 - Buscar chamado");
        System.out.println("4 - Atualizar status");
        System.out.println("5 - Resolver chamado");
        System.out.println("6 - Sair");
        System.out.print("Escolha uma opção: ");
        escolhadoUsuario = scanner.nextInt();
        scanner.nextLine();
        switch (escolhadoUsuario){
            case 1:
                System.out.println("Digite o ID do chamado:");
                int id = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Digite o título:");
                String titulo = scanner.nextLine();

                System.out.println("Digite a descrição:");
                String descricao = scanner.nextLine();

                System.out.println("Digite o nome do usuário:");
                String usuario = scanner.nextLine();

                System.out.println("Digite a prioridade (BAIXA, MEDIA, ALTA):");
                String prioridade = scanner.nextLine();

                Chamado cADD = new Chamado(id, titulo, descricao, usuario, prioridade, Status.ABERTO);
                chamado.abrirChamado(cADD);
                break;
            case 2 :
                chamado.listarChamado();
                break;
            case 3:
                System.out.println("Digite o ID do chamado que deseja buscar:");
                id = scanner.nextInt();
                scanner.nextLine();
                Chamado cId = new Chamado();
                cId.setId(id);
                chamado.buscarChamado(cId.getId());

                break;
            case 4:
                System.out.println("Digite o ID do chamado que deseja atualizar:");
                id = scanner.nextInt();
                scanner.nextLine();
                System.out.println("Digite o Status do chamado");
                Chamado cAtt = new Chamado();
                cAtt.setId(id);
                chamado.atualizarChamado(cAtt.getId(), Status.Fechado);
                break;
            case 5:
                System.out.println("Digite o ID do chamado que deseja resolver:");
                id = scanner.nextInt();
                scanner.nextLine();
                Chamado cr = new Chamado();
                cr.setId(id);
                chamado.resolverChamado(cr.getId());
                break;
            case 6:
                break;
        }
        }
        scanner.close(); }
}
