public class Main {
    public static void main(String[] args) {
        System.out.println(revers("J@va the be$t!123"));
    }
    public static String revers(String s){
        if (s == null) return null;

        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            if  (!Character.isLetter(chars[left])){
                left++;
                continue;
            }
            if  (!Character.isLetter(chars[right])) {
                right--;
                continue;
            }
            char tmp = chars[left];
            chars[left] = chars[right];
            chars[right] = tmp;
            left++;                     // сдвигаем указатели навстречу
            right--;
        }
        return new String(chars);
    }
}
