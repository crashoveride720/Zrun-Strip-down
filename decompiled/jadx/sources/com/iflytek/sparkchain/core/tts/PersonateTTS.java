package com.iflytek.sparkchain.core.tts;

/* JADX INFO: loaded from: classes4.dex */
public class PersonateTTS extends TTS {
    public PersonateTTS(String str, TTS.RequestType requestType) {
        super(str, requestType.getValue());
    }

    private native int initEngine(int i10);

    private native int personateTTSCreate(String str, int i10);

    private native void setAbilityId(int i10, String str);

    private native void setTTSMaxTokens(int i10, int i11);

    private native void setTTSOralLevel(int i10, String str);

    private native void setTTSSparkAssist(int i10, boolean z10);

    private native void setTTSTopK(int i10, int i11);

    private native void setUrl(int i10, String str);

    public void abilityId(String str) {
        setAbilityId(this.sid, str);
    }

    @Override // com.iflytek.sparkchain.core.tts.TTS
    public int create(String str) {
        return create(str, TTS.RequestType.Online.getValue());
    }

    public int init() {
        return initEngine(this.sid);
    }

    public void maxTokens(int i10) {
        setTTSMaxTokens(this.sid, i10);
    }

    public void oralLevel(String str) {
        setTTSOralLevel(this.sid, str);
    }

    public void sparkAssist(boolean z10) {
        setTTSSparkAssist(this.sid, z10);
    }

    public void topK(int i10) {
        setTTSTopK(this.sid, i10);
    }

    public void url(String str) {
        setUrl(this.sid, str);
    }

    public PersonateTTS(String str) {
        super(str);
    }

    public PersonateTTS(String str, String str2, TTS.RequestType requestType) {
        super(str, str2, requestType.getValue());
    }

    @Override // com.iflytek.sparkchain.core.tts.TTS
    public int create(String str, int i10) {
        return personateTTSCreate(str, i10);
    }
}
