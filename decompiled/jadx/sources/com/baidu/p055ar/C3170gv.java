package com.baidu.p055ar;

import com.baidu.p055ar.recg.ImgRecognitionClient;
import com.baidu.p055ar.recg.RecognitionResult;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.gv */
/* JADX INFO: loaded from: classes.dex */
public class C3170gv {

    /* JADX INFO: renamed from: vy */
    private static C3170gv f15049vy;

    /* JADX INFO: renamed from: mh */
    private boolean f15050mh = false;

    /* JADX INFO: renamed from: vz */
    private ImgRecognitionClient f15051vz = new ImgRecognitionClient();

    private C3170gv() {
    }

    /* JADX INFO: renamed from: eQ */
    public static synchronized C3170gv m13902eQ() {
        try {
            if (f15049vy == null) {
                f15049vy = new C3170gv();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15049vy;
    }

    /* JADX INFO: renamed from: a */
    public RecognitionResult m13903a(ByteBuffer byteBuffer, int i10, int i11) {
        String str;
        if (this.f15051vz == null) {
            return null;
        }
        RecognitionResult recognitionResultRecogniseImageByteBuffer = ImgRecognitionClient.recogniseImageByteBuffer(byteBuffer, i10, i11);
        int i12 = recognitionResultRecogniseImageByteBuffer.errCode;
        if (i12 != 1) {
            if (i12 == 0) {
                str = "model process fail!";
            }
            this.f15050mh = false;
            return recognitionResultRecogniseImageByteBuffer;
        }
        str = "model process success! process score = " + recognitionResultRecogniseImageByteBuffer.score + " process time = " + recognitionResultRecogniseImageByteBuffer.time;
        C3264kf.m14459c("AlgoRecg", str);
        this.f15050mh = false;
        return recognitionResultRecogniseImageByteBuffer;
    }

    public boolean init(String[] strArr) {
        if (this.f15051vz == null || strArr == null) {
            return false;
        }
        return ImgRecognitionClient.init(strArr);
    }

    public boolean release() {
        if (this.f15051vz != null && !this.f15050mh) {
            this.f15050mh = ImgRecognitionClient.release();
        }
        this.f15051vz = null;
        f15049vy = null;
        return this.f15050mh;
    }
}
