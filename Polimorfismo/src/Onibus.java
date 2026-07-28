public class Onibus implements Veiculo, Manutencao{
    private String modelo;
    private String placa;
    private double nivelCombustivel;
    private double consumoCombustivel;
    private int nroPassageiros;
    private double kmPosManutencao;

    public Onibus(String modelo, String placa, double nivelCombustivel, double consumoCombustivel, int nroPassageiros) {
        this.modelo = modelo;
        this.placa = placa;
        this.nivelCombustivel = nivelCombustivel;
        this.consumoCombustivel = consumoCombustivel;
        this.nroPassageiros = nroPassageiros;
        this.kmPosManutencao = 0;
    }    

    @Override
    public void mover(double distancia){
        double combustivelNecessario = distancia * (consumoCombustivel * (1 + (nroPassageiros * 0.0196)));
        if(distancia > 0.0 || combustivelNecessario > nivelCombustivel){
            nivelCombustivel -= combustivelNecessario;
            kmPosManutencao += distancia;
            System.out.println("O onibus moveu" + distancia + "km");
        }else{
            System.out.println("Distancia invalida/Combustivel insuficiente");
        }
    }

    @Override
    public void abastecer(double litros){
        if(litros > 0.0){
            nivelCombustivel += litros;
            System.out.println("Onibus abastecido com " + litros + " litros.");
        }else{
            System.out.println("Quantidade de combustivel invalido");
        }
    }

    @Override
    public void realizarManutencao(){
        kmPosManutencao = 0;
        System.out.println("Manutencao realizada");
    }

    public String getModelo(){
        return modelo;
    }

    public String getPlaca(){
        return placa;
    }

    public double getNivelCombustivel(){
        return nivelCombustivel;
    }

    public double getConsumoCombustivel(){
        return consumoCombustivel;
    }

    public int getNroPassageiros(){
        return nroPassageiros;
    }

    public double getKmPosManutencao(){
        return kmPosManutencao;
    }

    public void mostrarInformacoes(){
        System.out.println("Onibus [modelo=" + modelo + ", placa=" + placa + ", nivel de combustivel=" + nivelCombustivel + ", consumo de combustivel=" + consumoCombustivel + ", numero de passageiros=" + nroPassageiros + ", km pos manutencao=" + kmPosManutencao + "]");
    }
}