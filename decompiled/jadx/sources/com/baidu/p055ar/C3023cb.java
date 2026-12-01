package com.baidu.p055ar;

import android.util.Log;

/* JADX INFO: renamed from: com.baidu.ar.cb */
/* JADX INFO: loaded from: classes.dex */
public class C3023cb {

    /* JADX INFO: renamed from: lV */
    private static int f14477lV;

    public static void clear() {
        Log.e("ResLoadMachine", "machine：reset");
        m13321o(0);
    }

    /* JADX INFO: renamed from: cp */
    public static boolean m13320cp() {
        int i10 = f14477lV;
        boolean z10 = i10 == 2 || i10 == 0;
        if (z10) {
            Log.e("ResLoadMachine", "machine：!!!!!! can query.");
        }
        return z10;
    }

    /* JADX INFO: renamed from: o */
    public static void m13321o(int i10) {
        String str;
        f14477lV = i10;
        if (i10 == 0) {
            str = "machine：init";
        } else if (i10 == 1) {
            str = "machine：query";
        } else if (i10 != 2) {
            return;
        } else {
            str = "machine：engine is load finish!";
        }
        Log.e("ResLoadMachine", str);
    }
}
