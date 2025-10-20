public class BinaryCalculator {

    // Binary to int method provided by AI. I tried to make a method myself, but I suck at math.
    public static int binaryToInt(String binary) {
        if (binary == null || binary.isEmpty()) {
            throw new IllegalArgumentException("Binary string cannot be empty");
        }
        int value = 0;
        for (int i = 0; i < binary.length(); i++) {
            char c = binary.charAt(i);
            if (c != '0' && c != '1') {
                throw new IllegalArgumentException("Invalid binary character: " + c);
            }
            value = value * 2 + (c - '0');
        }
        return value;
    }
}
