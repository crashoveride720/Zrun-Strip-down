package com.google.android.exoplayer2.drm;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import p701wb.InterfaceC19687b;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.d */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8538d {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.d$a */
    public static class a extends IOException {

        /* JADX INFO: renamed from: a */
        public final int f41842a;

        public a(Throwable th2, int i10) {
            super(th2);
            this.f41842a = i10;
        }
    }

    /* JADX INFO: renamed from: h */
    static void m45157h(InterfaceC8538d interfaceC8538d, InterfaceC8538d interfaceC8538d2) {
        if (interfaceC8538d == interfaceC8538d2) {
            return;
        }
        if (interfaceC8538d2 != null) {
            interfaceC8538d2.mo45088f(null);
        }
        if (interfaceC8538d != null) {
            interfaceC8538d.mo45089g(null);
        }
    }

    /* JADX INFO: renamed from: a */
    UUID mo45083a();

    /* JADX INFO: renamed from: b */
    default boolean mo45084b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    InterfaceC19687b mo45085c();

    /* JADX INFO: renamed from: d */
    Map<String, String> mo45086d();

    /* JADX INFO: renamed from: e */
    boolean mo45087e(String str);

    /* JADX INFO: renamed from: f */
    void mo45088f(InterfaceC8539e.a aVar);

    /* JADX INFO: renamed from: g */
    void mo45089g(InterfaceC8539e.a aVar);

    a getError();

    int getState();
}
