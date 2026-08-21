public class Main {
    public static void main(String[] args) {
        Queue q = new Queue();
        //Thêm phần tử vào Queue
        q.enQueue(14);
        q.enQueue(22);
        q.enQueue(6);
        //Hiển thị danh sách
        q.displayQueue(); //Kết quả 14 22 6
        //Xóa phần tử khỏi Queue
        System.out.println("Giá trị lấy ra: " + q.deQueue()); // 14
        System.out.println("Giá trị lấy ra: " + q.deQueue()); //22
        //Hiển thị lại danh sách
        q.displayQueue(); //Kết quả: 6
        //Thêm phần tử mới
        q.enQueue(9);
        q.enQueue(20);

        q.displayQueue();// Kết quả 6, 9, 20
    }
}
