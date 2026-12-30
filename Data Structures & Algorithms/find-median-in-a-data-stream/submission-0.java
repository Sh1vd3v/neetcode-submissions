class MedianFinder {
    private PriorityQueue<Integer> rightHeap;
    private PriorityQueue<Integer> leftHeap;

    public MedianFinder() {
        rightHeap = new PriorityQueue<>();
        leftHeap = new PriorityQueue<>(Comparator.reverseOrder());
    }
    
    public void addNum(int num) {

        // System.out.println(leftHeap.size());
        if(leftHeap.size() == 0){

            // System.out.println("Right Heap added 00000" + num);
            leftHeap.add(num);
        }
        else if(rightHeap.size() == leftHeap.size()){
            if(rightHeap.peek() < num){

                // System.out.println("if left Heap added" + num);
                leftHeap.add(rightHeap.poll());
                rightHeap.add(num);
            }
            else{

                // System.out.println("left Heap added" + num);
                leftHeap.add(num);
            }
            
        }
        else{
            if(leftHeap.peek() > num){

                // System.out.println("else Right Heap added" + num);
                rightHeap.add(leftHeap.poll());
                leftHeap.add(num);
            }
            else{
                // System.out.println("Right Heap added" + num);
                rightHeap.add(num);
            } 
        }
        // System.out.println("leftHeap" + leftHeap.peek() + " " + rightHeap.peek() + " " + num);
        
    }
    
    public double findMedian() {

        if(leftHeap.size() == 0) return 0;

        if(leftHeap.size() > rightHeap.size()) return leftHeap.peek();

        else{
            // System.out.println(leftHeap.peek() + " " + rightHeap.peek());
            return ((double)leftHeap.peek() + (double)rightHeap.peek())/2;
        }


        
    }
}
