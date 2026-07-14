import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

// lock globally using syncronized keyword

// class Node{

//     public String name;
//     public Integer lockedBy;
//     public Boolean isLocked;
//     public Node parent;
//     public List<Node> childs;
//     public Set<Node> lockedChilds;

//     Node(String name , Node parent){

//         this.name = name;
//         this.parent = parent;
//         lockedBy = -1;
//         isLocked = false;
//         this.childs = new ArrayList<>();
//         this.lockedChilds = new HashSet<>();

//     }
    
//     void addChild(List<String> childs){

//         for(String child : childs){

//             this.childs.add(new Node(child,this));

//         }

//     }
// }

// public class lockThreadSafe {
//     public Node root;
//    public Map<String , Node> nameToNodeMap = new HashMap<>();
   
//    private final Object globalLock = new Object();
   
//     boolean lock(String name , int id){

//         synchronized(globalLock){

//             Node curNode = nameToNodeMap.get(name);
//         if(curNode == null) return false;

//         // check if already locked 
//         if(curNode.isLocked) return false;

//         //check for ancestors
//         Node parent = curNode.parent;
//         while(parent != null){

//             if(parent.isLocked) return false;
//             parent = parent.parent;

//         }

//         //check for descendants
//         if(curNode.lockedChilds.size() > 0) return false;

//         curNode.isLocked = true;
//         curNode.lockedBy = id;

//         return true;

//         }

//     }

// }


//lock using Re-entrant lock globally.

// class Node{

//     public String name;
//     public Integer lockedBy;
//     public Boolean isLocked;
//     public Node parent;
//     public List<Node> childs;
//     public Set<Node> lockedChilds;

//     Node(String name , Node parent){

//         this.name = name;
//         this.parent = parent;
//         lockedBy = -1;
//         isLocked = false;
//         this.childs = new ArrayList<>();
//         this.lockedChilds = new HashSet<>();

//     }
    
//     void addChild(List<String> childs){

//         for(String child : childs){

//             this.childs.add(new Node(child,this));

//         }

//     }
// }

// public class lockThreadSafe {
//     public Node root;
//    public Map<String , Node> nameToNodeMap = new HashMap<>();
   
//    private final ReentrantLock globalLock = new ReentrantLock();
   
//     boolean lock(String name , int id){

//         globalLock.lock();

//         try{

//              Node curNode = nameToNodeMap.get(name);
//         if(curNode == null) return false;

//         // check if already locked 
//         if(curNode.isLocked) return false;

//         //check for ancestors
//         Node parent = curNode.parent;
//         while(parent != null){

//             if(parent.isLocked) return false;
//             parent = parent.parent;

//         }

//         //check for descendants
//         if(curNode.lockedChilds.size() > 0) return false;

//         curNode.isLocked = true;
//         curNode.lockedBy = id;

//         return true;

//         }finally{
//             globalLock.unlock();
//         }

//     }

// }

// using syncronized for more granular locking 

// class Node{

//     public String name;
//     public Integer lockedBy;
//     public Boolean isLocked;
//     public Node parent;
//     public List<Node> childs;
//     public Set<Node> lockedChilds;
//     public final Object nodeLock = new Object();

//     Node(String name , Node parent){

//         this.name = name;
//         this.parent = parent;
//         lockedBy = -1;
//         isLocked = false;
//         this.childs = new ArrayList<>();
//         this.lockedChilds = new HashSet<>();

//     }
    
//     void addChild(List<String> childs){

//         for(String child : childs){

//             this.childs.add(new Node(child,this));

//         }

//     }
// }

// public class lockThreadSafe {
//     public Node root;
//    public Map<String , Node> nameToNodeMap = new HashMap<>();
   
   
   
//     boolean lock(String name , int id){

      

//         Node curNode = nameToNodeMap.get(name);
//         if(curNode == null) return false;

//         synchronized(curNode.nodeLock){

//              // check if already locked 
//         if(curNode.isLocked) return false;

//         //check for ancestors
//         Node parent = curNode.parent;
//         while(parent != null){

//             if(parent.isLocked) return false;
//             parent = parent.parent;

//         }

//         //check for descendants
//         if(curNode.lockedChilds.size() > 0) return false;

//         curNode.isLocked = true;
//         curNode.lockedBy = id;

//         return true;


//         }
//     }

// }


// node-level locking using reentrantLock 

// class Node{

//     public String name;
//     public Integer lockedBy;
//     public Boolean isLocked;
//     public Node parent;
//     public List<Node> childs;
//     public Set<Node> lockedChilds;
//     public final ReentrantLock nodeLock = new ReentrantLock();

//     Node(String name , Node parent){

//         this.name = name;
//         this.parent = parent;
//         lockedBy = -1;
//         isLocked = false;
//         this.childs = new ArrayList<>();
//         this.lockedChilds = new HashSet<>();

//     }
    
//     void addChild(List<String> childs){

//         for(String child : childs){

//             this.childs.add(new Node(child,this));

//         }

//     }
// }

// public class lockThreadSafe {
//     public Node root;
//    public Map<String , Node> nameToNodeMap = new HashMap<>();
   
   
   
//     boolean lock(String name , int id){

      

//         Node curNode = nameToNodeMap.get(name);
//         if(curNode == null) return false;

//         curNode.nodeLock.lock();

//        try{

//               // check if already locked 
//         if(curNode.isLocked) return false;

//         //check for ancestors
//         Node parent = curNode.parent;
//         while(parent != null){

//             if(parent.isLocked) return false;
//             parent = parent.parent;

//         }

//         //check for descendants
//         if(curNode.lockedChilds.size() > 0) return false;

//         curNode.isLocked = true;
//         curNode.lockedBy = id;

//         return true;

//        }finally{

//         curNode.nodeLock.unlock();

//        }

//     }    
// }


// path locking with reentrant Lock


// class Node{

//     public String name;
//     public Integer lockedBy;
//     public Boolean isLocked;
//     public Node parent;
//     public List<Node> childs;
//     public Set<Node> lockedChilds;
//     public final ReentrantLock nodeLock = new ReentrantLock();

//     Node(String name , Node parent){

//         this.name = name;
//         this.parent = parent;
//         lockedBy = -1;
//         isLocked = false;
//         this.childs = new ArrayList<>();
//         this.lockedChilds = new HashSet<>();

//     }
    
//     void addChild(List<String> childs){

//         for(String child : childs){

//             this.childs.add(new Node(child,this));

//         }

//     }
// }

// public class lockThreadSafe {
//     public Node root;
//    public Map<String , Node> nameToNodeMap = new HashMap<>();
   
   
   
//     boolean lock(String name , int id){

      

//         Node curNode = nameToNodeMap.get(name);
//         if(curNode == null) return false;

//         List<ReentrantLock> pathNodeLocks = new ArrayList<>();
//         Node parent = curNode;
//         while(parent != null){

//             pathNodeLocks.add(parent.nodeLock);
//             parent = parent.parent;

//         }

//         for(ReentrantLock curLock : pathNodeLocks){

//             curLock.lock();

//         }

//        try{

//               // check if already locked 
//         if(curNode.isLocked) return false;

//         //check for ancestors
//         parent = curNode.parent;
//         while(parent != null){

//             if(parent.isLocked) return false;
//             parent = parent.parent;

//         }

//         //check for descendants
//         if(curNode.lockedChilds.size() > 0) return false;

//         curNode.isLocked = true;
//         curNode.lockedBy = id;

//         return true;

//        }finally{

//             for(ReentrantLock curLock : pathNodeLocks){

//                 curLock.unlock();

//             }

//        }

//     }    
// }



// solving without using reentrant Lock 

class Node{

    public String name;
    public Integer lockedBy;
    public Integer lockedCnt;
    public Node parent;
    public List<Node> childs;
    public Set<Node> lockedChilds;
    

    Node(String name , Node parent){

        this.name = name;
        this.parent = parent;
        lockedBy = -1;
        lockedCnt = 0;
        this.childs = new ArrayList<>();
        this.lockedChilds = new HashSet<>();

    }
    
    void addChild(List<String> childs){

        for(String child : childs){

            this.childs.add(new Node(child,this));

        }

    }
}

public class lockThreadSafe {
    public Node root;
   public Map<String , Node> nameToNodeMap = new HashMap<>();
   
   
   
    boolean lock(String name , int id){

      

        Node curNode = nameToNodeMap.get(name);
        if(curNode == null) return false;
   
              // check if already locked 
        if(curNode.lockedCnt > 0) return false;
        curNode.lockedCnt++;

        // what is we create atoming Integer for lockedCnt and update the value using compareAndSet than this validation and update would happen as an atomic operatoin and hence remove the same node concurrency problem
        

        if(curNode.lockedCnt > 1){ //similairly this can also be repalced with atomic INteger logic

            curNode.lockedCnt--;
            return false;

        }



        //check for ancestors
        Node parent = curNode.parent;
        while(parent != null){
            if(parent.lockedCnt > 0 || curNode.lockedChilds.size() > 0){

                Node cur = curNode.parent;

                while(cur != parent){

                    cur.lockedChilds.remove(curNode);
                    cur = cur.parent;

                }
                curNode.lockedCnt--;
                return false;
            }

            parent.lockedChilds.add(curNode);
            parent = parent.parent;
        }

        //check for descendants
        if(curNode.lockedChilds.size() > 0){  
            curNode.lockedCnt--;
            return false;
        }
        
        curNode.lockedBy = id;

        return true;

    }    
}




