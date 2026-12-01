package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import android.util.Log;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7740a {

    /* JADX INFO: renamed from: a */
    private static int f37516a = 5;

    /* JADX INFO: renamed from: a */
    public static String m41415a() {
        StackTraceElement stackTraceElement = new Exception().getStackTrace()[2];
        StringBuffer stringBuffer = new StringBuffer("[");
        stringBuffer.append(stackTraceElement.getFileName());
        stringBuffer.append(" | ");
        stringBuffer.append(stackTraceElement.getLineNumber());
        stringBuffer.append(" | ");
        stringBuffer.append(stackTraceElement.getMethodName());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m41416a(String str) {
        if (f37516a > 3) {
            return;
        }
        Log.d("ARLOG", m41415a() + " " + str);
    }
}
