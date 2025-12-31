package StructuralPatterns.Bridge.remotes;

public class AdvancedRemote extends Remote {
    public AdvancedRemote(StructuralPatterns.Bridge.devices.Device device) {
        super(device);
    }

    public void mute() {
        device.setVolume(0);
    }

}
