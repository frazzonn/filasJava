public class Main {

    public static void main(String[] args) {

        SistemaDeChamado sistema = new SistemaDeChamado();

        sistema.adicionar(new Chamado(1, "Troca de senha"));
        sistema.adicionar(new Chamado(3, "Servidor fora do ar"));
        sistema.adicionar(new Chamado(2, "Problema na impressora"));
        sistema.adicionar(new Chamado(3, "Banco de dados indisponível"));
        sistema.adicionar(new Chamado(1, "Instalação de software"));

        System.out.println("Total de chamados: " + sistema.tamanho());

        System.out.println("\nPróximo chamado:");
        System.out.println(sistema.consultarProximo());

        System.out.println("\nAtendimentos:");

        while (sistema.tamanho() > 0) {
            System.out.println(sistema.proximo());
        }
    }
}