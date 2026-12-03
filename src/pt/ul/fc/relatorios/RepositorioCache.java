package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class RepositorioCache {

    public static void cancelarCliente() {
        // A versao lenta desta funcao ja nao existe...
        System.out.println("A cancelar cliente");
        contarRegisto();
    }

    public static void contarRegisto() {
        System.out.println("A contar registo");
        ordenarTabela();
        CalculadorStock.carregarProduto();
        CalculadorStock.enviarMorada();
    }

    public static void ordenarTabela() {
    System.out.println("A ordenar tabela");
    }
}
