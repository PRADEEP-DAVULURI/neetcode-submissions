class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {


Map<String, List<String>> map = new HashMap<>();

for(String word : strs){

char[]letters = word.toCharArray();
Arrays.sort(letters);
String key = new String(letters); // to convert the sorted letters again in a string format

if(!map.containsKey(key)){

    map.put(key, new ArrayList<>());
}

/*if (!map.containsKey("aet")) {
    map.put("aet", new ArrayList<>());
}
map.get("aet").add("eat");
*/


map.get(key).add(word);

}


return new ArrayList<>(map.values());
         
        
    }
}


