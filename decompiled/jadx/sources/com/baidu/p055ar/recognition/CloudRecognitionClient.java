package com.baidu.p055ar.recognition;

import com.baidu.p055ar.C3135fn;

/* JADX INFO: loaded from: classes.dex */
public class CloudRecognitionClient {
    boolean run = false;

    static {
        C3135fn.require("dumixar");
    }

    private native int nativeGetVersion();

    private native int nativeTrackFrame(RequestRecognitionMode requestRecognitionMode);

    private native int nativeVpsServerReceiver(byte[] bArr);

    public int getCurrentVersion() {
        return nativeGetVersion();
    }

    public int onServerReceiver(byte[] bArr) {
        return nativeVpsServerReceiver(bArr);
    }

    public int recognition(RequestRecognitionMode requestRecognitionMode) {
        if (this.run) {
            return -1;
        }
        this.run = true;
        int iNativeTrackFrame = nativeTrackFrame(requestRecognitionMode);
        this.run = false;
        return iNativeTrackFrame;
    }
}
