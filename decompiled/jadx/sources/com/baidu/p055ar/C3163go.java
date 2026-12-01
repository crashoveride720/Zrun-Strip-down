package com.baidu.p055ar;

import java.io.Closeable;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.baidu.ar.go */
/* JADX INFO: loaded from: classes.dex */
final class C3163go {
    static final Charset US_ASCII = Charset.forName("US-ASCII");
    static final Charset UTF_8 = Charset.forName("UTF-8");

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }
}
