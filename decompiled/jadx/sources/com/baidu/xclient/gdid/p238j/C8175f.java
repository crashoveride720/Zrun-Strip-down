package com.baidu.xclient.gdid.p238j;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.j.f */
/* JADX INFO: loaded from: classes3.dex */
public class C8175f {
    /* JADX INFO: renamed from: a */
    public static void m43274a(Throwable th2) {
        th2.printStackTrace();
    }

    /* JADX INFO: renamed from: b */
    public static String m43275b(Throwable th2) {
        try {
            StringWriter stringWriter = new StringWriter(1024);
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            printWriter.close();
            return stringWriter.toString();
        } catch (Throwable th3) {
            m43274a(th3);
            return "";
        }
    }
}
