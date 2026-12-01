package com.umeng.umzid;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class Spy {
    public static boolean initSuccess = false;

    static {
        try {
            System.loadLibrary("umeng-spy");
            initSuccess = true;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static String getID() {
        if (initSuccess) {
            return getNativeID(Build.VERSION.SDK_INT >= 29);
        }
        return null;
    }

    public static native String getNativeID(boolean z10);

    public static native String getNativeLibraryVersion();

    public static native String getNativeTag(boolean z10, boolean z11, boolean z12);

    public static synchronized String getTag(Context context) {
        boolean zM66094j;
        if (context != null) {
            try {
                zM66094j = C12049d.m66094j(context);
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            zM66094j = false;
        }
        return getNativeTag(zM66094j, context != null ? C12049d.m66093i(context) : false, Build.VERSION.SDK_INT >= 29);
    }

    public static String getVersion() {
        if (initSuccess) {
            return getNativeLibraryVersion();
        }
        return null;
    }
}
