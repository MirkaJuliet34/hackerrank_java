/*
Java: Encryption Decryption 

Decrypt a message that was encrypted using the following logic: 

First the words in the sentence are reversed. For example, "welcome to hackerrank" becomes "hackerrank to welcome".

For each word, adjacent repeated letters are compressed in the format . For example, "mississippi" becomes "mis2is2ip2i" or "baaa" becomes "ba3". Note the format is not applied for characters with frequency 1. Also, the frequency will be no greater than 9. 

Return the decrypted string. 

ExampleencryptedMessage = 'world hel2o' Expand each word to get 'world hello'. Now reverse the words to get 'hello world', the return value. 

Function Description

Complete the function decrypt in the editor below. 

decrypt has the following parameter(s):
string encryptedMessage: an encrypted string 

Returns
string: the decrypted message 

Constraints 

1 \(\le \) length of encryptedMessage \(\le \) 10\({}^{5}\)

Character frequency counts in the encrypted string will be 9 or less.

encryptedMessage consists of words and spaces. Words consist of lower case English letters and digits from 0 to 9.

Input Format For Custom Testing
A single line of input consists of a string, encryptedMessage.
Sample Case 0
Sample Input For Custom Testing
seaside the to sent be to ne2ds army ten of team a
Sample Output
a team of ten army needs to be sent to the seaside
Sample Case 1
Sample Input For Custom Testing
a3b4q2i abcd2 abc
Sample Output
abc abcdd aaabbbbqqi
*/

class Result {

    public static String decryptMessage(String encryptedMessage) {

        // Separar preservando espaços exatos
        String[] tokens = encryptedMessage.split(" ", -1);
        String[] expanded = new String[tokens.length];

        // Expandir cada token
        for (int i = 0; i < tokens.length; i++) {
            expanded[i] = expandWord(tokens[i]);
        }

        // Reverter mantendo posições vazias também
        for (int i = 0, j = expanded.length - 1; i < j; i++, j--) {
            String temp = expanded[i];
            expanded[i] = expanded[j];
            expanded[j] = temp;
        }

        // Juntar exatamente com espaços entre eles
        // Se havia 3 espaços, continuam 3 espaços
        return String.join(" ", expanded);
    }


    private static String expandWord(String word) {
        StringBuilder sb = new StringBuilder();
        int n = word.length();

        for (int i = 0; i < n; i++) {
            char c = word.charAt(i);

            if (i + 1 < n && Character.isDigit(word.charAt(i + 1))) {
                int freq = word.charAt(i + 1) - '0';
                for (int k = 0; k < freq; k++) sb.append(c);
                i++;
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }
}
