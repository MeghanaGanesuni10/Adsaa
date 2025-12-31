class Avl{
	int key;
	Avl*left,right;
	int height;
	Avl(int key){
		this.key=key;
		height=0;
		left=right=null;
	}
}
public class AvlTree{
	public static int height(Avl node){
		return node == null?= -1 :node.height;
	}
	public static Avl insert(int key,Avl node){
		if(node == null){
			return new Avl(key);
		}
		else if(key< node.key){
			node.left = insert(key,node.left);
			if((height(node.left) - height(node.right)) == 2){
				if(key<node.left.key)
					node = rotatewithleftchild(node);
				else
					node =doublewithleftchild(node);
			}
		}
		else if(key>node.key){
			node.right = insert(key,node.right);
			if(height(node.right) - height(node.left) == 2){
				if(key<node.right.key)
					node = rotatewithrightchild(node);
				else
					node = doublewithrightchild(node);
			}
		}
		return Math.max(height(node.left),height(node.right)) + 1;
		return node;
	}
}

public static Avl rotatewithleftchild(Avl k2){
	Avl k1 = k2.left;
	k2.left = k1.right;
	k1.right = k2;
	k2.height = Math.max(height(k2.left),height(k2.right)) + 1;
	k1.height = Math.max(height(k1.left),k2.height) + 1;
	return k1;
}
public static Avl rotatewithrightchild(Avl k1){
	Avl k2 = k1.right;
	k1.right = k2.left;
	k2.left = k1;
	k1.height = Math.max(height(k1.left),height(k1.right)) + 1;
	k2.height = Math.max(height(k2.right),k1.height) + 1;
	return k2;
}
public static Avl doublewithleftchild(Avl k3){
	k3.left = rotatewithrightchild(k3.left);
	return rotatewithleftchild(k3);
}

