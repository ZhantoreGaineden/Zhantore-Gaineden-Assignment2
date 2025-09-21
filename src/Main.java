public class Main {
    public static void main(String[] args) {
        System.out.println(" Traditional Kazakh Concert:");
        MusicSchool traditional = new MusicSchool(new TraditionalInstrumentFactory());
        traditional.concert();

        System.out.println("\n Modern Fusion Concert:");
        MusicSchool modern = new MusicSchool(new ModernInstrumentFactory());
        modern.concert();
    }
}


