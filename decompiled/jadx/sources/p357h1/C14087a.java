package p357h1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.nio.CharBuffer;

/* JADX INFO: renamed from: h1.a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"LogConditional"})
public class C14087a {
    /* JADX INFO: renamed from: a */
    public static String m74074a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + SystemInfoUtil.COLON + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    /* JADX INFO: renamed from: b */
    public static String m74075b() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + SystemInfoUtil.COLON + stackTraceElement.getLineNumber() + ")";
    }

    /* JADX INFO: renamed from: c */
    public static String m74076c(Context context, int i10) {
        if (i10 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i10);
        } catch (Exception unused) {
            return "?" + i10;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m74077d(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m74078e(MotionLayout motionLayout, int i10) {
        return m74079f(motionLayout, i10, -1);
    }

    /* JADX INFO: renamed from: f */
    public static String m74079f(MotionLayout motionLayout, int i10, int i11) {
        int length;
        if (i10 == -1) {
            return "UNDEFINED";
        }
        String resourceEntryName = motionLayout.getContext().getResources().getResourceEntryName(i10);
        if (i11 == -1) {
            return resourceEntryName;
        }
        if (resourceEntryName.length() > i11) {
            resourceEntryName = resourceEntryName.replaceAll("([^_])[aeiou]+", "$1");
        }
        if (resourceEntryName.length() <= i11 || (length = resourceEntryName.replaceAll("[^_]", "").length()) <= 0) {
            return resourceEntryName;
        }
        return resourceEntryName.replaceAll(CharBuffer.allocate((resourceEntryName.length() - i11) / length).toString().replace((char) 0, '.') + JNISearchConst.LAYER_ID_DIVIDER, JNISearchConst.LAYER_ID_DIVIDER);
    }

    /* JADX INFO: renamed from: g */
    public static void m74080g(String str, String str2, int i10) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(i10, stackTrace.length - 1);
        String strConcat = " ";
        for (int i11 = 1; i11 <= iMin; i11++) {
            StackTraceElement stackTraceElement = stackTrace[i11];
            String str3 = ".(" + stackTrace[i11].getFileName() + SystemInfoUtil.COLON + stackTrace[i11].getLineNumber() + ") " + stackTrace[i11].getMethodName();
            strConcat = strConcat.concat(" ");
            Log.v(str, str2 + strConcat + str3 + strConcat);
        }
    }
}
