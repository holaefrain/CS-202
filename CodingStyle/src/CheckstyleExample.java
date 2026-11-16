// STAND-IN: replace this with the CheckstyleExample.java from Canvas/Drive.
// It is deliberately badly indented and has spaces around "=" so Format Document has work to do.
public class CheckstyleExample {
        private int count = 0;
        private String label = "example";

        public static void main(String[] args) {
                CheckstyleExample example = new CheckstyleExample();
                int total = 0;
                for (int i = 0; i < 5; i++) {
                        total = total + i;
                }
                example.count = total;
                System.out.println(example.label + ": " + example.count);
        }
}
