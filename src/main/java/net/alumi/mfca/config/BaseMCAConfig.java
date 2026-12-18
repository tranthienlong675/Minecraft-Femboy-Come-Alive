package net.alumi.mfca.config;


import fabric.net.conczin.mca.Config;

public final class BaseMCAConfig {
    public static boolean useMCAVoice() {
        return Config.getInstance().useMCAVoices;
    }
}
