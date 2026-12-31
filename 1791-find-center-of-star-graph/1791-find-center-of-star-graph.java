class Solution {
    public int findCenter(int[][] edges) {
        int i=0;
        int j=1;
        int val=0;
        while(j<edges.length){
            if(edges[i][0]==edges[j][0] || edges[i][0]==edges[j][1]){
                val=edges[i][0];
            }else if(edges[i][1]==edges[j][0] || edges[i][1]==edges[j][1]){
                val=edges[i][1];
            }
            i++;
            j++;
        }
        return val;
    }
}