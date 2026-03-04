public class FreteMotoboy implements ITipoFrete{

    @Override
    public double calcularFrete(double peso, Integer distancia) {

        if (distancia > 15){
            System.out.println("Distancia indisponivel.");
            return -1.0;
        }

        if (peso > 10) {
            System.out.println("Peso indisponivel.");
            return -1.0;
        }

        return 8.00 +  (2.50 * distancia);
    }
}
