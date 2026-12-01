package com.baidu.navisdk.jni.nativeif;

/* JADX INFO: loaded from: classes2.dex */
public class JNITTSPlayer {
    public static JNITTSPlayer sInstance = new JNITTSPlayer();

    private JNITTSPlayer() {
    }

    public native int PlayOver();
}
