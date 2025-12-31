package StructuralPatterns.Bridge;

import StructuralPatterns.Bridge.devices.Device;
import StructuralPatterns.Bridge.devices.Radio;
import StructuralPatterns.Bridge.devices.Tv;
import StructuralPatterns.Bridge.remotes.AdvancedRemote;
import StructuralPatterns.Bridge.remotes.Remote;

public class Main {
    public static void main(String[] args) {
        Device radio = new Radio();
        Device tv = new Tv();

        Remote remote = new Remote(radio);
        AdvancedRemote advancedRemote = new AdvancedRemote(tv);

        System.out.println("Testing Radio with Basic Remote");

        remote.togglePower();
        remote.volumeDown();
        remote.channelDown();
        System.out.println(radio.toString());

        remote.togglePower();
        remote.volumeUp();
        remote.channelUp();
        System.out.println(radio.toString());

        System.out.println("\nTesting TV with Advanced Remote");
        advancedRemote.togglePower();
        advancedRemote.mute();
        System.out.println(tv.toString());

        advancedRemote.togglePower();
        advancedRemote.volumeUp();
        advancedRemote.channelUp();
        System.out.println(tv.toString());
    }
}
