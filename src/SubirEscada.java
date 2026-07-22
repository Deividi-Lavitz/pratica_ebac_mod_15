import java.util.HashMap;
import java.util.Map;

public class SubirEscada {

    private Map<Integer, Integer> memo = new HashMap<>();

    public SubirEscada(int n){

        int i = subirEscadaRecursao(n);
        System.out.println("Há " + i + " maneiras distintas de subir até o topo, isto é, escalar " + n + " degraus");

    }

    private int subirEscadaRecursao(int n){

        Integer valorEmMemoria = memo.get(n);
        if (valorEmMemoria != null){
            return valorEmMemoria;
        }

        if (n <= 3){
            return n;
        }

        int resultado = subirEscadaRecursao(n - 1) + subirEscadaRecursao(n - 2);
        memo.put(n, resultado);

        return resultado;

    }

}
