class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // ===========PRIORITY QUEUE====
        //  HashMap<Integer, Integer> map = new HashMap<>();

        // for (int num : nums) {
        //     map.put(num, map.getOrDefault(num, 0) + 1);
        // }

      

        // PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.getValue(), b.getValue()));

        // for(Map.Entry<Integer, Integer> entry: map.entrySet()){

        //     pq.offer(entry);

        //     if(pq.size() > k){
        //         pq.poll();
        //     }
        // }

        // int [] result = new int[k];

        // for(int i = 0 ; i < k; i++){
        //     result[i] = pq.poll().getKey();
        // }

        // return result;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.getValue(), b.getValue()));
        PriorityQueue<Integer> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(map.get(a), map.get(b))
);

        // for(Map.Entry<Integer, Integer> entry: map.entrySet()){

        //     pq.offer(entry);

        //     if(pq.size() > k){
        //         pq.poll();
        //     }
        // }

        for (int num : map.keySet()) {
    pq.offer(num);

    if (pq.size() > k) {
        pq.poll();
    }
}

        // int[] result = new int[k];
        // int counter = 0; 

        // for(Map.Entry<Integer, Integer> entry : pq){

        //     result[counter++] = entry.getKey();
        // }

        // return result;

        int[] result = new int[k];

for (int i = 0; i < k; i++) {
    result[i] = pq.poll();
}
return result;

//         - Time: \(O(n + u\log k)\)
// - Auxiliary space: \(O(u+k)=O(u)\)
// Since \(u \leq n\), the commonly stated worst-case complexities are \(O(n\log k)\) time and \(O(n)\) space (for \(k \geq 2\)).

        
        //=================BRUTE FORCE APPROACH===
        // HashMap<Integer, Integer> map = new HashMap<>();
        // int[] result = new int[k];

        // for(int num: nums){
        //     map.put(num, map.getOrDefault(num,0)+1);
        // }
        
        // for(int i = 0 ; i < k ; i++){

        //     int maxFreq = -1;
        //     int element = -1;


        //     for(Map.Entry<Integer, Integer> entry: map.entrySet()){

        //         if(entry.getValue() > maxFreq){
        //             maxFreq = entry.getValue();
        //             element = entry.getKey();
        //         }


        //     }

        //     result[i] = element;
        //     map.remove(element);
        // }


        // return result;
    }
}