package enigma;

public class Enigma extends Substitutor {

    private final Rotor left;
    private final Rotor middle;
    private final Rotor right;

    private final Reflector reflector;
    private final Plugboard plugboard;

    public Enigma(Rotor left, Rotor middle, Rotor right,
                  Reflector reflector, Plugboard plugboard) {
        this.left = left;
        this.middle = middle;
        this.right = right;
        this.reflector = reflector;
        this.plugboard = plugboard;
    }


    private void stepRotors() {


        boolean middleAtNotch = middle.atNotch();
        boolean rightAtNotch  = right.atNotch();



        if (middleAtNotch) {
            middle.advance();
            left.advance();
        }

        else if (rightAtNotch) {
            middle.advance();
        }


        right.advance();
    }

    @Override
    public int forward(int index) {
        throw new UnsupportedOperationException("Use encodeChar instead");
    }


    public char encodeChar(char c) {
        if (c < 'A' || c > 'Z') {
            return c;
        }


        stepRotors();


        int signal = plugboard.forward(charToIndex(c));


        signal = right.forward(signal);
        signal = middle.forward(signal);
        signal = left.forward(signal);


        signal = reflector.forward(signal);


        signal = left.reverse(signal);
        signal = middle.reverse(signal);
        signal = right.reverse(signal);


        signal = plugboard.forward(signal);

        return indexToChar(signal);
    }


    public String encode(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toUpperCase().toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                sb.append(encodeChar(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
