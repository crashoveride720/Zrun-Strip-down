package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.p057b.C3582i;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;
import p687vo.C19605c;
import p739xn.C20238t;
import p765yn.C20795m0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ax */
/* JADX INFO: loaded from: classes3.dex */
public final class C8371ax {

    /* JADX INFO: renamed from: d */
    public static final a f40623d = new a(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: f */
    private static final Map<String, EnumC8379bd> f40624f;

    /* JADX INFO: renamed from: a */
    final int f40625a;

    /* JADX INFO: renamed from: b */
    public final EnumC8379bd f40626b;

    /* JADX INFO: renamed from: c */
    public final int f40627c;

    /* JADX INFO: renamed from: e */
    private final long f40628e;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC8379bd[] enumC8379bdArrValues = EnumC8379bd.values();
        ArrayList arrayList = new ArrayList(enumC8379bdArrValues.length);
        for (EnumC8379bd enumC8379bd : enumC8379bdArrValues) {
            arrayList.add(C20238t.m95628a(enumC8379bd.f40763e, enumC8379bd));
        }
        f40624f = C20795m0.m97653s(arrayList);
    }

    public C8371ax(long j10, EnumC8379bd enumC8379bd, int i10) {
        enumC8379bd.getClass();
        this.f40628e = j10;
        this.f40626b = enumC8379bd;
        this.f40627c = i10;
        String str = enumC8379bd.f40763e;
        Charset charset = C19605c.f98122b;
        if (str == null) {
            C3582i.m15514a("null cannot be cast to non-null type java.lang.String");
            throw null;
        }
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        this.f40625a = bytes.length + 13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8371ax)) {
            return false;
        }
        C8371ax c8371ax = (C8371ax) obj;
        return this.f40628e == c8371ax.f40628e && C15526s.m79938b(this.f40626b, c8371ax.f40626b) && this.f40627c == c8371ax.f40627c;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f40628e) * 31;
        EnumC8379bd enumC8379bd = this.f40626b;
        return ((iHashCode + (enumC8379bd != null ? enumC8379bd.hashCode() : 0)) * 31) + Integer.hashCode(this.f40627c);
    }

    public String toString() {
        return "HprofHeader(heapDumpTimestamp=" + this.f40628e + ", version=" + this.f40626b + ", identifierByteSize=" + this.f40627c + ")";
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ax$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C8371ax m44309a(InterfaceC8445n interfaceC8445n) throws IOException {
            interfaceC8445n.getClass();
            if (interfaceC8445n.mo44670b()) {
                C16412h0.m82600a("Source has no available bytes");
                return null;
            }
            String strMo44664a = interfaceC8445n.mo44664a(interfaceC8445n.mo44661a((byte) 0));
            EnumC8379bd enumC8379bd = (EnumC8379bd) C8371ax.f40624f.get(strMo44664a);
            if (enumC8379bd != null) {
                interfaceC8445n.mo44673c(1L);
                return new C8371ax(interfaceC8445n.mo44676f(), enumC8379bd, interfaceC8445n.mo44675e());
            }
            throw new IllegalStateException(("Unsupported Hprof version [" + strMo44664a + "] not in supported list " + C8371ax.f40624f.keySet()).toString());
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    public C8371ax() {
        this(0L, null, 0, 7);
    }

    public /* synthetic */ C8371ax(long j10, EnumC8379bd enumC8379bd, int i10, int i11) {
        this((i11 & 1) != 0 ? System.currentTimeMillis() : j10, (i11 & 2) != 0 ? EnumC8379bd.ANDROID : enumC8379bd, (i11 & 4) != 0 ? 4 : i10);
    }
}
