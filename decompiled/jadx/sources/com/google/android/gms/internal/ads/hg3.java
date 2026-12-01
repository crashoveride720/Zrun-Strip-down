package com.google.android.gms.internal.ads;

import com.jieli.component.audio.AudioConfig;

/* JADX INFO: loaded from: classes4.dex */
public enum hg3 {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    HTML_DISPLAY("htmlDisplay"),
    NATIVE_DISPLAY("nativeDisplay"),
    VIDEO("video"),
    AUDIO(AudioConfig.DIR_AUDIO);


    /* JADX INFO: renamed from: a */
    public final String f49267a;

    hg3(String str) {
        this.f49267a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f49267a;
    }
}
