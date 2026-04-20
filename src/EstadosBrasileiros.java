public enum EstadosBrasileiros {
    PARAIBA ("PB", "Paraíba", 12),
    PERNAMBUCO ("PE", "Pernambuco", 11),
    CEARA ("CE", "Ceará", 10),
    RIO_GRANDE_NORTE ("RN", "Rio Grande do Norte", 13),
    SAO_PAULO ("SP", "São Paulo", 18),
    RIO_JANEIRO ("RJ", "Rio de Janeiro", 19),
    AMAZONAS ("AM", "Amazonas", 6)
    ;

    private String sigla;
    private String nome;
    private int codigoIbge;

    private EstadosBrasileiros (String sigla, String nome, int codigoIbge){
        this.nome = nome;
        this.sigla = sigla;
        this.codigoIbge = codigoIbge;
    }

    public String getSigla(){
        return sigla;
    }
    public String getNome(){
        return nome;
    }
    public String nomeMaiusculas(String nome){
        return nome.toUpperCase();
    }
    public int getCodigo(){
        return codigoIbge;
    }

}
