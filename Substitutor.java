package enigma;
public abstract class Substitutor {

    protected static final int ALPHABET_SIZE = 26;


    protected int charToIndex(char c) {
        c = Character.toUpperCase(c);
        if (c < 'A' || c > 'Z') {
            throw new IllegalArgumentException("Invalid character: " + c);
        }
        return c - 'A';
    }


    protected char indexToChar(int index) {
        int normalized = ((index % ALPHABET_SIZE) + ALPHABET_SIZE) % ALPHABET_SIZE;
        return (char) ('A' + normalized);
    }


    protected int shift(int index, int offset) {
        int result = (index + offset) % ALPHABET_SIZE;
        if (result < 0) {
            result += ALPHABET_SIZE;
        }
        return result;
    }


    public abstract int forward(int index);


    public int reverse(int index) {
        return forward(index);
    }


    public char forwardChar(char c) {
        int idx = charToIndex(c);
        int outIdx = forward(idx);
        return indexToChar(outIdx);
    }


    public char reverseChar(char c) {
        int idx = charToIndex(c);
        int outIdx = reverse(idx);
        return indexToChar(outIdx);
    }
}
