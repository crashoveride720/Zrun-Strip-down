package com.baidu.navisdk.tts;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class BNTTS {
    public static int getCurrentVolume() {
        return BNTTSPlayer.getInstance().getCurrentVolume();
    }

    public static int getInitState() {
        return BNTTSPlayer.getInstance().getInitState();
    }

    public static int getTTSState() {
        return BNTTSPlayer.getInstance().getTTSState();
    }

    public static void init(Context context, String str, String str2, String str3, ITTSInitListener iTTSInitListener) {
        BNTTSPlayer.getInstance().initPlayer(context, str, str2, str3, iTTSInitListener);
    }

    public static int pauseTTS() {
        return BNTTSPlayer.getInstance().pauseTTS();
    }

    public static int resumeTTS() {
        return BNTTSPlayer.getInstance().resumeTTS();
    }

    public static void setCurrentVolume(int i10) {
        BNTTSPlayer.getInstance().setCurrentVolume(i10);
    }

    public static void setEnableTimeOut(boolean z10) {
        BNTTSPlayer.getInstance().setEnableTimeOut(z10);
    }

    public static void setOnTTSStateChangedListener(OnTTSStateChangedListener onTTSStateChangedListener) {
        BNTTSPlayer.getInstance().setOnTTSStateChangedListener(onTTSStateChangedListener);
    }

    public static void setTTSLogEnable(boolean z10) {
        BNTTSPlayer.getInstance().setTTSLogEnable(z10);
    }

    public static void stopTTS() {
        BNTTSPlayer.getInstance().stopTTS();
    }
}
