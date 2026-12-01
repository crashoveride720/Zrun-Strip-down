package com.artillery.wechat.diagnostics;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2751e {
    /* JADX INFO: renamed from: a */
    public static final byte[] m11897a(InputStream inputStream, int i10) throws IOException {
        inputStream.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        int i11 = 0;
        while (true) {
            int i12 = inputStream.read(bArr, 0, Math.min(1024, (i10 + 1) - i11));
            if (i12 < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            }
            i11 += i12;
            if (i11 > i10) {
                C16412h0.m82600a("内容超过预算");
                return null;
            }
            byteArrayOutputStream.write(bArr, 0, i12);
        }
    }
}
