package cat.itacademy.s04.t02.n01.S04T02N01.exception;

public class FruitDuplicateException extends RuntimeException {
    public FruitDuplicateException(String name) {
        super("La fruta con el nombre: " + name + " ya existe");
    }
}
