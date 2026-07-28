public class Caminhao implements Veiculo{
    private String modelo;
    private String placa;
    private double nivelCombustivel;
    private double consumoCombustivel;
    private double carga;

    public Caminhao(String modelo, String placa, double nivelCombustivel, double consumoCombustivel, double carga){
        this.modelo = modelo;
        this.placa = placa;
        this.nivelCombustivel = nivelCombustivel;
        this.consumoCombustivel = consumoCombustivel;
        this.carga = carga;
    }

    @Override
    public void mover(double distancia){
        double combustivelNecessario = distancia * (consumoCombustivel * (1 + (carga * 0.00028)));//Segundo a GM, a cada 35 kg adicionais, o consumo aumenta 1%, entao para 1kg
        if(distancia > 0.0 || combustivelNecessario > nivelCombustivel){
            nivelCombustivel -= combustivelNecessario;
            System.out.println("O caminhao moveu" + distancia + "km");
        }else{
            System.out.println("Distancia invalida/Combustivel insuficiente");
        }
    }

    @Override
    public void abastecer(double litros){
        if(litros > 0.0){
            nivelCombustivel += litros;
            System.out.println("Caminhao abastecido com " + litros + " litros");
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

    public double getCarga(){
        return carga;
    }

    public void mostrarInformacoes(){
        System.out.println("Caminhao [modelo=" + modelo + ", placa=" + placa + ", nivel de combustivel=" + nivelCombustivel + ", consumo de combustivel=" + consumoCombustivel + ", carga=" + carga + "]");
    }
}