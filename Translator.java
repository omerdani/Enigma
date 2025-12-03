package enigma;

public class Translator extends Substitutor {

    protected final int[] forwardMap;
    protected final int[] reverseMap;


    public Translator(String wiring) {
        if (wiring == null || wiring.length() != ALPHABET_SIZE) {
            throw new IllegalArgumentException("Wiring must be 26 characters.");
        }

        this.forwardMap = new int[ALPHABET_SIZE];
        this.reverseMap = new int[ALPHABET_SIZE];

        wiring = wiring.toUpperCase();

        boolean[] used = new boolean[ALPHABET_SIZE];

        for (int i = 0; i < ALPHABET_SIZE; i++) {
            char c = wiring.charAt(i);
            if (c < 'A' || c > 'Z') {
                throw new IllegalArgumentException("Invalid wiring character: " + c);
            }
            int targetIndex = c - 'A';

            if (used[targetIndex]) {
                throw new IllegalArgumentException(
                        "Wiring is not a permutation (duplicate letter " + c + ")"
                );
            }
            used[targetIndex] = true;


            forwardMap[i] = targetIndex;
        }


        for (int i = 0; i < ALPHABET_SIZE; i++) {
            int target = forwardMap[i];
            reverseMap[target] = i;
        }
    }

    @Override
    public int forward(int index) {
        if (index < 0 || index >= ALPHABET_SIZE) {
            throw new IllegalArgumentException("Index out of range: " + index);
        }
        return forwardMap[index];
    }

    @Override
    public int reverse(int index) {
        if (index < 0 || index >= ALPHABET_SIZE) {
            throw new IllegalArgumentException("Index out of range: " + index);
        }
        return reverseMap[index];
    }
}
