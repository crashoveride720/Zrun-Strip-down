package com.iflytek.sparkchain.core.tts;

/* JADX INFO: loaded from: classes4.dex */
public class OnlineTTS extends TTS {
    public OnlineTTS(String str) {
        super(str);
    }

    private native int onlineTTSCreate(String str);

    private native int setAue(int i10, String str);

    private native int setAuf(int i10, String str);

    private native int setSfl(int i10, int i11);

    private native int setTte(int i10, String str);

    public void aue(String str) {
        setAue(this.sid, str);
    }

    public void auf(String str) {
        setAuf(this.sid, str);
    }

    @Override // com.iflytek.sparkchain.core.tts.TTS
    public int create(String str) {
        return onlineTTSCreate(str);
    }

    public void sfl(int i10) {
        setSfl(this.sid, i10);
    }

    public void tte(String str) {
        setTte(this.sid, str);
    }
}
