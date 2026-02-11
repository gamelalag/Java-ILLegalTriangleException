import java.util.Scanner;
public class ILLegalTriangleException extends Exception {
    public ILLegalTriangleException(String message) {
        super(message);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Nhập vao do dai 3 canh cua tam giac");
            System.out.println("canh a:");
            int a = sc.nextInt();
            System.out.println("canh b:");
            int b = sc.nextInt();
            System.out.println("canh c:");
            int c = sc.nextInt();
            Triangle(a,b,c);
            System.out.println("tam giac hop le");
        }catch (ILLegalTriangleException e)
        {
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println("Loi du lieu nhap vao");
        }
        finally {
            sc.close();
        }
    }
    public static void Triangle(int a,int b, int c) throws ILLegalTriangleException{
        if(a<=0 || b<=0 || c<=0){
        throw new ILLegalTriangleException("Canh tam giac khong dc nho hon 0");
    }
        if(a +b <=c || a+c<=b || b+c<=a){
            throw new ILLegalTriangleException("tong 2 canh khong duoc nho hon canh kia");
        }
}
}
