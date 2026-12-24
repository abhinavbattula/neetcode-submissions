class MedianFinder {

    // every value in MinHeap is less than equal to every value in MaxHeap
    PriorityQueue<Integer> minHeap; // we store max values
    PriorityQueue<Integer> maxHeap; // we store Min values
    public MedianFinder() {
        this.minHeap= new PriorityQueue<>((a,b)->b-a);
        this.maxHeap= new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        
        this.minHeap.offer(num);

        if(!minHeap.isEmpty() && !maxHeap.isEmpty() && minHeap.peek()> maxHeap.peek()){
            maxHeap.offer(minHeap.poll());
        }

        if(maxHeap.size()> minHeap.size()+1){
            minHeap.offer(maxHeap.poll());
        }    
         if(minHeap.size()> maxHeap.size()+1){
            maxHeap.offer(minHeap.poll());
        }    
    }
    
    public double findMedian() {
        int length1 = this.minHeap.size();
        int length2 = this.maxHeap.size();
        if((length1+length2)%2==0){
            return (double)(this.minHeap.peek() + this.maxHeap.peek())/2;
        } else {
            if(length1>length2){
                return (double)this.minHeap.peek();
            } else {
                return (double)this.maxHeap.peek();
            }
        }
    }
}
