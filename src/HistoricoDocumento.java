import java.util.Stack;

public class HistoricoDocumento {

    private Stack<MementoDocumento> historico = new Stack<>();

    public void salvarVersao(MementoDocumento memmento){
        historico.push(memmento);
    }

    public MementoDocumento desfazer(){
        if (!historico.isEmpty()){
            return historico.pop();
        }

        return null;
    }
}
