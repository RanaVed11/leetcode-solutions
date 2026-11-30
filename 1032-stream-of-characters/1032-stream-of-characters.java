import java.util.*;

class StreamChecker {

    class TrieNode {
        TrieNode[] child = new TrieNode[26];
        boolean isWord = false;
    }

    private TrieNode root;
    private StringBuilder stream;

    public StreamChecker(String[] words) {
        root = new TrieNode();
        stream = new StringBuilder();

        for (String word : words) {
            insert(word);
        }
    }

    private void insert(String word) {
        TrieNode curr = root;

        for (int i = word.length() - 1; i >= 0; i--) {
            int idx = word.charAt(i) - 'a';

            if (curr.child[idx] == null) {
                curr.child[idx] = new TrieNode();
            }

            curr = curr.child[idx];
        }

        curr.isWord = true;
    }

    public boolean query(char letter) {
        stream.append(letter);

        TrieNode curr = root;

        for (int i = stream.length() - 1; i >= 0; i--) {
            int idx = stream.charAt(i) - 'a';

            if (curr.child[idx] == null) {
                return false;
            }

            curr = curr.child[idx];

            if (curr.isWord) {
                return true;
            }
        }

        return false;
    }
}