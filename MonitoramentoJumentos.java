import java.util.Scanner;
public class MonitoramentoJumentos {
    public static double calcularTaxaReducao(double populacaoInicial, double populacaoAtual){
    double taxadeReducao = (1 - (populacaoAtual/populacaoInicial)) * 100;
    return taxadeReducao;
}
    public static boolean estaEmRiscoCritico(double taxadeReducao) {
        return taxadeReducao >= 90;
    }

    public static int simularImpactoAbate(int popAtual, int abatesAnuais, int anosSimulados){
        int populacaoRestante = popAtual - (abatesAnuais * anosSimulados);
        return populacaoRestante;
    }

    public static void exibirDeclaracaoFinal(int populacaoRestante, int anos){
        if (simulacao <= 0){
            System.out.println("Alerta! População inexistente.");
        } else {
            System.out.println("A população restante, seguindo a simulação é de " + simulacao + " jumentos.");2
        }
    }

    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        double taxadeReducao = calcularTaxaReducao(1400000.00, 84000.00);
        System.out.println("A taxa de redução da população de jumentos é " + taxadeReducao);
        
        boolean critica = estaEmRiscoCritico(taxadeReducao);
        
        if (critica){
            System.out.println("Risco crítico.");
        } else {
            System.out.println("Situação estável.");
        }
        System.out.println("Quantos anos futuros você deseja simular o impacto dos abates (Ex: 1, 3, 5)?");
        int anosSimulados = scanner.nextInt();
        int simulacao = simularImpactoAbate(1400000, 50000, anosSimulados);
        System.out.println("A população restante, seguindo a simulação é de " + simulacao + " jumentos.");
    }
}
