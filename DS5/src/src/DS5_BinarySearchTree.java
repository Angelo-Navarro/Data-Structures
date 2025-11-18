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
        String listInOrder = inOrder();
        E min = (E) (Character) listInOrder.toCharArray()[1];
        return min;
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
        return false;
    }

    @Override
    public boolean insert(E data) {
        DS5_BinarySearchTree_Node<E> insert = new DS5_BinarySearchTree_Node<>(data);
        if (root == null){
            root = insert;
        }
        else{
            DS5_BinarySearchTree_Node sure = insertHelper(root, data);

        }
    }
    public DS5_BinarySearchTree_Node<E> insertHelper(DS5_BinarySearchTree_Node<E> temp, E data){
        if (temp.getLeft() == null || temp.getRight() == null){
            return temp;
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
