package com.baidu.p055ar.recognition;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class RecognitionCall {
    static RecognitionAssembleCallback callback;

    public static void setCallback(RecognitionAssembleCallback recognitionAssembleCallback) {
        callback = recognitionAssembleCallback;
    }

    public static int setProtobufBufStrs(byte[] bArr) {
        RecognitionAssembleCallback recognitionAssembleCallback = callback;
        if (recognitionAssembleCallback == null) {
            return 1;
        }
        recognitionAssembleCallback.onAssembleResult(bArr);
        return 1;
    }

    public static void transParseResult(int i10, String str, String str2, String str3) {
        Log.e("art", "arkey = " + str2 + "arType = " + str3);
        RecognitionAssembleCallback recognitionAssembleCallback = callback;
        if (recognitionAssembleCallback != null) {
            recognitionAssembleCallback.onProtobufParseResult(i10, str, str2, str3);
        }
    }
}
