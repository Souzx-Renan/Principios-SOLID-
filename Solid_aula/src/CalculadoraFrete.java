public class CalculadoraFrete {
    public static double calcularFrete(Double peso, Integer distancia, ITipoFrete frete){

        return frete.calcularFrete(peso, distancia);

    }
}
