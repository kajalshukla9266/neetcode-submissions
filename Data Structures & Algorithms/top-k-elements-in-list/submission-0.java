class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for (int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        
        }
        List<Integer>[]buckets= new List[nums.length+1];
        for(int num:map.keySet()){//keys nikal kr do
        int freq=map.get(num);//count for each number do
        if(buckets[freq]==null){
            buckets[freq]=new ArrayList<>();
        }
        buckets[freq].add(num);
    }
        int[]result=new int[k];
        int index=0;
         for(int i=buckets.length-1;i>=0;i--){
            if(buckets[i]!=null){
for(int num:buckets[i]){
    result[index++]=num;//ek ek krke  index badha
    if(index==k){//jese hi k hua toh
        return result;
    }
}
            }
        }
        return result;
        
    }
    }

