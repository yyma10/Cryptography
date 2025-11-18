public class CaesarCipher {
    public static void main(String[] args) {

        System.out.println(encode("I like playing minecraft", 3));
        System.out.println(decode("L olnh sodblqj plqhfudiw", 3));

    }

    public static String encode(String plainText, int key) {
        String ans = "";

        for (int n = 0; n<plainText.length(); n++){
            char ch = plainText.charAt(n);
            if (Character.isLetter(ch)){
                if (Character.isUpperCase(ch)){
                    ch = (char) ( ( (ch - 'A') + key) % 26 + 'A');
                }

                if (Character.isLowerCase(ch)){
                    ch = (char) ( ( (ch - 'a') + key) % 26 + 'a');
                }
            }

            ans += ch;
        }

        return ans;
    }

    public static String decode(String cipherText, int key) {
        String ans = "";

        for (int n = 0; n<cipherText.length(); n++){
            char ch = cipherText.charAt(n);
            if (Character.isLetter(ch)){
                if (Character.isUpperCase(ch)){
                    ch = (char) ( ( (ch - 'A') - key + 26 ) % 26 + 'A');
                }

                if (Character.isLowerCase(ch)){
                    ch = (char) ( ( (ch - 'a') - key + 26 ) % 26 + 'a');
                }
            }

            ans += ch;
        }

        return ans;
    }
}
