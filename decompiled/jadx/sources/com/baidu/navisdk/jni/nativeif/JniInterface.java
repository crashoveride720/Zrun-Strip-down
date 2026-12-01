package com.baidu.navisdk.jni.nativeif;

/* JADX INFO: loaded from: classes2.dex */
public class JniInterface {
    private final long jniEngineAddr;

    public JniInterface(long j10) {
        this.jniEngineAddr = j10;
    }

    public final long getJniEngineAddr() {
        return this.jniEngineAddr;
    }
}
