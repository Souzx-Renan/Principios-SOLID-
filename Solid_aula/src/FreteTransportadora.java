public class FreteTransportadora implements ITipoFrete{

    @Override
    public double calcularFrete(double peso, Integer distancia) {
        double frete = 20.00 + (1.00 * peso) + (0.03 * distancia);

        if(peso > 50){
            return frete * 0.9;
        }
        return frete;
    }
}
