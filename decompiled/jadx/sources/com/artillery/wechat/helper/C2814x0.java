package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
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

/* JADX INFO: renamed from: com.artillery.wechat.helper.x0 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC14683j
public final class C2814x0 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f13513a;

    /* JADX INFO: renamed from: b */
    public final String f13514b;

    /* JADX INFO: renamed from: c */
    public final String f13515c;

    public /* synthetic */ C2814x0(int i10, String str, String str2, String str3, C16340s2 c16340s2) {
        if (7 != (i10 & 7)) {
            C16265d2.m82246a(i10, 7, a.f13516a.getDescriptor());
        }
        this.f13513a = str;
        this.f13514b = str2;
        this.f13515c = str3;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m12511a(C2814x0 c2814x0, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80917F(interfaceC15559f, 0, c2814x0.f13513a);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, c2814x0.f13514b);
        interfaceC15833d.mo80917F(interfaceC15559f, 2, c2814x0.f13515c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2814x0)) {
            return false;
        }
        C2814x0 c2814x0 = (C2814x0) obj;
        return C15526s.m79938b(this.f13513a, c2814x0.f13513a) && C15526s.m79938b(this.f13514b, c2814x0.f13514b) && C15526s.m79938b(this.f13515c, c2814x0.f13515c);
    }

    public int hashCode() {
        return (((this.f13513a.hashCode() * 31) + this.f13514b.hashCode()) * 31) + this.f13515c.hashCode();
    }

    public String toString() {
        return "VoiceMessageDownloadRequest(MsgId=" + this.f13513a + ", Wxid=" + this.f13514b + ", Xml=" + this.f13515c + ")";
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.x0$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2814x0> serializer() {
            return a.f13516a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m12512a() {
        return this.f13513a;
    }

    public C2814x0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f13513a = str;
        this.f13514b = str2;
        this.f13515c = str3;
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.x0$a */
    public /* synthetic */ class a implements InterfaceC16308m0 {

        /* JADX INFO: renamed from: a */
        public static final a f13516a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f13516a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.helper.VoiceMessageDownloadRequest", aVar, 3);
            c16285h2.m82291n("MsgId", false);
            c16285h2.m82291n("Wxid", false);
            c16285h2.m82291n("Xml", false);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2814x0 deserialize(InterfaceC15834e interfaceC15834e) {
            String strMo80888H;
            String strMo80888H2;
            String str;
            int i10;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            if (interfaceC15832cMo80893c.mo80902o()) {
                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                str = strMo80888H3;
                i10 = 7;
            } else {
                strMo80888H = null;
                String strMo80888H4 = null;
                String strMo80888H5 = null;
                boolean z10 = true;
                int i11 = 0;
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
                    } else {
                        if (iMo80945g != 2) {
                            C14528d0.m75867a(iMo80945g);
                            return null;
                        }
                        strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                        i11 |= 4;
                    }
                }
                strMo80888H2 = strMo80888H4;
                str = strMo80888H5;
                i10 = i11;
            }
            String str2 = strMo80888H;
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2814x0(i10, str2, str, strMo80888H2, null);
        }

        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b[] childSerializers() {
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2};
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
        public final void serialize(InterfaceC15835f interfaceC15835f, C2814x0 c2814x0) {
            interfaceC15835f.getClass();
            c2814x0.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2814x0.m12511a(c2814x0, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }
    }
}
