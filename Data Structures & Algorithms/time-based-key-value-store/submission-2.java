class TimeMap {
HashMap<String,ArrayList<Pair<Integer,String>>>map;
    public TimeMap() { 
        map=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
   if(!map.containsKey(key)){//key ni hai toh key ek arraylist mein dalo
    map.put(key,new ArrayList<>());//ab uski uski values dalo    
   }  
   map.get(key).add(new Pair<>(timestamp,value));  
    }
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }
        int timestart=0;
        int timeend=map.get(key).size()-1;
        String ans="";
        while(timestart<=timeend){
            int mid=timestart+(timeend-timestart)/2;
            //getkey timestamp dega kyuki uski position pehle hai
            //getvalue hme doosri position wali chiz deta hai
         if(map.get(key).get(mid).getKey()<=timestamp){
          ans=  map.get(key).get(mid).getValue();//ye mid index pr pair of value dega  
            timestart=mid+1;//most recent wala update hota rhe
         }
         else {
            timeend=mid-1;
         }
        }
        return ans;
    } 
}
