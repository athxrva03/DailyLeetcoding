class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < students.length ; i++) {
            q.add(students[i]);
        }

        int a = 0;
        int count = 0;
        while(!q.isEmpty() && count < q.size()){
            if(q.peek() != sandwiches[a]){
                int ele = q.poll();
                q.add(ele);
                count++;
            }else{
                q.poll();
                a++;
                count = 0;
            }
        }

        return q.size();
    }
}