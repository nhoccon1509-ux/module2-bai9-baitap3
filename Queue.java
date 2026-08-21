public class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        this.front = null;
        this.rear = null;
    }
    //Thêm phần tử vào hàng đợi (enQueue)
    public void enQueue(int value) {
        Node temp = new Node(value);

        //B1&B2: Kiểm tra hàng đợi trống
        if (this.front == null) {
            this.front = temp;
            this.rear = temp;
            this.rear.link = this.front; //Liên kết vòng
        } else {
            this.rear.link = temp;
            this.rear = temp;
            this.rear.link = this.front;//Node rear luôn chứa địa chỉ của Node front
        }
    }
    //Lấy phần tử ra khỏi hàng đợi (deQueue)
    public Integer deQueue() {
        //B1&B2: kiểm tra hàng đợi trống
        if (this.front == null) {
            System.out.println("Hàng đợi trống!");
            return null;
        }
        int value;
        //B3: kiểm tra Front == Rear hay không
        if ( this.front == this.rear) {
            value = this.front.data;
            this.front = null;
            this.rear = null;
        } else {
            Node temp = this.front;
            value = temp.data;
            this.front = this.front.link; //Gán Front vào node liền sau
            this.rear.link = this.front; //Trỏ dịa chỉ Front trong node Rear tới Front mới
        }
        return value;
    }
    //Hiển thị các phần tử trong hàng đợi
    public void displayQueue() {
        if (this.front == null) {
            System.out.println("Hàng đợi trống!");
            return;
        }
        Node temp = this.front;
        System.out.print("Các phần tử trong Queue: ");
        do {
            System.out.println(temp.data + " ");
            temp = temp.link;
        } while (temp != this.front);
        System.out.println();
    }
}
