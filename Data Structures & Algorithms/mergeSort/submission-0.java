// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
       
       return devide(pairs, 0, pairs.size()-1);
    }

    private List<Pair> devide(List<Pair> pairs, int l, int r){
        if(l<r){
            int m = (l+r)/2;
            devide(pairs,l,m);
            devide(pairs,m+1,r);
            merge(pairs,l,m,r);
        }
        return pairs;
    }

    private void merge(List<Pair> pairs, int l, int m, int r){

        int length1 = m-l+1;
        int length2 = r-m;

        List<Pair> L1 = new ArrayList<Pair>();
        List<Pair> L2 = new ArrayList<Pair>();

        for(int i=0; i<length1; i++){
            L1.add(i,pairs.get(l+i));
        }

        for(int i=0; i<length2; i++){
            L2.add(i,pairs.get(m+1+i));
        }

        int i=0;
        int j=0;
        int k=l;

        while(i<length1 && j<length2){
            if(L1.get(i).key<=L2.get(j).key){
                pairs.set(k, L1.get(i));
                i++;
            } else{
                pairs.set(k,L2.get(j));
                j++;
            }
            k++;
        }

        while(i<length1){
            pairs.set(k, L1.get(i));
            k++;
            i++;
        }

        while(j<length2){
            pairs.set(k, L2.get(j));
            j++;
            k++;
        }

    }
}
