public class UppercaseFormatter {
    public static void main(String[] args) {
        MessageFormatter formatter = new MessageFormatter() {
            @Override
            public String format(String message) {
                return message.toUpperCase();
            }
        };

        String result = formatter.format("hello world");
        System.out.println(result);
    }
}
