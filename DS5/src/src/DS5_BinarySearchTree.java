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
            return postOrderHelper(bubba.getLeft()) + preOrderHelper(bubba.getRight()) + ", " + bubba.getData();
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
        if (cur.getData() == data)
            return count;
        else{
            if ((int) cur.getData() > (int)data){
                return nodeDepthHelper(cur.getRight(), data, count++);
            }
            else{
                return nodeDepthHelper(cur.getLeft(), data, count++);
            }
        }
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
        root = null;
    }

    @Override
    public int size() {
        if (isEmpty())
            return 0;
        else {
            String[] parts = inOrder().split(",");
            return parts.length;
        }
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
        if (cur.getData() == data)
            return true;
        else{
            if ((int)data < (int)cur.getData())
                return containsHelper(cur.getLeft(), data);
            else
                return containsHelper(cur.getRight(), data);
        }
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
        if ((temp.getLeft() == null && (int) temp.getData() > (int) data) || (temp.getRight() == null && (int)temp.getData() < (int)data)){
            if (temp.getRight() == null && (int)temp.getData() < (int)data) {
                temp.setRight(new DS5_BinarySearchTree_Node<>(data));
            }
            else if (temp.getLeft() == null && (int) temp.getData() > (int) data) {
                temp.setLeft(new DS5_BinarySearchTree_Node<>(data));
            }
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
        return removeHelper (root, data);
    }
    public boolean removeHelper(DS5_BinarySearchTree_Node<E> cur, E data) {
        if (cur == null) //made it to the end
            return false;
        if (root.getData() == data) { //if it's a root
            root = null;
            return true;
        }
        if ((cur.getLeft() != null && cur.getLeft().getData() == data)|| (cur.getRight() != null && cur.getRight().getData() == data)){
            DS5_BinarySearchTree_Node<E> yeah;
            boolean LR = true;
            if (cur.getLeft().getData() == data) {
                yeah = cur.getLeft();
                LR = true;
            }
            else {
                yeah = cur.getRight();
                LR = false;
            }
            if (yeah.getLeft() == null && yeah.getRight() == null){ // if it has no kids
                if (LR)
                    cur.setLeft(null);
                else
                    cur.setRight(null);
            }
            if (yeah.getLeft() != null && yeah.getRight() == null){ //if it only has a left kid
                yeah.setData(yeah.getLeft().getData());
                yeah.setLeft(null);
            }
            if (yeah.getRight() != null && yeah.getLeft() == null){ //if it only has a right kid
                yeah.setData(yeah.getRight().getData());
                yeah.setRight(null);
            }
            if (yeah.getLeft() != null && yeah.getRight() != null){ //2 kids
                DS5_BinarySearchTree_Node<E> node = minHelper(yeah.getRight());
                yeah.setData(node.getData());
                removeHelper(node, node.getData());
            }
            return true;
        }
        else{
            if ((int) data < (int)cur.getData())
                return removeHelper(cur.getLeft(), data);
            else
                return removeHelper (cur.getRight(), data);
        }
    }
}
