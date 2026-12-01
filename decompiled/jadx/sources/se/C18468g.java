package se;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.internal.C8690k;

/* JADX INFO: renamed from: se.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C18468g {

    /* JADX INFO: renamed from: a */
    public static final String[] f94162a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* JADX INFO: renamed from: a */
    public static boolean m89635a(Context context, Throwable th2) {
        try {
            C8690k.m45797i(context);
            C8690k.m45797i(th2);
            return false;
        } catch (Exception e10) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e10);
            return false;
        }
    }
}
