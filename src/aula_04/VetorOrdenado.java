package aula_04;

public class VetorOrdenado {
    private int[] valores;
    private int capacidade;
    private int ultimaPosicao;
    private int totalElementos;

    public VetorOrdenado(int capacidade) {
        this.capacidade = capacidade;
        this.valores = new int[capacidade];
        this.ultimaPosicao = -1;
        this.totalElementos = 0;
    }

    public void imprime() {
        if (this.totalElementos == -1) {
            System.out.println("O vetor está vazio");
            return;
        }
        
        for (int i = 0; i < this.totalElementos; i++) {
            System.out.print(this.valores[i] + " ");
        }
        System.out.println();
    }

    public void inserir(int valor) {
        if (this.totalElementos == this.capacidade - 1) {
            System.out.println("Capacidade máxima atingida!");
            return;
        }

        int posicao = 0;
        for (; posicao < this.totalElementos; posicao++) {
            if (this.valores[posicao] > valor) {
                break;
            }
        }

        for (int i = this.totalElementos; i > posicao; i--) {
            this.valores[i] = this.valores[i - 1];
        }

        this.valores[posicao] = valor;
        this.totalElementos++;
        this.ultimaPosicao++;
    }

    public int pesquisaLinear(int valor) {
        for (int i = 0; i < this.totalElementos; i++) {
            if (this.valores[i] == valor) {
                return i;
            }
            if (this.valores[i] > valor) {
                return -1;
            }
        }
        return -1;
    }

    public int pesquisaBinaria(int valor) {
        int limite_inferior = 0;
        int limite_superior = this.ultimaPosicao;

        while (limite_inferior <= limite_superior) {
            int posicao_atual = (limite_inferior + limite_superior) / 2;

            if (this.valores[posicao_atual] == valor) {
                return posicao_atual;
            } else if (this.valores[posicao_atual] > valor) {
                limite_superior = posicao_atual - 1;
            } else {
                limite_inferior = posicao_atual + 1;
            }
        }
        return -1;
    }

    public void excluir(int valor) {
        int posicao = this.pesquisaLinear(valor);
        if (posicao == -1) {
            System.out.println("Valor não encontrado!");
            return;
        }

        for (int i = posicao; i < this.totalElementos - 1; i++) {
            this.valores[i] = this.valores[i + 1];
        }

        this.totalElementos--;
        this.ultimaPosicao--;
    }

    public static void main(String[] args) {
        VetorOrdenado vetor = new VetorOrdenado(10);

        vetor.inserir(5);
        vetor.inserir(8);
        vetor.inserir(3);
        vetor.inserir(1);
        vetor.inserir(9);
        vetor.inserir(7);
        vetor.inserir(2);
        
        System.out.println("Vetor ordenado:");
        vetor.imprime();

        int busca = 7;
        int posicao = vetor.pesquisaBinaria(busca);
        if (posicao != -1) {
            System.out.println("Valor " + busca + " encontrado na posição: " + posicao);
        } else {
            System.out.println("Valor " + busca + " não encontrado no vetor");
        }

        System.out.println("\nInserindo o valor 4:");
        vetor.inserir(4);
        vetor.imprime();
    }
}
