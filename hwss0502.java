
public class hwss0502 {
    public static void main(String[] args) {
        long startTime, endTime;
        String s = "";
        startTime=System.currentTimeMillis();
        for (int i = 0; i < 100000; i++) {
            s += "Hello";
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với String: " + (endTime - startTime) + " ms");
        StringBuilder sb = new StringBuilder();
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000000; i++) {
            sb.append("Hello");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuilder: " + (endTime - startTime) + " ms");
        StringBuffer sbf = new  StringBuffer();
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000000; i++) {
            sbf.append("Hello");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuffer: " + (endTime - startTime) + " ms");
    }
}
