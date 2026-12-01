package com.google.android.gms.internal.ads;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class e54 {

    /* JADX INFO: renamed from: a */
    public final String f46771a;

    public e54(String str) {
        int iMyUid = Process.myUid();
        int iMyPid = Process.myPid();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMyUid).length() + 15 + String.valueOf(iMyPid).length() + 2);
        sb2.append("UID: [");
        sb2.append(iMyUid);
        sb2.append("]  PID: [");
        sb2.append(iMyPid);
        sb2.append("] ");
        this.f46771a = sb2.toString().concat(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m48557e(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e10) {
                Log.e("PlayCore", "Unable to format ".concat(String.valueOf(str2)), e10);
                String strJoin = TextUtils.join(", ", objArr);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(strJoin).length() + 1);
                sb2.append(str2);
                sb2.append(" [");
                sb2.append(strJoin);
                sb2.append("]");
                str2 = sb2.toString();
            }
        }
        StringBuilder sb3 = new StringBuilder(str.length() + 3 + String.valueOf(str2).length());
        sb3.append(str);
        sb3.append(" : ");
        sb3.append(str2);
        return sb3.toString();
    }

    /* JADX INFO: renamed from: a */
    public final int m48558a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m48557e(this.f46771a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m48559b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m48557e(this.f46771a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m48560c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m48557e(this.f46771a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m48561d(Throwable th2, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m48557e(this.f46771a, str, objArr), th2);
        }
        return 0;
    }
}
