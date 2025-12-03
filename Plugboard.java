package enigma;

import java.util.List;

public class Plugboard extends Translator {


    public Plugboard(List<String> pairs) {
        super(buildPermutation(pairs));
    }


    public Plugboard() {
        this(List.of());
    }

    private static String buildPermutation(List<String> pairs) {
        char[] mapping = new char[Substitutor.ALPHABET_SIZE];


        for (int i = 0; i < Substitutor.ALPHABET_SIZE; i++) {
            mapping[i] = (char) ('A' + i);
        }

        if (pairs != null) {
            boolean[] used = new boolean[Substitutor.ALPHABET_SIZE];

            for (String pair : pairs) {
                if (pair == null || pair.length() != 2) {
                    throw new IllegalArgumentException("Invalid plugboard pair: " + pair);
                }

                char a = Character.toUpperCase(pair.charAt(0));
                char b = Character.toUpperCase(pair.charAt(1));

                if (a < 'A' || a > 'Z' || b < 'A' || b > 'Z') {
                    throw new IllegalArgumentException("Plugboard letters must be A-Z: " + pair);
                }

                if (a == b) {
                    throw new IllegalArgumentException(
                            "Plugboard pair cannot connect a letter to itself: " + pair
                    );
                }

                int idxA = a - 'A';
                int idxB = b - 'A';

                if (used[idxA] || used[idxB]) {
                    throw new IllegalArgumentException(
                            "Letter used in multiple plugboard pairs: " + pair
                    );
                }

                used[idxA] = true;
                used[idxB] = true;


                mapping[idxA] = b;
                mapping[idxB] = a;
            }
        }

        return new String(mapping);
    }
}
