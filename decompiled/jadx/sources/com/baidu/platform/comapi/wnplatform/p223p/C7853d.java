package com.baidu.platform.comapi.wnplatform.p223p;

import android.content.Context;
import android.os.Handler;
import java.io.BufferedReader;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7853d {

    /* JADX INFO: renamed from: a */
    private static Handler f38246a = new Handler();

    /* JADX INFO: renamed from: b */
    private static int f38247b = 0;

    /* JADX INFO: renamed from: c */
    private static int f38248c = 0;

    /* JADX INFO: renamed from: d */
    private static BufferedReader f38249d = null;

    /* JADX INFO: renamed from: a */
    public static void m42311a(Context context) {
        try {
            f38247b = 0;
            f38248c = 0;
            BufferedReader bufferedReader = f38249d;
            if (bufferedReader != null) {
                bufferedReader.close();
                f38249d = null;
            }
        } catch (Exception unused) {
        }
    }
}
