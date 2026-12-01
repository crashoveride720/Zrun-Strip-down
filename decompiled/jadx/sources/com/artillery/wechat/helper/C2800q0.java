package com.artillery.wechat.helper;

import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16284h1;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: com.artillery.wechat.helper.q0 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC14683j
public final class C2800q0 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f13452a;

    /* JADX INFO: renamed from: b */
    public final String f13453b;

    /* JADX INFO: renamed from: c */
    public final String f13454c;

    /* JADX INFO: renamed from: d */
    public final long f13455d;

    /* JADX INFO: renamed from: e */
    public final String f13456e;

    public /* synthetic */ C2800q0(int i10, String str, String str2, String str3, long j10, String str4, C16340s2 c16340s2) {
        if (7 != (i10 & 7)) {
            C16265d2.m82246a(i10, 7, a.f13457a.getDescriptor());
        }
        this.f13452a = str;
        this.f13453b = str2;
        this.f13454c = str3;
        if ((i10 & 8) == 0) {
            this.f13455d = 0L;
        } else {
            this.f13455d = j10;
        }
        if ((i10 & 16) == 0) {
            this.f13456e = null;
        } else {
            this.f13456e = str4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m12403a(C2800q0 c2800q0, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80917F(interfaceC15559f, 0, c2800q0.f13452a);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, c2800q0.f13453b);
        interfaceC15833d.mo80917F(interfaceC15559f, 2, c2800q0.f13454c);
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || c2800q0.f13455d != 0) {
            interfaceC15833d.mo80929l(interfaceC15559f, 3, c2800q0.f13455d);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && c2800q0.f13456e == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 4, C16360x2.f85588a, c2800q0.f13456e);
    }

    /* JADX INFO: renamed from: b */
    public final String m12405b() {
        return this.f13453b;
    }

    /* JADX INFO: renamed from: c */
    public final String m12406c() {
        return this.f13456e;
    }

    /* JADX INFO: renamed from: d */
    public final String m12407d() {
        return this.f13452a;
    }

    /* JADX INFO: renamed from: e */
    public final String m12408e() {
        return this.f13454c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2800q0)) {
            return false;
        }
        C2800q0 c2800q0 = (C2800q0) obj;
        return C15526s.m79938b(this.f13452a, c2800q0.f13452a) && C15526s.m79938b(this.f13453b, c2800q0.f13453b) && C15526s.m79938b(this.f13454c, c2800q0.f13454c) && this.f13455d == c2800q0.f13455d && C15526s.m79938b(this.f13456e, c2800q0.f13456e);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f13452a.hashCode() * 31) + this.f13453b.hashCode()) * 31) + this.f13454c.hashCode()) * 31) + Long.hashCode(this.f13455d)) * 31;
        String str = this.f13456e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "QueryDeviceCacheEntry(mac=" + this.f13452a + ", channel=" + this.f13453b + ", resultJson=" + this.f13454c + ", cachedAtMillis=" + this.f13455d + ", environment=" + this.f13456e + ")";
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.q0$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2800q0> serializer() {
            return a.f13457a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2800q0(String str, String str2, String str3, long j10, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f13452a = str;
        this.f13453b = str2;
        this.f13454c = str3;
        this.f13455d = j10;
        this.f13456e = str4;
    }

    /* JADX INFO: renamed from: a */
    public final long m12404a() {
        return this.f13455d;
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.q0$a */
    public /* synthetic */ class a implements InterfaceC16308m0 {

        /* JADX INFO: renamed from: a */
        public static final a f13457a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f13457a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.helper.QueryDeviceCacheEntry", aVar, 5);
            c16285h2.m82291n("mac", false);
            c16285h2.m82291n("channel", false);
            c16285h2.m82291n("resultJson", false);
            c16285h2.m82291n("cachedAtMillis", true);
            c16285h2.m82291n("environment", true);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2800q0 deserialize(InterfaceC15834e interfaceC15834e) {
            int i10;
            String str;
            String str2;
            String str3;
            String str4;
            long j10;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            String strMo80888H = null;
            if (interfaceC15832cMo80893c.mo80902o()) {
                String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                long jMo80896h = interfaceC15832cMo80893c.mo80896h(interfaceC15559f, 3);
                str = strMo80888H2;
                str4 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 4, C16360x2.f85588a, null);
                i10 = 31;
                str3 = strMo80888H4;
                str2 = strMo80888H3;
                j10 = jMo80896h;
            } else {
                boolean z10 = true;
                int i11 = 0;
                String str5 = null;
                long jMo80896h2 = 0;
                String strMo80888H5 = null;
                String strMo80888H6 = null;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    if (iMo80945g == -1) {
                        z10 = false;
                    } else if (iMo80945g == 0) {
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        i11 |= 1;
                    } else if (iMo80945g == 1) {
                        strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        i11 |= 2;
                    } else if (iMo80945g == 2) {
                        strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                        i11 |= 4;
                    } else if (iMo80945g == 3) {
                        jMo80896h2 = interfaceC15832cMo80893c.mo80896h(interfaceC15559f, 3);
                        i11 |= 8;
                    } else {
                        if (iMo80945g != 4) {
                            C14528d0.m75867a(iMo80945g);
                            return null;
                        }
                        str5 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 4, C16360x2.f85588a, str5);
                        i11 |= 16;
                    }
                }
                i10 = i11;
                str = strMo80888H;
                str2 = strMo80888H5;
                str3 = strMo80888H6;
                str4 = str5;
                j10 = jMo80896h2;
            }
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2800q0(i10, str, str2, str3, j10, str4, null);
        }

        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b[] childSerializers() {
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, C16284h1.f85469a, C15114a.m78173t(c16360x2)};
        }

        @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
        public final InterfaceC15559f getDescriptor() {
            return descriptor;
        }

        @Override // mp.InterfaceC16308m0
        public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2800q0 c2800q0) {
            interfaceC15835f.getClass();
            c2800q0.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2800q0.m12403a(c2800q0, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }
    }
}
