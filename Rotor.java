package enigma;

public class Rotor extends Translator {

    private final int notchIndex;
    private final int ringSetting;
    private int offset;

    public Rotor(String wiring, char notch, int ringSetting, int offsetSetting) {
        super(wiring);

        this.notchIndex = charToIndex(notch);
        this.ringSetting = (ringSetting - 1 + 26) % 26;
        this.offset = (offsetSetting - 1 + 26) % 26;
    }

    public void advance() {
        offset = (offset + 1) % 26;
    }


    public boolean atNotch() {
        return offset == notchIndex;
    }

    @Override
    public int forward(int index) {
        int step1 = (index + offset - ringSetting + 26) % 26;
        int step2 = forwardMap[step1];
        return (step2 - offset + ringSetting + 26) % 26;
    }

    @Override
    public int reverse(int index) {
        int step1 = (index + offset - ringSetting + 26) % 26;
        int step2 = reverseMap[step1];
        return (step2 - offset + ringSetting + 26) % 26;
    }
}
