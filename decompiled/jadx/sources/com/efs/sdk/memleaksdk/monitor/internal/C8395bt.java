package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Closeable;
import java.io.IOException;
import no.InterfaceC16567l;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bt */
/* JADX INFO: loaded from: classes3.dex */
public final class C8395bt implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final a f40858a = new a(0);

    /* JADX INFO: renamed from: b */
    private final C8443l f40859b;

    /* JADX INFO: renamed from: c */
    private final C8377bb f40860c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC8396bu f40861d;

    private C8395bt(InterfaceC8396bu interfaceC8396bu, C8371ax c8371ax) {
        this.f40861d = interfaceC8396bu;
        C8443l c8443l = new C8443l();
        this.f40859b = c8443l;
        this.f40860c = new C8377bb(c8371ax, c8443l);
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m44423a(long j10, long j11, InterfaceC16567l<? super C8377bb, ? extends T> interfaceC16567l) throws IOException {
        interfaceC16567l.getClass();
        if (j11 <= 0) {
            C8347a0.m44115a("recordSize ", j11, " must be > 0");
            return null;
        }
        long j12 = j10;
        long j13 = j11;
        while (j13 > 0) {
            long jMo44224a = this.f40861d.mo44224a(this.f40859b, j12, j13);
            if (jMo44224a <= 0) {
                throw new IllegalStateException(("Requested " + j13 + " bytes after reading " + (j12 - j10) + ", got 0 bytes instead.").toString());
            }
            j12 += jMo44224a;
            j13 -= jMo44224a;
        }
        T tInvoke = interfaceC16567l.invoke(this.f40860c);
        if (this.f40859b.m44660a() == 0) {
            return tInvoke;
        }
        throw new IllegalStateException(("Buffer not fully consumed: " + this.f40859b.m44660a() + " bytes left").toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f40861d.close();
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bt$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C8395bt m44424a(InterfaceC8397bv interfaceC8397bv, C8371ax c8371ax) {
            interfaceC8397bv.getClass();
            c8371ax.getClass();
            return new C8395bt(interfaceC8397bv.mo44223b(), c8371ax, (byte) 0);
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    public /* synthetic */ C8395bt(InterfaceC8396bu interfaceC8396bu, C8371ax c8371ax, byte b10) {
        this(interfaceC8396bu, c8371ax);
    }
}
