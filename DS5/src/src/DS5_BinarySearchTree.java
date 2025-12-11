public class DS5_BinarySearchTree <E extends Comparable> implements DS5_BinarySearchTree_Interface<E>{
    DS5_BinarySearchTree_Node<E> root;

    public DS5_BinarySearchTree(){
        root  = null;
    }
    public DS5_BinarySearchTree(E data){
        DS5_BinarySearchTree_Node<E> grantRupley = new DS5_BinarySearchTree_Node<E>(data);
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
            return inOrderHelper(temp.getLeft()) + ", " + temp.getData() + inOrderHelper(temp.getRight());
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
            return postOrderHelper(bubba.getLeft()) + postOrderHelper(bubba.getRight()) + ", " + bubba.getData();
    }

    @Override
    public E minValue() {
        return minHelper(root).getData();
    }
    public DS5_BinarySearchTree_Node<E> minHelper(DS5_BinarySearchTree_Node<E> cur){
        if (cur.getLeft() == null)
            return cur;
        else
            return minHelper(cur.getLeft());
    }

    @Override
    public E maxValue() {
        return maxHelper(root).getData();
    }
    public DS5_BinarySearchTree_Node<E> maxHelper(DS5_BinarySearchTree_Node<E> cur){
        if (cur.getRight() == null)
            return cur;
        else
            return maxHelper(cur.getRight());
    }

    @Override
    public int nodeDepth(E value) {
        if (!contains(value))
            return -1;
        else{
            return nodeDepthHelper(root, value, 0);
        }
    }
    public int nodeDepthHelper (DS5_BinarySearchTree_Node<E> cur, E data, int count){
        if ((int)cur.getData() == (int)data)
            return count;
        else{
            if ((int) cur.getData() < (int)data){
                return nodeDepthHelper(cur.getRight(), data, count +1);
            }
            else{
                return nodeDepthHelper(cur.getLeft(), data, count + 1);
            }
        }
    }

    @Override
    public int height() {
        return maxDepth() + 1;
    }

    @Override
    public int maxDepth() {
        return maxDepthHelper(root);
    }
    private int maxDepthHelper(DS5_BinarySearchTree_Node<E> cur) {
        if (cur == null) return -1; // depth of null = -1
        int left = maxDepthHelper(cur.getLeft());
        int right = maxDepthHelper(cur.getRight());
        return Math.max(left, right) + 1;
    }

    @Override
    public void clear() {
        root = null;
    }

    @Override
    public int size() {
        return sizeHelper(root);
    }
    private int sizeHelper(DS5_BinarySearchTree_Node<E> node) {
        if (node == null) return 0;
        return 1 + sizeHelper(node.getLeft()) + sizeHelper(node.getRight());
    }
    @Override
    public boolean isEmpty() {
        return root == null;
    }

    @Override
    public boolean contains(E data) {
        return containsHelper(root, data);
    }
    public boolean containsHelper(DS5_BinarySearchTree_Node<E> cur, E data){
        if (cur == null)
            return false;
        int value = (int) data;
        int curVal = (int) cur.getData();
        if (value == curVal)
            return true;
        if (value < curVal)
            return containsHelper(cur.getLeft(), data);
        else
            return containsHelper(cur.getRight(), data);
    }


    @Override
    public boolean insert(E data) {
        DS5_BinarySearchTree_Node<E> insert = new DS5_BinarySearchTree_Node<>(data);
        if (root == null) {
            root = insert;
            return true;
        }
        return insertHelper(root, data);
    }
    public boolean insertHelper(DS5_BinarySearchTree_Node<E> temp, E data){
        int value = (int) data;
        int curVal = (int) temp.getData();
        if (value == curVal) {
            return false;
        }
        if (value < curVal) {
            if (temp.getLeft() == null) {
                temp.setLeft(new DS5_BinarySearchTree_Node<E>(data));
                return true;
            } else {
                return insertHelper(temp.getLeft(), data);
            }
        }
        else {
            if (temp.getRight() == null) {
                temp.setRight(new DS5_BinarySearchTree_Node<E>(data));
                return true;
            } else {
                return insertHelper(temp.getRight(), data);
            }
        }
    }

    @Override
    public boolean remove(E data) {
        if (!contains(data)) return false;
        root = removeHelper(root, (int)data);
        return true;
    }
    public DS5_BinarySearchTree_Node<E> removeHelper(DS5_BinarySearchTree_Node<E> cur, int data) {
        if (cur == null) return null;
        if ((int)cur.getData() > data) {
            cur.setLeft(removeHelper(cur.getLeft(), data));
        } else if ((int)cur.getData() < data) {
            cur.setRight(removeHelper(cur.getRight(), data));
        } else {
            if (cur.getLeft() == null) return cur.getRight();
            if (cur.getRight() == null) return cur.getLeft();
            DS5_BinarySearchTree_Node<E> minNode = minHelper(cur.getRight());
            cur.setData(minNode.getData());
            cur.setRight(removeHelper(cur.getRight(), (int)minNode.getData()));
        }
        return cur;
    }
}
