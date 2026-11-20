class Queue {
    static int rear = -1;
    static int front = -1;
    static int size = 5;
    static boolean isEmpty(){
        return rear == -1;

    }
    static boolean isFull(){
        return rear == size-1;
    }
    static void enqueue(int[] queue,int value){
        if(isFull()){
            System.out.println("Queue overflow");
        }
        else{
            if(front == -1){
                front++;
            }
            queue[++rear] = value;
            System.out.println("Added:" + value);
        }
    }
    static void dequeue(int[] queue){
        if(isEmpty()){
            System.out.println("Queue underflow");
        }
        else{
            System.out.println("Dequeue:" + queue[front++]);
        }
    }
    static void peek(int[] queue){
        if(isEmpty()){
            System.out.println("Queue underflow");
        }
        else{
            System.out.println("Peek value:" + queue[front]);
        }
    }
    static void display(int[] queue){
        if(isEmpty()){
            System.out.println("Queue underflow");
        }
        else{
            System.out.println("Queue elements are:");
            for(int i=front;i<=rear;i++){
                System.out.println(queue[i]);
            }
        }
    }
    public static void main(String[] args){
        int queue[] = new int[5];
        enqueue(queue, 10);
        enqueue(queue,20);
        enqueue(queue,30);
        display(queue);
        dequeue(queue);
        peek(queue);
    }   
 }




