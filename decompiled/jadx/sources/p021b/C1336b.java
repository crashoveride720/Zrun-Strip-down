package p021b;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;

/* JADX INFO: renamed from: b.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1336b {

    /* JADX INFO: renamed from: a */
    public static final String f6239a = "_COROUTINE";

    /* JADX INFO: renamed from: b */
    public static final StackTraceElement m7167b(Throwable th2, String str) {
        StackTraceElement stackTraceElement = th2.getStackTrace()[0];
        return new StackTraceElement(f6239a + '.' + str, JNISearchConst.LAYER_ID_DIVIDER, stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }
}
