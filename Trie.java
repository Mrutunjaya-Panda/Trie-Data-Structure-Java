//you can also make a separate class for the TrieNode and then you can use that class in the Trie class
//but here I am making the TrieNode class as a inner class of the Trie class because it is only used in the Trie class and it is not used anywhere else in the program
class TrieNode {
    char data;
    TrieNode children[];
    boolean isTerminal;
    int childCnt; // this will keep track of the number of children of the node

    public TrieNode(char data) {
        this.data = data;
        this.children = new TrieNode[26];
        this.isTerminal = false;
        this.childCnt = 0;

    }
}

public class Trie {
    private TrieNode root;

    // initially the root node character is null
    public Trie() {
        root = new TrieNode('\0');
    }

    // we will be constantly updating the root node to the child node and then we
    // will be adding the next character of the word to the child node and so on
    // until we reach the end of the word
    private void addHelper(TrieNode root, String word) {
        // base case
        if (word.length() == 0) {
            root.isTerminal = true;
            return; 
        }
        int childIndex = word.charAt(0) - 'a';
        // now check if the child node is null or not
        TrieNode child = root.children[childIndex];
        if (child == null) {
            // if the child node is null then we will create a new node and add it to the
            // children array
            child = new TrieNode(word.charAt(0));
            root.children[childIndex] = child;
            root.childCnt++;
        }
        // make the child node as the new root node and then we will be adding the next
        // character of the word to the child node and so on until we reach the end of
        // the word
        addHelper(child, word.substring(1));
    }

    public void add(String word) {
        addHelper(root, word);
        // T.C:- 0(word.length()) and S.C:- 0(word.length())
    }

    private boolean searchHelper(TrieNode root, String word) {
        // base case
        if (word.length() == 0) {
            return root.isTerminal;
        }
        int childIndex = word.charAt(0) - 'a';
        TrieNode child = root.children[childIndex];
        if (child == null) {
            return false;
        }
        return searchHelper(child, word.substring(1));
    }

    public boolean search(String word) {
        return searchHelper(root, word);
    }

    public void removeHelper(TrieNode root, String word){
        //base case
        if(word.length() == 0){
            root.isTerminal = false;
            return;
        }
        int childIndex = word.charAt(0) - 'a';
        TrieNode child = root.children[childIndex];
        if(child == null){
            return;
        }
        removeHelper(child, word.substring(1));

        //more refining the code to remove the child node if it is not terminal and it does not have any children
        //now isTerminal is false but it may have some children so we will check if it has any children or not
        // i)
        // if(!child.isTerminal){
        //     for(int i=0; i<child.children.length; i++){
        //         if(child.children[i] != null){
        //             //it does have some children so we will not remove the child node and we will just
        //             return;
        //         }
        //     }
        //     //if it does not have any children then we will remove the child node
        //     root.children[childIndex] = null;
        // }
        //another way is by maintaing a childCnt for each node and then we can just check if the childCnt is 0 or not instead of checking all the children nodes
        //let's implement it.
        // ii)
        if(!child.isTerminal && child.childCnt == 0){
            //if the child node is not terminal and it does not have any children then we will remove the child node
            root.children[childIndex] = null;
            root.childCnt--;
        }
    }
    public void remove(String word) {
        removeHelper(root,word);
    }

    //print all the words in the trie
    private void print(TrieNode root, String word) {
		if (root == null) {
			return;
		}
		
		if (root.isTerminal) {
			System.out.println(word);
		}
		
		for (TrieNode child : root.children) {
			if (child == null) {
				continue;
			}
			String fwd = word + child.data;
			print(child, fwd);
		}
	}
	
	public void print() {
		print(this.root, "");
	}
}