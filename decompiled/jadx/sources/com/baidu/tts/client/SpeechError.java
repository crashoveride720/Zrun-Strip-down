package com.baidu.tts.client;

/* JADX INFO: loaded from: classes3.dex */
public class SpeechError {
    public int code;
    public String description;

    public String toString() {
        return "(" + this.code + ")" + this.description;
    }
}
