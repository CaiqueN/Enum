package abstrados;

import abstrados.pessoa.Pessoa;

public class TesteDoc {
    public static void main(String[] args) {
        for (TipoDoc doc : TipoDoc.values()) {
            System.out.println(doc + " - " + doc.geraNumeroTeste());
        }

        Pessoa pessoaCpf = new Pessoa();
        pessoaCpf.setTipoDoc(Enum.valueOf(TipoDoc.class,"CPF"));
        pessoaCpf.setNumeroDocumento(pessoaCpf.getTipoDoc().geraNumeroTeste());

        System.out.println(pessoaCpf);

        Pessoa pessoaCNPJ = new Pessoa();
        pessoaCNPJ.setTipoDoc(Enum.valueOf(TipoDoc.class,"CPF"));
        pessoaCNPJ.setNumeroDocumento(pessoaCpf.getTipoDoc().geraNumeroTeste());

        System.out.println(pessoaCNPJ);
    }




}
