public class Topic1 {
    public static void main(String[] args) {
        int[] k = new int[6]; //定义一个整形数组，长度为6
        for(int i = 0;i < 6;i++){
            k[i] = i;
        }
        System.out.println("k[3]="+k[3]);
        for(int i = 0;i<k.length;i++){
            System.out.print("k["+i+"]"+k[i]+"\t");  //'\t' 表示跳转一个制表符，相当于tab，四格缩进
        }
    }
}