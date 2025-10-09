package cat.itacademy.s04.t02.n01.S04T02N01.exception;

public class FruitListEmpyException extends RuntimeException {
    public FruitListEmpyException() {
        super("Lista vacia, No existen frutas registradas");
    }
}
