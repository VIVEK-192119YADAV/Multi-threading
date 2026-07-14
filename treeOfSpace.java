import java.util.*;

class TreeNode{

    public String name;
    public Integer lockedBy;
    public Boolean isLocked;
    public TreeNode parent;
    public List<TreeNode> childs;
    public Set<TreeNode> lockedChilds;

    TreeNode(String name , TreeNode parent){

        this.name = name;
        this.parent = parent;
        lockedBy = -1;
        isLocked = false;
        this.childs = new ArrayList<>();
        this.lockedChilds = new HashSet<>();

    }
    
    void addChild(List<String> childs){

        for(String child : childs){

            this.childs.add(new TreeNode(child,this));

        }

    }
}


class MaryTree{

   public TreeNode root;
   public Map<String,TreeNode> nameToNodeMap;

    MaryTree(String root){

        this.root = new TreeNode(root, null); 
        this.nameToNodeMap = new HashMap<>();

    }

    void BuildTree(List<String> a , int m){

        if(a.size() == 0) return;
        Queue<TreeNode> que = new LinkedList<>();
        
        int k = 1 , i , n = a.size();
        
        que.offer(root);

        while(!que.isEmpty()){

            TreeNode curNode = que.poll();
            
            nameToNodeMap.put(curNode.name,curNode);

            List<String> childs = new ArrayList<>();

            for(i = k ; i < Math.min(n,k + m) ; i++){

                childs.add(a.get(i));

            }

            curNode.addChild(childs);

            for(TreeNode child : curNode.childs){

                que.add(child);

            }

            k = i;

        } 
    }

        void print(TreeNode root){

        System.out.println(
            "Node = " + root.name +
            ", Locked = " + root.isLocked +
            ", LockedBy = " + root.lockedBy
        );

        System.out.print("Children : ");

        for(TreeNode child : root.childs){
            System.out.print(child.name + " ");
        }

        System.out.println("\n");

        for(TreeNode child : root.childs){
            print(child);
        }
    }

    void temp(){
        print(root);
    }

    Boolean lock(String name , int id){

        TreeNode curNode = nameToNodeMap.get(name);
        if(curNode == null) return false;
        //return false if curNode is already locked or it has any descendents locked.
        if(curNode.isLocked == true || curNode.lockedChilds.size() > 0) return false;

        // check if any ancestor is locked if yes return false
        TreeNode parent = curNode.parent;
        while(parent != null){

            if(parent.isLocked == true) return false;

            parent = parent.parent;

        }

        // add curNode to all of its ancestors lockedChild Set
        parent = curNode.parent;
        while(parent != null){

            parent.lockedChilds.add(curNode);
            parent = parent.parent;

        }

        curNode.isLocked = true;
        curNode.lockedBy = id;

        return true;
    }

    Boolean unlock(String name , int id){

        TreeNode curNode = nameToNodeMap.get(name);
         if(curNode == null) return false;
        
        // check if curNode is already unlocked or it is locked by another user

        if(curNode.isLocked == false || curNode.lockedBy != id) return false;

        //update ancestors
        TreeNode parent = curNode.parent;
        while(parent != null){

            parent.lockedChilds.remove(curNode);
            parent = parent.parent;

        }

        curNode.lockedBy = -1;
        curNode.isLocked = false;

        return true;

    }

    Boolean upgrade(String name , int id){

        TreeNode curNode = nameToNodeMap.get(name);
         if(curNode == null) return false;

        //check if curNode is locked or there is no child which is locked
        if(curNode.isLocked == true || curNode.lockedChilds.size() == 0) return false;

        //check if any ancestor is locked
        TreeNode parent = curNode.parent;
        while(parent != null){

            if(parent.isLocked == true) return false;
            parent = parent.parent;

        }

        // check if all the locked childs are locked by same user or not 
        
        for(TreeNode child : curNode.lockedChilds){

            if(child.lockedBy != id) return false;

        }

        // unlock all the chlids
         List<TreeNode> lockedChilds = new ArrayList<>(curNode.lockedChilds);
        for(TreeNode child : lockedChilds){

            unlock(child.name, id);

        }
        // lock the curNode
        lock(curNode.name , id);

        return true;
    }

}


public class treeOfSpace{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int t = sc.nextInt();

        List<String> a = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){

            a.add(sc.next());

        }

        MaryTree tree = new MaryTree(a.get(0));

        tree.BuildTree(a, m);
        
        while(t-- > 0){

            int type = sc.nextInt();
            String name = sc.next();
            int id = sc.nextInt();

            if(type == 1){

                if(tree.lock(name, id)){
                    System.out.println("true");
                }else{
                    System.out.println("false");
                }

            }
            else if(type == 2){

                 if(tree.unlock(name, id)){
                    System.out.println("true");
                }else{
                    System.out.println("false");
                }

            }else{

                 if(tree.upgrade(name, id)){
                    System.out.println("true");
                }else{
                    System.out.println("false");
                }
            }
        }
    }
}