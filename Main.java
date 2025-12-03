
// Omer Daniel 211966130
// Yarin Ivgi 211887088

package enigma;

import java.util.Arrays;

public class Main {


    public static void main(String[] args) {

        boolean profilerMode = false;

        if (profilerMode) {
            runProfilerLoop();
            return;
        }

        System.out.println("=== Reflector Tests TASK 2 ===");
        testReflector();

        System.out.println("\n=== Plugboard Tests TASK 2 ===");
        testPlugboard();

        System.out.println("\n=== Rotor Tests  TASK 3 ===");
        testRotorExamples();



        System.out.println("\n=== Task 4 Examples ===");
        testEnigmaTask4Examples();

        System.out.println("\n=== Task 5 ===");
        testTask5();

        testTask6();
    }



    // -------------------------------------------------------
    public static String groupEveryFive(String text) {
        StringBuilder sb = new StringBuilder();
        text = text.replace(" ", "");

        for (int i = 0; i < text.length(); i++) {
            sb.append(text.charAt(i));
            if ((i + 1) % 5 == 0 && i != text.length() - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }



    // -------------------------------------------------------
    public static void testReflector() {
        Reflector reflectorB = new Reflector("YRUHQSLDPXNGOKMIEBFZCWVJAT");

        System.out.println("Reflector B: B -> " + reflectorB.forwardChar('B'));
        System.out.println("Reflector B: E -> " + reflectorB.forwardChar('E'));
        System.out.println("Reflector B: Q -> " + reflectorB.forwardChar('Q'));
    }

    // -------------------------------------------------------
    public static void testPlugboard() {

        // ---------------- Example 1 ----------------
        Plugboard pb1 = new Plugboard();
        System.out.println("Example 1:");
        System.out.println("  Plugboard: (empty)");
        System.out.println("  Input: T");
        System.out.println("  Output: " + pb1.forwardChar('T'));
        System.out.println();


        // ---------------- Example 2 ----------------
        Plugboard pb2 = new Plugboard(Arrays.asList("RY", "BU", "AS", "FZ"));
        System.out.println("Example 2:");
        System.out.println("  Plugboard: RY  BU  AS  FZ");
        System.out.println("  Input: U");
        System.out.println("  Output: " + pb2.forwardChar('U'));
        System.out.println();


        // ---------------- Example 3 ----------------
        Plugboard pb3 = new Plugboard(Arrays.asList(
                "SW","AQ","NP","FO","VY",
                "UX","MK","CL","HT","ZJ"
        ));
        System.out.println("Example 3:");
        System.out.println("  Plugboard: SW AQ NP FO VY UX MK CL HT ZJ");
        System.out.println("  Input: U");
        System.out.println("  Output: " + pb3.forwardChar('U'));
        System.out.println();


        // ---------------- Example 4 ----------------
        System.out.println("Example 4:");
        System.out.println("  Plugboard: SW AQ NP FO VY UX MK CL HT ZJ");
        System.out.println("  Input: B");
        System.out.println("  Output: " + pb3.forwardChar('B'));
        System.out.println();
    }



    // -------------------------------------------------------
    public static void testRotorExamples() {


        Rotor r1 = new Rotor("EKMFLGDQVZNTOWYHXUSPAIBRCJ", 'Q', 1, 1);
        System.out.println(String.format(
                "I, A/A, input E forward -> %s   (notch: %s)",
                r1.forwardChar('E'),
                r1.atNotch() ? "yes" : "no"
        ));


        r1 = new Rotor("EKMFLGDQVZNTOWYHXUSPAIBRCJ", 'Q', 1, 4);
        System.out.println(String.format(
                "I, A/D, input H forward -> %s   (notch: %s)",
                r1.forwardChar('H'),
                r1.atNotch() ? "yes" : "no"
        ));


        r1 = new Rotor("EKMFLGDQVZNTOWYHXUSPAIBRCJ", 'Q', 1, 23);
        System.out.println(String.format(
                "I, A/W, input G forward -> %s   (notch: %s)",
                r1.forwardChar('G'),
                r1.atNotch() ? "yes" : "no"
        ));


        Rotor r5 = new Rotor("VZBRGITYUPSDNHLXAWMJQOFECK", 'Z', 5, 26);
        System.out.println(String.format(
                "V, E/Z, input P forward -> %s   (notch: %s)",
                r5.forwardChar('P'),
                r5.atNotch() ? "yes" : "no"
        ));


        System.out.println(String.format(
                "V, E/Z, input X reverse -> %s   (notch: %s)",
                r5.reverseChar('X'),
                r5.atNotch() ? "yes" : "no"
        ));
    }


    // -------------------------------------------------------

    public static void testEnigmaTask4Examples() {

        Reflector refB = new Reflector("YRUHQSLDPXNGOKMIEBFZCWVJAT");

        String rotorI   = "EKMFLGDQVZNTOWYHXUSPAIBRCJ";
        String rotorII  = "AJDKSIRUXBLHWTMCQGZNPYFVOE";
        String rotorIII = "BDFHJLCPRTXVZNYEIWGAKMUSQO";
        String rotorIV  = "ESOVPZJAYQUIRHXLNFTGKDCMWB";


        Plugboard empty = new Plugboard();
        Plugboard pb1   = new Plugboard(Arrays.asList("AT","CE","RL"));
        Plugboard pb1944 = new Plugboard(Arrays.asList(
                "ZU","HL","CQ","WM","OA",
                "PY","EB","TR","DN","VI"
        ));

        // === Example 1 ===
        Enigma e1 = new Enigma(
                new Rotor(rotorI,   'Q', 1, 6),   // F
                new Rotor(rotorII,  'E', 1, 4),   // D
                new Rotor(rotorIII, 'V', 1, 22),  // V
                refB, empty
        );
        String ex1in = "ENIGMA";
        String ex1out = e1.encode(ex1in);
        System.out.println("Example 1: " + ex1in + " -> " + ex1out);

        // === Example 2 ===
        Enigma e2 = new Enigma(
                new Rotor(rotorI,   'Q', 1, 17),  // Q
                new Rotor(rotorII,  'E', 1, 5),   // E
                new Rotor(rotorIII, 'V', 1, 22),  // V
                refB, empty
        );
        String ex2in = "KAXMNF";
        String ex2out = e2.encode(ex2in);
        System.out.println("Example 2: " + ex2in + " -> " + ex2out);

        // === Example 3 ===
        Enigma e3 = new Enigma(
                new Rotor(rotorI,   'Q', 1, 24),  // X
                new Rotor(rotorII,  'E', 1, 5),   // E
                new Rotor(rotorIII, 'V', 1, 25),  // Y
                refB, empty
        );
        String ex3in = "TURING";
        String ex3out = e3.encode(ex3in);
        System.out.println("Example 3: " + ex3in + " -> " + ex3out);

        // === Example 4 ===
        Enigma e4 = new Enigma(
                new Rotor(rotorI,  'Q', 3, 19),
                new Rotor(rotorII,'E', 8, 4),
                new Rotor(rotorIV,'J', 6, 9),
                refB, empty
        );
        String ex4in = "PEACE";
        String ex4out = e4.encode(ex4in);
        System.out.println("Example 4: " + ex4in + " -> " + ex4out);

        // === Example 5 ===
        Enigma e5 = new Enigma(
                new Rotor(rotorI,  'Q', 3, 19),
                new Rotor(rotorII,'E', 8, 4),
                new Rotor(rotorIV,'J', 6, 9),
                refB, pb1
        );
        String ex5in = "PEACE";
        String ex5out = e5.encode(ex5in);
        System.out.println("Example 5: " + ex5in + " -> " + ex5out);

        // === Example 6 ===
        Enigma e6 = new Enigma(
                new Rotor(rotorII,'E', 19, letterToOffset('C')),
                new Rotor("VZBRGITYUPSDNHLXAWMJQOFECK",'Z',9,  letterToOffset('O')),
                new Rotor(rotorIV,'J',24, letterToOffset('N')),
                refB, pb1944
        );
        String ex6in = "DOR";
        String ex6out = e6.encode(ex6in);
        System.out.println("Example 6: " + ex6in + " -> " + ex6out);

        // === Example 7 ===
        Enigma e7 = new Enigma(
                new Rotor(rotorII,'E',19, letterToOffset('C')),
                new Rotor("VZBRGITYUPSDNHLXAWMJQOFECK",'Z',9,  letterToOffset('O')),
                new Rotor(rotorIV,'J',24, letterToOffset('N')),
                refB, pb1944
        );
        String ex7in = "MLD";
        String ex7out = e7.encode(ex7in);
        System.out.println("Example 7: " + ex7in + " -> " + ex7out);
    }



    // ==========================================================
    public static int letterToOffset(char c) { return (c - 'A') + 1; }

    public static Plugboard buildPlugboard1944() {
        return new Plugboard(Arrays.asList(
                "ZU","HL","CQ","WM","OA",
                "PY","EB","TR","DN","VI"
        ));
    }

    public static Enigma buildEnigmaWithOffsets(int leftOff, int midOff, int rightOff) {

        Rotor left   = new Rotor("AJDKSIRUXBLHWTMCQGZNPYFVOE", 'E', 19, leftOff);
        Rotor middle = new Rotor("VZBRGITYUPSDNHLXAWMJQOFECK",'Z', 9, midOff);
        Rotor right  = new Rotor("ESOVPZJAYQUIRHXLNFTGKDCMWB",'J',24, rightOff);

        Reflector refB = new Reflector("YRUHQSLDPXNGOKMIEBFZCWVJAT");
        Plugboard pb   = buildPlugboard1944();

        return new Enigma(left, middle, right, refB, pb);
    }

    public static void testTask5() {

        int gL = letterToOffset('C');
        int gM = letterToOffset('O');
        int gR = letterToOffset('N');

        Enigma groundMachine = buildEnigmaWithOffsets(gL, gM, gR);

        String messageKey = groundMachine.encode("MLD");
        System.out.println("Recovered message key = " + messageKey);

        int mL = letterToOffset(messageKey.charAt(0));
        int mM = letterToOffset(messageKey.charAt(1));
        int mR = letterToOffset(messageKey.charAt(2));

        Enigma msgMachine = buildEnigmaWithOffsets(mL, mM, mR);

        String ciphertext =
                "UMDPQ CUAQN LVVSP " +
                        "IARKC TTRJQ KCFPT OKRGO " +
                        "ZXALD RLPUH AUZSO SZFSU " +
                        "GWFNF DZCUG VEXUU LQYXO " +
                        "TCYRP SYGGZ HQMAG PZDKC " +
                        "KGOJM MYYDD H";

        ciphertext = ciphertext.replace(" ", "");

        StringBuilder sb = new StringBuilder();
        for (char c : ciphertext.toCharArray()) sb.append(msgMachine.encodeChar(c));

        String grouped = groupEveryFive(sb.toString());

        System.out.println("Decrypted text:");
        System.out.println(grouped);
    }

    // ==========================================================


    public static void testTask6() {

        long start = System.currentTimeMillis();

        for (int i = 0; i < 5_000_000; i++) {

            Enigma e = new Enigma(
                    new Rotor("AJDKSIRUXBLHWTMCQGZNPYFVOE", 'E', 1, 1),
                    new Rotor("VZBRGITYUPSDNHLXAWMJQOFECK", 'Z', 1, 1),
                    new Rotor("ESOVPZJAYQUIRHXLNFTGKDCMWB", 'J', 1, 1),
                    new Reflector("YRUHQSLDPXNGOKMIEBFZCWVJAT"),
                    new Plugboard()
            );

            e.encode("HELLO");
        }

        long end = System.currentTimeMillis();

    }


    // -------------------------------------------------------
    public static void runProfilerLoop() {
        System.out.println("=== PROFILER MODE ACTIVE ===");

        Enigma e;

        while (true) {
            e = new Enigma(
                    new Rotor("AJDKSIRUXBLHWTMCQGZNPYFVOE", 'E', 1, 1),
                    new Rotor("VZBRGITYUPSDNHLXAWMJQOFECK", 'Z', 1, 1),
                    new Rotor("ESOVPZJAYQUIRHXLNFTGKDCMWB", 'J', 1, 1),
                    new Reflector("YRUHQSLDPXNGOKMIEBFZCWVJAT"),
                    new Plugboard()
            );
            e.encode("HELLO");
        }
    }
}
