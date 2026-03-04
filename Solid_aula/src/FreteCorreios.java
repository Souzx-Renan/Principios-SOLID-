public class FreteCorreios implements ITipoFrete{

    @Override
    public double calcularFrete(double peso, Integer distancia) {

        if(peso > 30){
            System.out.println("Tipo de frente invalida para encomendas");
            return -1.0;

        }

        return 12.00 + (1.50 *peso) + (0.05 * distancia);
    }

}
