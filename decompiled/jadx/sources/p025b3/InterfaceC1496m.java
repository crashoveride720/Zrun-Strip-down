package p025b3;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import p692w2.InterfaceC19648b;

/* JADX INFO: renamed from: b3.m */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1496m {

    /* JADX INFO: renamed from: b3.m$a */
    public static class a extends IOException {

        /* JADX INFO: renamed from: a */
        public final int f6957a;

        public a(Throwable th2, int i10) {
            super(th2);
            this.f6957a = i10;
        }
    }

    /* JADX INFO: renamed from: f */
    static void m7948f(InterfaceC1496m interfaceC1496m, InterfaceC1496m interfaceC1496m2) {
        if (interfaceC1496m == interfaceC1496m2) {
            return;
        }
        if (interfaceC1496m2 != null) {
            interfaceC1496m2.mo7858h(null);
        }
        if (interfaceC1496m != null) {
            interfaceC1496m.mo7857g(null);
        }
    }

    /* JADX INFO: renamed from: a */
    UUID mo7852a();

    /* JADX INFO: renamed from: b */
    default boolean mo7853b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    InterfaceC19648b mo7854c();

    /* JADX INFO: renamed from: d */
    Map<String, String> mo7855d();

    /* JADX INFO: renamed from: e */
    boolean mo7856e(String str);

    /* JADX INFO: renamed from: g */
    void mo7857g(InterfaceC1507t.a aVar);

    a getError();

    int getState();

    /* JADX INFO: renamed from: h */
    void mo7858h(InterfaceC1507t.a aVar);
}
