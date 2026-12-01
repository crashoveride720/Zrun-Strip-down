package com.baidu.navisdk.asr;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4337d {

    /* JADX INFO: renamed from: a */
    private static a f21281a;

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo19196a(String str);

        /* JADX INFO: renamed from: a */
        boolean mo19197a();

        void stopTTS();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m19193a() {
        a aVar = f21281a;
        if (aVar != null) {
            return aVar.mo19197a();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static void m19194b() {
        f21281a = null;
    }

    /* JADX INFO: renamed from: c */
    public static void m19195c() {
        a aVar = f21281a;
        if (aVar != null) {
            aVar.stopTTS();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m19191a(a aVar) {
        f21281a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m19192a(String str) {
        a aVar = f21281a;
        if (aVar != null) {
            aVar.mo19196a(str);
        }
    }
}
