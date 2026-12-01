package com.efs.sdk.net.p246a.p247a;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.efs.sdk.net.a.a.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C8480i {
    /* JADX INFO: renamed from: a */
    public static void m44781a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }
}
