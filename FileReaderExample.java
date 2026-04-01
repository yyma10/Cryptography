import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileReaderExample {
    public static void main(String[] args) {

        System.out.println(encode("attack at dawn", "lemon"));
        System.out.println(decode("lxfopv ef rnhr", "lemon"));

        ArrayList<String> check = new ArrayList<>();

        try {

            File nameFile = new File("google-10000-english-no-swears.txt");

            Scanner reader = new Scanner(nameFile);

            while (reader.hasNextLine()) {
                check.add(reader.nextLine());
            }
            reader.close();

            Scanner testReader = new Scanner(nameFile);

            while (testReader.hasNextLine()) {
                String test = testReader.nextLine();

                String de = decode("dusp", test);
                if (check.contains(de)) {
                    System.out.println(decode(
                            "Wv chu dusp waf txoisi eidl zboelrve? Ba ml bxjensx px yexsw zohk. "
                                    + "Lnmtuw yigk zboelrve wliilr zemilmcbnz. Iym rxtsoe moi lampwyavamhn, "
                                    + "tuh mhx hgm bxjsfel oselhd.",
                            test
                    ));
                }
            }
            testReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
            e.printStackTrace();
        }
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
