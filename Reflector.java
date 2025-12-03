package enigma;

public class Reflector extends Translator {


    public Reflector(String wiring) {
        super(wiring);

        for (int i = 0; i < ALPHABET_SIZE; i++) {
            int j = forward(i);
            if (forward(j) != i) {
                throw new IllegalArgumentException(
                        "Reflector wiring is not symmetric at " +
                                indexToChar(i) + " <-> " + indexToChar(j)
                );
            }
        }
    }
}