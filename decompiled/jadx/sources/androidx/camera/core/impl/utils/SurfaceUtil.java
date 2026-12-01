package androidx.camera.core.impl.utils;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceUtil {

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.SurfaceUtil$a */
    public static class C0670a {

        /* JADX INFO: renamed from: a */
        public int f2911a = 0;

        /* JADX INFO: renamed from: b */
        public int f2912b = 0;

        /* JADX INFO: renamed from: c */
        public int f2913c = 0;
    }

    static {
        System.loadLibrary("surface_util_jni");
    }

    /* JADX INFO: renamed from: a */
    public static C0670a m3116a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        C0670a c0670a = new C0670a();
        c0670a.f2911a = iArrNativeGetSurfaceInfo[0];
        c0670a.f2912b = iArrNativeGetSurfaceInfo[1];
        c0670a.f2913c = iArrNativeGetSurfaceInfo[2];
        return c0670a;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}
