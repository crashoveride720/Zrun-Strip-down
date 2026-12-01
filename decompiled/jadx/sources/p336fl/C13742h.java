package p336fl;

import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16287i;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: fl.h */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C13742h {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final int f76605a;

    /* JADX INFO: renamed from: b */
    public final boolean f76606b;

    /* JADX INFO: renamed from: c */
    public final String f76607c;

    /* JADX INFO: renamed from: d */
    public final String f76608d;

    /* JADX INFO: renamed from: fl.h$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C13742h> {

        /* JADX INFO: renamed from: a */
        public static final a f76609a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f76609a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.core.ai.service.impl.CtTranslateItem", aVar, 4);
            c16285h2.m82291n("code", true);
            c16285h2.m82291n("success", true);
            c16285h2.m82291n("data", true);
            c16285h2.m82291n("message", true);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C13742h deserialize(InterfaceC15834e interfaceC15834e) {
            int iMo80894e;
            boolean z10;
            int i10;
            String str;
            String str2;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            if (interfaceC15832cMo80893c.mo80902o()) {
                iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 0);
                boolean zMo80912z = interfaceC15832cMo80893c.mo80912z(interfaceC15559f, 1);
                String strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                str2 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16360x2.f85588a, null);
                str = strMo80888H;
                z10 = zMo80912z;
                i10 = 15;
            } else {
                boolean z11 = true;
                iMo80894e = 0;
                int i11 = 0;
                String strMo80888H2 = null;
                String str3 = null;
                boolean zMo80912z2 = false;
                while (z11) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    if (iMo80945g == -1) {
                        z11 = false;
                    } else if (iMo80945g == 0) {
                        iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 0);
                        i11 |= 1;
                    } else if (iMo80945g == 1) {
                        zMo80912z2 = interfaceC15832cMo80893c.mo80912z(interfaceC15559f, 1);
                        i11 |= 2;
                    } else if (iMo80945g == 2) {
                        strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                        i11 |= 4;
                    } else {
                        if (iMo80945g != 3) {
                            C14528d0.m75867a(iMo80945g);
                            return null;
                        }
                        str3 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16360x2.f85588a, str3);
                        i11 |= 8;
                    }
                }
                z10 = zMo80912z2;
                i10 = i11;
                str = strMo80888H2;
                str2 = str3;
            }
            int i12 = iMo80894e;
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C13742h(i10, i12, z10, str, str2, (C16340s2) null);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C13742h c13742h) {
            interfaceC15835f.getClass();
            c13742h.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C13742h.m73150b(c13742h, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{C16354w0.f85579a, C16287i.f85485a, c16360x2, C15114a.m78173t(c16360x2)};
        }

        @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
        public final InterfaceC15559f getDescriptor() {
            return descriptor;
        }

        @Override // mp.InterfaceC16308m0
        public InterfaceC14675b<?>[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }
    }

    public /* synthetic */ C13742h(int i10, int i11, boolean z10, String str, String str2, C16340s2 c16340s2) {
        this.f76605a = (i10 & 1) == 0 ? -1 : i11;
        if ((i10 & 2) == 0) {
            this.f76606b = false;
        } else {
            this.f76606b = z10;
        }
        if ((i10 & 4) == 0) {
            this.f76607c = "";
        } else {
            this.f76607c = str;
        }
        if ((i10 & 8) == 0) {
            this.f76608d = null;
        } else {
            this.f76608d = str2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m73150b(C13742h c13742h, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || c13742h.f76605a != -1) {
            interfaceC15833d.mo80932o(interfaceC15559f, 0, c13742h.f76605a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || c13742h.f76606b) {
            interfaceC15833d.mo80915C(interfaceC15559f, 1, c13742h.f76606b);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(c13742h.f76607c, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, c13742h.f76607c);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && c13742h.f76608d == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, c13742h.f76608d);
    }

    /* JADX INFO: renamed from: a */
    public final String m73151a() {
        return this.f76607c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13742h)) {
            return false;
        }
        C13742h c13742h = (C13742h) obj;
        return this.f76605a == c13742h.f76605a && this.f76606b == c13742h.f76606b && C15526s.m79938b(this.f76607c, c13742h.f76607c) && C15526s.m79938b(this.f76608d, c13742h.f76608d);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f76605a) * 31) + Boolean.hashCode(this.f76606b)) * 31) + this.f76607c.hashCode()) * 31;
        String str = this.f76608d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CtTranslateItem(code=" + this.f76605a + ", success=" + this.f76606b + ", data=" + this.f76607c + ", message=" + this.f76608d + ")";
    }

    /* JADX INFO: renamed from: fl.h$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C13742h> serializer() {
            return a.f76609a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C13742h() {
        this(0, false, (String) null, (String) null, 15, (C15509j) null);
    }

    public C13742h(int i10, boolean z10, String str, String str2) {
        str.getClass();
        this.f76605a = i10;
        this.f76606b = z10;
        this.f76607c = str;
        this.f76608d = str2;
    }

    public /* synthetic */ C13742h(int i10, boolean z10, String str, String str2, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? -1 : i10, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? null : str2);
    }
}
