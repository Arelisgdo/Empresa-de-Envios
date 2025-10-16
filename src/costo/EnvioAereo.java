package costo;
public class EnvioAereo extends Envio {
    public EnvioAereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularCosto() {
        return (5000 * getDistancia()) + (4000 * getPeso());
    }
}
