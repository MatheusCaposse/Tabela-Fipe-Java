package br.com.fipe.principal;

import br.com.fipe.models.Carro;
import br.com.fipe.models.DadosBusca;
import br.com.fipe.models.Modelos;
import br.com.fipe.service.Conversor;
import br.com.fipe.service.Http;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Principal {

    public void limparTela(){
        for(int i = 0; i < 50; i++){
            System.out.println();
        }
    }

    private final String URL = "https://parallelum.com.br/fipe/api/v1/";
    private Http busca = new Http();
    private Scanner l = new Scanner(System.in);
    private Conversor conversor = new Conversor();

    public void exibeMenu(){
        System.out.println("""
                ---------------- Busca Fipe ----------------
                Escolha um modelo:
                
                1- carros
                
                2- caminhao
                
                3- motos
                
                --------------------------------------------
                """);

        String modelo = l.next();

        String endereco = null;

        boolean sair = false;
        while(!sair){
            if("carros".contains(modelo) || modelo.equalsIgnoreCase("1")){
                modelo = "carros";
                break;
            } else if("caminhao".contains(modelo) || modelo.equalsIgnoreCase("2")){
                modelo = "caminhoes";
                break;
            } else if ("moto".contains(modelo) || modelo.equalsIgnoreCase("3") ) {
                modelo = "motos";
                break;
            }
        }

        limparTela(); //limpando tela

        endereco = URL + modelo + "/marcas";

        String json = busca.fazerBusca(endereco);

        var marcas = conversor.converterLista(json, DadosBusca.class);
        marcas.stream()
                .sorted(Comparator.comparing(DadosBusca::codigo))
                .forEach(e-> System.out.printf("Marca: %-20s | Codigo: %-5s%n", e.nome(), e.codigo()));

        System.out.println("\nDigite o codigo da marca:  ");

        String escolhaMarca = l.next();
        endereco = endereco + "/" + escolhaMarca + "/modelos";

        limparTela(); //limpando tela

        json = busca.fazerBusca(endereco);

        var modelos = conversor.converterDados(json, Modelos.class);
        modelos.modelos().stream()
                .sorted(Comparator.comparing(DadosBusca::codigo))
                .forEach(e-> System.out.printf("Modelos: %-40s | Codigo: %-5s%n", e.nome(), e.codigo()));

        System.out.println("\nDigite o nome do modelo que deseja buscar: ");
        l.nextLine();
        String carro = l.nextLine();

        limparTela(); //limpando tela

        List<DadosBusca> modelosFiltrados = modelos.modelos().stream()
                .filter(m-> m.nome().toLowerCase().contains(carro.toLowerCase()))
                .toList();
        modelosFiltrados.forEach(m-> System.out.printf("Modelos: %-40s | Codigo: %-5s%n", m.nome(), m.codigo()));

        System.out.println("Digite o codigo do modelo: ");
        String codigoModelo = l.next();

        endereco = endereco + "/" + codigoModelo + "/anos";

        limparTela(); //limpando tela

        json = busca.fazerBusca(endereco);
        var modelosAnos = conversor.converterLista(json, DadosBusca.class);

        modelosAnos.stream()
                .forEach(e-> System.out.printf("Ano: %-20s | Codigo: %-5s%n", e.nome(), e.codigo()));

        System.out.println("Digite o codigo do modelo: ");
        String codigoModeloAno = l.next();

        endereco = endereco + "/" + codigoModeloAno;
        json = busca.fazerBusca(endereco);
        Carro informacaoCarro = conversor.converterDados(json, Carro.class);

        List<Carro> veiculo =new ArrayList<>();

        veiculo.add(informacaoCarro);

        veiculo.stream()
                .forEach(i -> System.out.println("\nMarca: " + i.marca() + "\nModelo: " + i.modelo() + "\nAno: " + i.ano() + "\nValor : " + i.valor() + "\nCombustão: " + i.combustivel()));





    }
}
