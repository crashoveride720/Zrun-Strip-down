package com.baidu.navisdk.comapi.tts;

/* JADX INFO: loaded from: classes2.dex */
public interface IBNTTSPlayerListener {
    public static final int PLAYER_STATE_ERROR = 4;
    public static final int PLAYER_STATE_IDLE = 1;
    public static final int PLAYER_STATE_NOT_INIT = 0;
    public static final int PLAYER_STATE_PAUSE = 3;
    public static final int PLAYER_STATE_PLAYING = 2;
    public static final int PLAYER_XD_WAKE_UP = 100;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener$a */
    public interface InterfaceC4611a {
    }

    @Deprecated
    int cancelAudio();

    String getCurTTSSpeech();

    int getCurrentVolume();

    int getTTSState();

    boolean hasInitialized();

    void initTTSPlayer();

    void pauseTTS();

    void phoneCalling();

    void phoneHangUp();

    @Deprecated
    int playAudio(String str, InterfaceC4611a interfaceC4611a);

    int playTTSText(int i10, String str, String str2, int i11, String str3, String str4, boolean z10);

    int playTTSText(C4621c c4621c);

    int playXDTTSText(int i10, String str, String str2, int i11, String str3, String str4);

    int playXDTTSText(C4621c c4621c);

    void releaseTTSPlayer();

    void resumeTTS();

    void setEnableTimeOut(boolean z10);

    void setTTSVolume(int i10);

    void stopTTS();
}
