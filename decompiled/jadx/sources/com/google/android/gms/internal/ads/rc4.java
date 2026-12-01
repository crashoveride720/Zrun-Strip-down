package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C2923a0;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class rc4 {
    /* JADX INFO: renamed from: a */
    public static void m55092a(byte[] bArr, File file) throws IOException {
        OutputStream outputStreamMo51772a = new qc4(file, new pc4[0], null).mo51772a();
        try {
            outputStreamMo51772a.write(bArr);
            outputStreamMo51772a.close();
        } catch (Throwable th2) {
            try {
                outputStreamMo51772a.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m55093b(File file) throws IOException {
        file.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        C2923a0.m12816a("Unable to create parent directories of ".concat(file.toString()));
    }
}
