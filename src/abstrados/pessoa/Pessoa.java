package abstrados.pessoa;

import abstrados.TipoDoc;

public class Pessoa {

    public Pessoa () {
        super();

    }
    public Pessoa(TipoDoc tipoDoc, String numeroDocumento) {
        super();
        this.tipoDoc = tipoDoc;
        this.numeroDocumento = numeroDocumento;
    }

    private TipoDoc tipoDoc;
    private String numeroDocumento;

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public TipoDoc getTipoDoc() {
        return tipoDoc;
    }

    public void setTipoDoc(TipoDoc tipoDoc) {
        this.tipoDoc = tipoDoc;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "tipoDoc=" + tipoDoc +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                '}';
    }
}
