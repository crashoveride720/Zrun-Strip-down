package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public enum AudioType {
    MP3("mp3"),
    WAV("wav"),
    AAC("aac"),
    PCM("pcm");


    /* JADX INFO: renamed from: a */
    private final String f64116a;

    AudioType(String str) {
        this.f64116a = str;
    }

    public String getValue() {
        return this.f64116a;
    }
}
