public class DS5_BinarySearchTree <E extends Comparable> implements DS5_BinarySearchTree_Interface<E>{
    DS5_BinarySearchTree_Node root;

    public DS5_BinarySearchTree(){
        root  = null;
    }
    public DS5_BinarySearchTree(E data){
        DS5_BinarySearchTree_Node grantRupley = new DS5_BinarySearchTree_Node(data);
        root = grantRupley;
    }

    @Override
    public DS5_BinarySearchTree_Node<E> getRoot() {
        return root;
    }

    @Override
    public String preOrder() {
        if(root==null)
            return "[]";
        return "["+preOrderHelper(root).substring(2)+"]";
    }

    public String preOrderHelper(DS5_BinarySearchTree_Node<E> temp) {
        if(temp==null)
            return "";
        else
            return ", "+temp.getData() +
                    preOrderHelper(temp.getLeft()) +
                    preOrderHelper(temp.getRight());
    }

    @Override
    public String inOrder() {
        if (root == null)
            return "[]";

        return "[" + inOrderHelper(root).substring(2) + "]";
    }
    public String inOrderHelper(DS5_BinarySearchTree_Node<E> temp){
        if (temp == null)
            return "";
        else{
            return ", " + inOrderHelper(temp.getLeft()) + temp.getData() + inOrderHelper(temp.getRight());
        }
    }

    @Override
    public String postOrder() {
        if (root == null){
            return "[]";
        }
        return "[" + postOrderHelper(root).substring(2) + "]";

    }
    public String postOrderHelper(DS5_BinarySearchTree_Node<E> bubba){
        if (bubba == null)
            return "";
        else
            return ", " + postOrderHelper(bubba.getLeft()) + preOrderHelper(bubba.getRight()) + bubba.getData();
    }

    @Override
    public E minValue() {
        char min = inOrder().charAt(1);
        String usableMin = String.valueOf(min);
        E minValue = (E) usableMin;
        return minValue;
    }

    @Override
    public E maxValue() {
        return null;
    }

    @Override
    public int nodeDepth(E value) {
        return 0;
    }

    @Override
    public int height() {
        return 0;
    }

    @Override
    public int maxDepth() {
        return 0;
    }

    @Override
    public void clear() {

    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean contains(E data) {
        String[] bubba = preOrder().split(", ");
        for (int x = 0; x < bubba.length; x++){
            String y = "";
            if (x == 0){
                y = bubba[x].substring(1,2);
            }
            else if (x == bubba.length-1){
                y = bubba[x].substring(0,1);
            }
            else{
                y = bubba[x];
            }
            if (y == data+"")
                return true;
        }
        return false;
    }

    @Override
    public boolean insert(E data) {
        DS5_BinarySearchTree_Node<E> insert = new DS5_BinarySearchTree_Node<>(data);
        if (root == null){
            root = insert;
            return true;
        }
        else{
            return insertHelper(root, data);
        }
    }
    public boolean insertHelper(DS5_BinarySearchTree_Node<E> temp, E data){
        if (contains(data))
            return false;
        if (temp.getLeft() == null || temp.getRight() == null){
            if (temp.getRight() == null && (int)temp.getData() < (int)data)
                temp.setRight(new DS5_BinarySearchTree_Node<>(data));
            else if (temp.getLeft() == null && (int) temp.getData() > (int) data)
                temp.setLeft(new DS5_BinarySearchTree_Node<>(data));
            return true;
        }
        else {
            if ((int) data > (int) temp.getData()){
                return insertHelper(temp.getRight(), data);
            }
            else{
                return insertHelper(temp.getLeft(), data);
            }
        }
    }

    @Override
    public boolean remove(E data) {
        return false;
    }
}
