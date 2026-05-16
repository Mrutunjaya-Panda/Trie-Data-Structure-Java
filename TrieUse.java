public class TrieUse {
    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.add("hello"); 
        trie.add("world");
        trie.add("hi");
        System.out.println(trie.search("hello"));// true
        System.out.println(trie.search("world"));// true
        System.out.println(trie.search("hi"));// true
        System.out.println(trie.search("he"));// false
        trie.print();
    }
}
