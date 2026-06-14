public class Van extends Veiculo {
 
    public Van(String placa, String modelo, double capacidadeCargaKg) {
        super(placa, modelo, capacidadeCargaKg);
    }
 
    @Override
    public double calcularCustoFrete(double distanciaKm) {
        double frete = distanciaKm * 2.50;
        if (capacidadeCargaKg > 1000) {
            frete += 30.00;
        }
        return frete;
    }
 
    @Override
    public String toString() {
        return "Veículo: Van | Placa: " + getPlaca()
                + " | Modelo: " + getModelo()
                + " | Capacidade: " + getCapacidadeCargaKg() + " kg";
    }
}
 