public class VigenereCipher {
    public static void main(String[] args) {

        System.out.println(encode("attack at dawn", "lemon"));
        System.out.println(decode("lxfopv ef rnhr", "lemon"));

    }

    public static String encode(String plainText, String keyword) {
        String ans = "";
        String KEYWORD = keyword.toUpperCase();

        int keyIND = 0;

        for (int i = 0; i < plainText.length(); i++) {
            char ch = plainText.charAt(i);

            if (Character.isLetter(ch)) {
                char keyCH = KEYWORD.charAt(keyIND % KEYWORD.length());
                int shift = keyCH - 'A';

                if (Character.isUpperCase(ch)) {
                    ch = (char) (((ch - 'A' + shift) % 26) + 'A');
                } else if (Character.isLowerCase(ch)) {
                    ch = (char) (((ch - 'a' + shift) % 26) + 'a');
                }

                keyIND++;
            }
            ans += ch;
        }
        return ans;
    }

    public static String decode(String cipherText, String keyword) {
        String ans = "";
        String KEYWORD = keyword.toUpperCase();

        int keyIND = 0;

        for (int i = 0; i < cipherText.length(); i++) {
            char ch = cipherText.charAt(i);

            if (Character.isLetter(ch)) {
                char keyCH = KEYWORD.charAt(keyIND % KEYWORD.length());
                int shift = keyCH - 'A';

                if (Character.isUpperCase(ch)) {
                    ch = (char) (((ch - 'A' - shift + 26) % 26) + 'A');
                } else if (Character.isLowerCase(ch)) {
                    ch = (char) (((ch - 'a' - shift + 26) % 26) + 'a');
                }

                keyIND++;
            }
            ans += ch;

        }

        return ans;
    }
}
