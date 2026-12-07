class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> r=new ArrayList<>();
        r.add(1);
        for(int i=0;i<rowIndex;i++){
            List<Integer> curr=new ArrayList<>();
            curr.add(1);
            for(int j=1;j<r.size();j++){
                curr.add(r.get(j-1)+r.get(j));
            }
            curr.add(1);
            r=curr;
        }
        return r;
    }
}