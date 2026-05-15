public class Main {
    public static void main(String[] args) {

        Documento documento = new Documento("Relatório", "Conteúdo inicial do documento.", "Maria", "v1");
        HistoricoDocumento historico = new HistoricoDocumento();

        System.out.println("ESTADO INICIAL");
        documento.exibir();
        historico.salvarVersao(documento.salvar());

        documento.editarConteudo("Conteúdo após primeira alteração.", "v2");

        historico.salvarVersao(documento.salvar());

        documento.editarConteudo("Conteúdo após segunda alteração.", "v3");

        System.out.println("ESTADO ATUAL");
        documento.exibir();

        MementoDocumento versaoAnterior = historico.desfazer();
        documento.restaurar(versaoAnterior);

        System.out.println("DOCUMENTO RESTAURADO");
        documento.exibir();

        MementoDocumento versaoMaisAntiga = historico.desfazer();
        documento.restaurar(versaoMaisAntiga);
        System.out.println("VERSÃO MAIS ANTIGA");
        documento.exibir();
    }
}
