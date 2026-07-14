import java.util.*;




public class oddLengthCycle{

    boolean isOddCyclePresent(int curNode , int curColor , List<List<Integer>> adjList , int[] color ){

        color[curNode] = curColor;

        int nextColor = curColor == 1 ? 2 : 1;

        for(int adjNode : adjList.get(curNode)){

            if(color[adjNode] == 0){

                if(isOddCyclePresent(adjNode,nextColor,adjList,color)) return true;

            }else if(color[adjNode] == curColor){

                return true;

            }

        }
        
        return false;
    }

    boolean checkOddLengthCycle(List<List<Integer>> adjList, int V){
    
        int [] color = new int[2];

        for(int i = 0 ; i < V ; i++){

            if(isOddCyclePresent(i,1,adjList,color)) return true;
            
        }

        return false;
    }

    public static void main(String[] args){

        

    }

}