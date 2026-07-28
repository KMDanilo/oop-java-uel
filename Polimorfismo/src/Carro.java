public class Carro implements Veiculo{
    private String modelo;
    private String placa;
    private double nivelCombustivel;
    private double consumoCombustivel;

    public Carro(String modelo, String placa, double nivelCombustivel, double consumoCombustivel){
        this.modelo = modelo;
        this.placa = placa;
        this.nivelCombustivel = nivelCombustivel;
        this.consumoCombustivel = consumoCombustivel;
    }

    @Override
    public void mover(double distancia){
        double combustivelNecessario = distancia * consumoCombustivel; 
        if(distancia > 0.0 || combustivelNecessario > nivelCombustivel){
            nivelCombustivel -= combustivelNecessario;
            System.out.println("O carro moveu" + distancia + "km");
        }else{
            System.out.println("Distancia invalida/Combustivel insuficiente");
        }
    }

    @Override
    public void abastecer(double litros){
        if(litros > 0.0){
            nivelCombustivel += litros;
            System.out.println("Carro abastecido com " + litros + " litros.");
        }else{
            System.out.println("Quantidade de combustivel invalido");
        }   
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


    public void mostrarInformacoes(){
        System.out.println("Carro [modelo=" + modelo + ", placa=" + placa + ", nivel de combustivel=" + nivelCombustivel + ", consumo de combustivel=" + consumoCombustivel + "]");
    }
}