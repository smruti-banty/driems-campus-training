public class Remote {
    private int channelNum;
    private int volume;

    public Remote() {
        channelNum = 100;
    }

    public void chageChannel(int channelNum) {
        if (channelNum >= 100 && channelNum <= 999) {
            this.channelNum = channelNum;
        }
    }

    public void channelUp() {
        if (channelNum >= 100 && channelNum <= 999) {
            channelNum++;
        }
    }

    public void channelDown() {
        if (channelNum >= 100 && channelNum <= 999) {
            channelNum--;
        }
    }

    public int getChannel() {
        return channelNum;
    }

    public int getVolume() {
        return volume;
    }
}
