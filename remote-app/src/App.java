public class App {
    public static void main(String[] args) throws Exception {
        Remote remote = new Remote();

        remote.chageChannel(200);
        System.out.println(remote.getChannel());

        remote.chageChannel(1200);
        System.out.println(remote.getChannel());
    }
}
