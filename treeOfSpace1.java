import java.util.*;

class Node{

   public String name;
   public int lockedBy;
   public boolean isLocked;
   public Node parent;
   public List<Node> childs = new ArrayList<>();

    Node(String name, Node parent){

        this.name = name;
        this.parent = parent;
        isLocked = false;
        lockedBy = -1;
    }

    void addChild(List<String> childs){

        for(String child : childs){

            this.childs.add(new Node(child,this));

        }
    }
}

class maryTree{

   public Node root;
   public Map<String , Node> nameToNodeMap = new HashMap<>();

    maryTree(String rootName){

        root = new Node(rootName , null);

    }

    void buildTree( List<String> nodes , int m){

        Queue<Node> que = new LinkedList<>();

        que.offer(root);
        int k = 1;
        int i ;
        int n= nodes.size();

        while(!que.isEmpty()){

            Node curNode = que.poll();  
            
            nameToNodeMap.put(curNode.name , curNode);

            // collect all childs of curNode
            List<String> childs = new ArrayList<>();
            
            for(i = k ; i < Math.min(n,k+m) ; i++){

                childs.add(nodes.get(i));

            }

            // put all the collected childs in the curNode child list
            curNode.addChild(childs);

            //push the childs of curNode in the queue

            for(Node child : curNode.childs){

                que.offer(child);

            }
            k = i;
        }



    }

    boolean checkDescendant(Node curNode){
        if(curNode == null) return false;

        if(curNode.isLocked) return true;

        for(Node child : curNode.childs){

            if(checkDescendant(child)) return true;

        }

        return false;
    }

    boolean lock(String name , int id){

        Node curNode = nameToNodeMap.get(name);
        if(curNode == null) return false;

        // check if already locked 
        if(curNode.isLocked) return false;

        //check for ancestors
        Node parent = curNode.parent;
        while(parent != null){

            if(parent.isLocked) return false;
            parent = parent.parent;

        }

        //check for descendants
        if(checkDescendant(curNode)) return false;

        curNode.isLocked = true;
        curNode.lockedBy = id;

        return true;
    }

    boolean unlock(String name , int id){

        Node curNode = nameToNodeMap.get(name);
        if(curNode == null) return false;

        //check if already unlocked
        if(!curNode.isLocked) return false;

        // if locked by other user
        if(curNode.lockedBy != id) return false;

        curNode.isLocked = false;
        curNode.lockedBy = -1;
        
        return true;
    }

    boolean checkLockedDescendantId(Node curNode , int id){
        if(curNode == null) return true;
        if(curNode.isLocked){

            if(curNode.lockedBy != id) return false;

        }

        for(Node child : curNode.childs){

            if(!checkLockedDescendantId(child, id)) return false;

        }

        return true;
    }

    void unlockDescendants(Node curNode){
        if(curNode == null) return ;

        if(curNode.isLocked){

            unlock(curNode.name, curNode.lockedBy);

        }

        for(Node child : curNode.childs){

            unlockDescendants(child);

        }
    }

    boolean upgrade(String name , int id){

        Node curNode = nameToNodeMap.get(name);
        if(curNode == null) return false;

        //check if already locked
        if(curNode.isLocked) return false;

        //check if ancestors are locked
        Node parent = curNode.parent;
        while(parent != null){

            if(parent.isLocked) return false;
            parent = parent.parent;

        }

        //check if at least one descendant is locked or not
        if(!checkDescendant(curNode)) return false;

        //check if all the descendants locked are locked by the same user id or not
        if(!checkLockedDescendantId(curNode,id)) return false;

        //unlock all the descendants
        unlockDescendants(curNode);

        //lock curNode
        return lock(name, id);
    }

}

public class treeOfSpace1 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int t= sc.nextInt();

        List<String> nodes = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){

            nodes.add(sc.next());

        }

        maryTree tree = new maryTree(nodes.get(0));

        tree.buildTree(nodes, m);

        while(t-- > 0){

            int operationType = sc.nextInt();
            String name = sc.next();
            int id = sc.nextInt();

            if(operationType == 1){

                if(tree.lock(name,id)){
                    System.out.println("true");
                }else{
                    System.out.println("false");
                }

            }else if(operationType == 2){

                 if(tree.unlock(name,id)){
                    System.out.println("true");
                }else{
                    System.out.println("false");
                }

            }else{

                 if(tree.upgrade(name,id)){
                    System.out.println("true");
                }else{
                    System.out.println("false");
                }                

            }
        }

    }
}
