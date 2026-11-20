import java.util.Scanner;
class Productgst {
    public static void main(String[] args) {
        Scanner prdgst = new Scanner(System.in);
        System.out.println("Enter number of products:");
        int nopro = prdgst.nextInt();
        System.out.println("Ente price:");
        int price = prdgst.nextInt();
        int totalprice = nopro * price;
        System.out.println("Enter gst amount:");
        int gst = prdgst.nextInt();
        int sbillamount = totalprice+( (totalprice * gst ) / 100 );
        System.out.println("Final Bill:Rs" + billamount);
    }
}
