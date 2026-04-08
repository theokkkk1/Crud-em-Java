package DesafioChamado;

import java.util.ArrayList;

public class ChamadoService {
    ArrayList<Chamado> chamadoArrayList = new ArrayList<>();

    public void abrirChamado(Chamado c){
        chamadoArrayList.add(c);
    }
    public void listarChamado(){
        for (Chamado ch: chamadoArrayList){
            System.out.println(ch);
            if (chamadoArrayList.isEmpty()){
                System.out.println("Não hã chamados");
            }
        }
    }
    public void buscarChamado(int id){

        for (Chamado ch: chamadoArrayList){

            if (ch.getId() == id){
                System.out.println(ch);
                return;
            }
        }

        System.out.println("Chamado não encontrado");
    }
    public void atualizarChamado(int id, Status novoStatus){

        for (Chamado ch: chamadoArrayList){

            if (ch.getId() == id){

                if (ch.getStatus() == Status.Fechado){
                    System.out.println("Chamado já está resolvido");
                    return;
                }

                ch.setStatus(novoStatus);
                System.out.println("Status atualizado!");
                return;
            }
        }

        System.out.println("Chamado não encontrado");
    }
    public void resolverChamado(int id) {

        for (Chamado ch : chamadoArrayList) {

            if (ch.getId() == id) {

                if (ch.getStatus() == Status.Fechado) {
                    System.out.println("Chamado já está resolvido.");
                } else {
                    ch.setStatus(Status.Fechado);
                    System.out.println("Chamado resolvido com sucesso!");
                }

                return;
            }
        }

        System.out.println("Chamado não encontrado.");
    }
    }

