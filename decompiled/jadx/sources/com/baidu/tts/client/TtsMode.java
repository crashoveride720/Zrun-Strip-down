package com.baidu.tts.client;

import com.baidu.tts.EnumC8123w2;

/* JADX INFO: loaded from: classes3.dex */
public enum TtsMode {
    ONLINE(EnumC8123w2.ONLINE),
    OFFLINE(EnumC8123w2.OFFLINE),
    MIX(EnumC8123w2.MIX);


    /* JADX INFO: renamed from: a */
    public final EnumC8123w2 f38580a;

    TtsMode(EnumC8123w2 enumC8123w2) {
        this.f38580a = enumC8123w2;
    }

    public String getDescription() {
        return this.f38580a.f39309b;
    }

    public int getMode() {
        return this.f38580a.f39308a;
    }

    public EnumC8123w2 getTtsEnum() {
        return this.f38580a;
    }
}
