import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private static List<Veiculo> frota = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do{
            System.out.println("Sistema de gerenciamento de frota:");
            System.out.println("Escolha uma opcao: ");
            System.out.println("1: Cadastrar veiculo");
            System.out.println("2: Mover veiculo");
            System.out.println("3: Abastecer veiculo");
            System.out.println("4: Realizar manutencao em onibus");
            System.out.println("5: Exibir informacoes do veiculo");
            System.out.println("6: Sair");
            opcao = scanner.nextInt();
        
            switch(opcao){
                case 1:
                    cadastrarVeiculo();
                    break;
                case 2:
                    moverVeiculo();
                    break;
                case 3:
                    abastecerVeiculo();
                    break;
                case 4:
                    realizarManutencaoOnibus();
                    break;
                case 5:
                    exibirInformacoesVeiculo();
                    break;
                case 6:
                    System.out.println("Saindo");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        }while(opcao != 6);
        
        scanner.close();        
    }

    private static void cadastrarVeiculo(){
        System.out.println("Escolha um veiculo para cadastrar:");
        System.out.println("1: Carro");
        System.out.println("2: Caminhao");
        System.out.println("3: Onibus");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();
        System.out.print("Placa: ");
        String placa = scanner.nextLine();
        System.out.print("Nivel de combustivel em litros: ");
        double nivelCombustivel = scanner.nextDouble();
        System.out.print("Consumo de combustivel (litros/km): ");
        double consumoCombustivel = scanner.nextDouble();

        switch(tipo){
            case 1:
                Carro carro = new Carro(modelo, placa, nivelCombustivel, consumoCombustivel);
                frota.add(carro);
                System.out.println("Carro cadastrado");
                break;
            case 2:
                System.out.print("Carga em kg: ");
                double carga = scanner.nextDouble();
                Caminhao caminhao = new Caminhao(modelo, placa, nivelCombustivel, consumoCombustivel, carga);
                frota.add(caminhao);
                System.out.println("Caminhao cadastrado");
                break;
            case 3:
                System.out.print("Número de Passageiros: ");
                int nroPassageiros = scanner.nextInt();
                Onibus onibus = new Onibus(modelo, placa, nivelCombustivel, consumoCombustivel, nroPassageiros);
                frota.add(onibus);
                System.out.println("Ônibus cadastrado");
                break;
            default:
                System.out.println("Tipo de veiculo invalido");
                break;
        }
    }

    private static void moverVeiculo(){
        Veiculo veiculo = selecionarVeiculo();
        if(veiculo != null){
            System.out.print("Digite a distancia a ser percorrida em km: ");
            double distancia = scanner.nextDouble();
            veiculo.mover(distancia);
        }
    }

    private static void abastecerVeiculo(){
        Veiculo veiculo = selecionarVeiculo();
        if(veiculo != null){
            System.out.print("Digite a quantidade de combustivel a ser abastecida em litros: ");
            double litros = scanner.nextDouble();
            veiculo.abastecer(litros);
        }
    }

    private static void realizarManutencaoOnibus(){
        Onibus onibus =(Onibus)selecionarVeiculoPorTipo(Onibus.class);
        if(onibus != null){
            onibus.realizarManutencao();
        }else{
            System.out.println("Nenhum onibus encontrado na frota");
        }
    }

    private static Veiculo selecionarVeiculoPorTipo(Class<?> tipo){
        for(Veiculo veiculo : frota){
            if(tipo.isInstance(veiculo)){
                return veiculo;
            }
        }
        return null;
    }

    private static void exibirInformacoesVeiculo(){
        Veiculo veiculo = selecionarVeiculo();
        if(veiculo != null){
            if(veiculo instanceof Carro){
                ((Carro) veiculo).mostrarInformacoes();
            }else if(veiculo instanceof Caminhao){
                ((Caminhao) veiculo).mostrarInformacoes();
            }else if(veiculo instanceof Onibus){
                ((Onibus) veiculo).mostrarInformacoes();
            }
        }
    }

    private static Veiculo selecionarVeiculo() {
        if(frota.isEmpty()){
            System.out.println("Nenhum veiculo cadastrado.");
            return null;
        }
    
        System.out.println("Selecione um veiculo da lista:");
        for(int i = 0; i < frota.size(); i++){
            Veiculo veiculo = frota.get(i);
            if(veiculo instanceof Carro){
                System.out.println((i + 1) + ". Carro: " + ((Carro) veiculo).getModelo() + ", Placa: " + ((Carro) veiculo).getPlaca());
            }else if(veiculo instanceof Caminhao){
                System.out.println((i + 1) + ". Caminhao: " + ((Caminhao) veiculo).getModelo() + ", Placa: " + ((Caminhao) veiculo).getPlaca());
            }else if(veiculo instanceof Onibus){
                System.out.println((i + 1) + ". Onibus: " + ((Onibus) veiculo).getModelo() + ", Placa: " + ((Onibus) veiculo).getPlaca());
            }
        }
        int indice = scanner.nextInt() - 1;
    
        if(indice >= 0 && indice < frota.size()){
            return frota.get(indice);
        }else{
            System.out.println("Veiculo invalido");
            return null;
        }
    }
}