package p009a8;

import com.arthenica.ffmpegkit.FFmpegKitConfig;

/* JADX INFO: renamed from: a8.d */
/* JADX INFO: loaded from: classes.dex */
public class C0150d {
    /* JADX INFO: renamed from: a */
    public static void m752a(long j10) {
        FFmpegKitConfig.nativeFFmpegCancel(j10);
    }

    /* JADX INFO: renamed from: b */
    public static C0151e m753b(String[] strArr, InterfaceC0152f interfaceC0152f, InterfaceC0155i interfaceC0155i, InterfaceC0163q interfaceC0163q) {
        C0151e c0151eM754r = C0151e.m754r(strArr, interfaceC0152f, interfaceC0155i, interfaceC0163q);
        FFmpegKitConfig.m10934d(c0151eM754r);
        return c0151eM754r;
    }
}
