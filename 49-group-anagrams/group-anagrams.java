class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {


        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for(String w: strs){

            char[] arr = w.toCharArray();
            Arrays.sort(arr);

            String key = new String(arr);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(w);
        }

        List<List<String>> outerList = new ArrayList<>();

        for(ArrayList<String> arr: map.values())
        {
            outerList.add(arr);
        }

        return outerList;


    }
}