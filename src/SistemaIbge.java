public class SistemaIbge {
    public static void main(String[] args) {
        EstadosBrasileiros eb = EstadosBrasileiros.PARAIBA;

        String nomeEstado = eb.getNome();
        int codigoEstado = eb.getCodigo();

        System.out.println(nomeEstado);
        System.out.println(eb.getSigla());
        System.out.println(codigoEstado);
        System.out.println(eb.nomeMaiusculas(nomeEstado));

        System.out.println("ESTADOS CADASTRADOS NO ENUM");

        for(EstadosBrasileiros Estados : EstadosBrasileiros.values()){
            System.out.println(Estados.getNome());
        }
    }

}
