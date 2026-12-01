package cm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import org.bouncycastle.i18n.TextBundle;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: cm.j1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2268j1 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f10175a;

    /* JADX INFO: renamed from: b */
    public final int f10176b;

    /* JADX INFO: renamed from: c */
    public final int f10177c;

    /* JADX INFO: renamed from: d */
    public final c f10178d;

    public /* synthetic */ C2268j1(int i10, String str, int i11, int i12, c cVar, C16340s2 c16340s2) {
        this.f10175a = (i10 & 1) == 0 ? "" : str;
        if ((i10 & 2) == 0) {
            this.f10176b = 0;
        } else {
            this.f10176b = i11;
        }
        if ((i10 & 4) == 0) {
            this.f10177c = 0;
        } else {
            this.f10177c = i12;
        }
        if ((i10 & 8) == 0) {
            this.f10178d = new c((String) null, (String) null, (String) null, (String) null, (String) null, 31, (C15509j) null);
        } else {
            this.f10178d = cVar;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m9473c(C2268j1 c2268j1, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2268j1.f10175a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2268j1.f10175a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || c2268j1.f10176b != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 1, c2268j1.f10176b);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || c2268j1.f10177c != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 2, c2268j1.f10177c);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3)) {
            if (C15526s.m79938b(c2268j1.f10178d, new c((String) null, (String) null, (String) null, (String) null, (String) null, 31, (C15509j) null))) {
                return;
            }
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 3, c.a.f10185a, c2268j1.f10178d);
    }

    /* JADX INFO: renamed from: a */
    public final c m9474a() {
        return this.f10178d;
    }

    /* JADX INFO: renamed from: b */
    public final String m9475b() {
        return this.f10175a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2268j1)) {
            return false;
        }
        C2268j1 c2268j1 = (C2268j1) obj;
        return C15526s.m79938b(this.f10175a, c2268j1.f10175a) && this.f10176b == c2268j1.f10176b && this.f10177c == c2268j1.f10177c && C15526s.m79938b(this.f10178d, c2268j1.f10178d);
    }

    public int hashCode() {
        return (((((this.f10175a.hashCode() * 31) + Integer.hashCode(this.f10176b)) * 31) + Integer.hashCode(this.f10177c)) * 31) + this.f10178d.hashCode();
    }

    public String toString() {
        return "TranslateResultModel(message=" + this.f10175a + ", status=" + this.f10176b + ", code=" + this.f10177c + ", data=" + this.f10178d + ")";
    }

    /* JADX INFO: renamed from: cm.j1$c */
    @InterfaceC14683j
    public static final class c {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: a */
        public final String f10180a;

        /* JADX INFO: renamed from: b */
        public final String f10181b;

        /* JADX INFO: renamed from: c */
        public final String f10182c;

        /* JADX INFO: renamed from: d */
        public final String f10183d;

        /* JADX INFO: renamed from: e */
        public final String f10184e;

        /* JADX INFO: renamed from: cm.j1$c$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<c> {

            /* JADX INFO: renamed from: a */
            public static final a f10185a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f10185a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.TranslateResultModel.Data", aVar, 5);
                c16285h2.m82291n("from", true);
                c16285h2.m82291n("to", true);
                c16285h2.m82291n(TextBundle.TEXT_ENTRY, true);
                c16285h2.m82291n("dst", true);
                c16285h2.m82291n("src", true);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c deserialize(InterfaceC15834e interfaceC15834e) {
                String strMo80888H;
                String strMo80888H2;
                String strMo80888H3;
                String str;
                String str2;
                int i10;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                if (interfaceC15832cMo80893c.mo80902o()) {
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    String strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                    strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                    strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                    str = strMo80888H5;
                    str2 = strMo80888H4;
                    i10 = 31;
                } else {
                    strMo80888H = null;
                    String strMo80888H6 = null;
                    String strMo80888H7 = null;
                    String strMo80888H8 = null;
                    String strMo80888H9 = null;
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
                            strMo80888H9 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                            i11 |= 2;
                        } else if (iMo80945g == 2) {
                            strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                            i11 |= 4;
                        } else if (iMo80945g == 3) {
                            strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                            i11 |= 8;
                        } else {
                            if (iMo80945g != 4) {
                                C14528d0.m75867a(iMo80945g);
                                return null;
                            }
                            strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                            i11 |= 16;
                        }
                    }
                    strMo80888H2 = strMo80888H6;
                    strMo80888H3 = strMo80888H7;
                    str = strMo80888H8;
                    str2 = strMo80888H9;
                    i10 = i11;
                }
                String str3 = strMo80888H;
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new c(i10, str3, str2, str, strMo80888H2, strMo80888H3, (C16340s2) null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, c cVar) {
                interfaceC15835f.getClass();
                cVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                c.m9478b(cVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                C16360x2 c16360x2 = C16360x2.f85588a;
                return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2, c16360x2};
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

        public /* synthetic */ c(int i10, String str, String str2, String str3, String str4, String str5, C16340s2 c16340s2) {
            if ((i10 & 1) == 0) {
                this.f10180a = "";
            } else {
                this.f10180a = str;
            }
            if ((i10 & 2) == 0) {
                this.f10181b = "";
            } else {
                this.f10181b = str2;
            }
            if ((i10 & 4) == 0) {
                this.f10182c = "";
            } else {
                this.f10182c = str3;
            }
            if ((i10 & 8) == 0) {
                this.f10183d = "";
            } else {
                this.f10183d = str4;
            }
            if ((i10 & 16) == 0) {
                this.f10184e = "";
            } else {
                this.f10184e = str5;
            }
        }

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ void m9478b(c cVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(cVar.f10180a, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 0, cVar.f10180a);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(cVar.f10181b, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 1, cVar.f10181b);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(cVar.f10182c, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 2, cVar.f10182c);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(cVar.f10183d, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 3, cVar.f10183d);
            }
            if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && C15526s.m79938b(cVar.f10184e, "")) {
                return;
            }
            interfaceC15833d.mo80917F(interfaceC15559f, 4, cVar.f10184e);
        }

        /* JADX INFO: renamed from: a */
        public final String m9479a() {
            return this.f10182c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f10180a, cVar.f10180a) && C15526s.m79938b(this.f10181b, cVar.f10181b) && C15526s.m79938b(this.f10182c, cVar.f10182c) && C15526s.m79938b(this.f10183d, cVar.f10183d) && C15526s.m79938b(this.f10184e, cVar.f10184e);
        }

        public int hashCode() {
            return (((((((this.f10180a.hashCode() * 31) + this.f10181b.hashCode()) * 31) + this.f10182c.hashCode()) * 31) + this.f10183d.hashCode()) * 31) + this.f10184e.hashCode();
        }

        public String toString() {
            return "Data(from=" + this.f10180a + ", to=" + this.f10181b + ", text=" + this.f10182c + ", dst=" + this.f10183d + ", src=" + this.f10184e + ")";
        }

        /* JADX INFO: renamed from: cm.j1$c$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<c> serializer() {
                return a.f10185a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }

        public c() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (C15509j) null);
        }

        public c(String str, String str2, String str3, String str4, String str5) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            this.f10180a = str;
            this.f10181b = str2;
            this.f10182c = str3;
            this.f10183d = str4;
            this.f10184e = str5;
        }

        public /* synthetic */ c(String str, String str2, String str3, String str4, String str5, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5);
        }
    }

    /* JADX INFO: renamed from: cm.j1$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2268j1> serializer() {
            return a.f10179a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2268j1() {
        this((String) null, 0, 0, (c) null, 15, (C15509j) null);
    }

    public C2268j1(String str, int i10, int i11, c cVar) {
        str.getClass();
        cVar.getClass();
        this.f10175a = str;
        this.f10176b = i10;
        this.f10177c = i11;
        this.f10178d = cVar;
    }

    public /* synthetic */ C2268j1(String str, int i10, int i11, c cVar, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? new c((String) null, (String) null, (String) null, (String) null, (String) null, 31, (C15509j) null) : cVar);
    }
}
