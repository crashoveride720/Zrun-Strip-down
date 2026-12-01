package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.tts.i4 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8040i4 {

    /* JADX INFO: renamed from: a */
    public URI f38898a = null;

    /* JADX INFO: renamed from: a */
    public abstract void mo42851a(int i10, Map<String, List<String>> map, String str, byte[] bArr);

    /* JADX INFO: renamed from: a */
    public abstract void mo42852a(int i10, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2);

    /* JADX INFO: renamed from: a */
    public void mo42943a(C8005d4 c8005d4) {
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        LoggerProxy.m42870d("TtsResponseHandler", "response: " + c8005d4.f38688d);
        int i10 = c8005d4.f38688d;
        Map<String, List<String>> map = c8005d4.f38687c;
        String str = c8005d4.f38689e;
        try {
            InputStream inputStream = c8005d4.f38686b;
            if (inputStream == null) {
                throw new IllegalStateException("response getInputstream is null");
            }
            if (i10 != 200) {
                LoggerProxy.m42870d("TtsResponseHandler", "request fail statusCode: " + i10);
                mo42852a(i10, map, c8005d4.f38689e, null, null);
                return;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = bufferedInputStream.read(bArr);
                if (i11 == -1) {
                    bufferedInputStream.close();
                    mo42851a(i10, map, str, byteArrayOutputStream.toByteArray());
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException e10) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            e10.printStackTrace();
            mo42852a(i10, c8005d4.f38687c, c8005d4.f38689e, null, e10);
        }
    }
}
