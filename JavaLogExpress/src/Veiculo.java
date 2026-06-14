public abstract class Veiculo {
 
    private String placa;
    private String modelo;
    protected double capacidadeCargaKg;
 
    public Veiculo(String placa, String modelo, double capacidadeCargaKg) {
        this.placa = placa;
        this.modelo = modelo;
        this.capacidadeCargaKg = capacidadeValida(capacidadeCargaKg);
    }
 
    private double capacidadeValida(double carga) {
        return carga > 0 ? carga : 100;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public double getCapacidadeCargaKg() { return capacidadeCargaKg; }
 
    public void setPlaca(String placa) {
        if (placa != null && !placa.isBlank()) {
            this.placa = placa;
        }
    }
 
    public void setModelo(String modelo) {
        if (modelo != null && !modelo.isBlank()) {
            this.modelo = modelo;
        }
    }
 
    public void setCapacidadeCargaKg(double capacidadeCargaKg) {
        if (capacidadeCargaKg > 0) {
            this.capacidadeCargaKg = capacidadeCargaKg;
        }
    }
 
    public abstract double calcularCustoFrete(double distanciaKm);
}
 
