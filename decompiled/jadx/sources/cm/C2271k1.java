package cm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16285h2;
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

/* JADX INFO: renamed from: cm.k1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2271k1 {
    public static final c Companion = new c(null);

    /* JADX INFO: renamed from: a */
    public final String f10191a;

    /* JADX INFO: renamed from: b */
    public final String f10192b;

    /* JADX INFO: renamed from: c */
    public final b f10193c;

    public /* synthetic */ C2271k1(int i10, String str, String str2, b bVar, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f10191a = "";
        } else {
            this.f10191a = str;
        }
        if ((i10 & 2) == 0) {
            this.f10192b = "";
        } else {
            this.f10192b = str2;
        }
        if ((i10 & 4) != 0) {
            this.f10193c = bVar;
            return;
        }
        this.f10193c = new b((String) null, (String) null, (String) null, (String) null, (String) null, 0, 63, (C15509j) null);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m9488b(C2271k1 c2271k1, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2271k1.f10191a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2271k1.f10191a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c2271k1.f10192b, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c2271k1.f10192b);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2)) {
            if (C15526s.m79938b(c2271k1.f10193c, new b((String) null, (String) null, (String) null, (String) null, (String) null, 0, 63, (C15509j) null))) {
                return;
            }
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 2, b.a.f10201a, c2271k1.f10193c);
    }

    /* JADX INFO: renamed from: a */
    public final b m9489a() {
        return this.f10193c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2271k1)) {
            return false;
        }
        C2271k1 c2271k1 = (C2271k1) obj;
        return C15526s.m79938b(this.f10191a, c2271k1.f10191a) && C15526s.m79938b(this.f10192b, c2271k1.f10192b) && C15526s.m79938b(this.f10193c, c2271k1.f10193c);
    }

    public int hashCode() {
        return (((this.f10191a.hashCode() * 31) + this.f10192b.hashCode()) * 31) + this.f10193c.hashCode();
    }

    public String toString() {
        return "UpgradeInfoModel(code=" + this.f10191a + ", msg=" + this.f10192b + ", body=" + this.f10193c + ")";
    }

    /* JADX INFO: renamed from: cm.k1$b */
    @InterfaceC14683j
    public static final class b {
        public static final C21457b Companion = new C21457b(null);

        /* JADX INFO: renamed from: a */
        public final String f10195a;

        /* JADX INFO: renamed from: b */
        public final String f10196b;

        /* JADX INFO: renamed from: c */
        public final String f10197c;

        /* JADX INFO: renamed from: d */
        public final String f10198d;

        /* JADX INFO: renamed from: e */
        public final String f10199e;

        /* JADX INFO: renamed from: f */
        public final int f10200f;

        /* JADX INFO: renamed from: cm.k1$b$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<b> {

            /* JADX INFO: renamed from: a */
            public static final a f10201a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f10201a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.UpgradeInfoModel.Body", aVar, 6);
                c16285h2.m82291n("upgrade_content", true);
                c16285h2.m82291n("download_address", true);
                c16285h2.m82291n("upgrade_title", true);
                c16285h2.m82291n("upgrade_version", true);
                c16285h2.m82291n("upgrade_size", true);
                c16285h2.m82291n("homePopStyle", true);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b deserialize(InterfaceC15834e interfaceC15834e) {
                String strMo80888H;
                int iMo80894e;
                String str;
                String str2;
                String str3;
                String str4;
                int i10;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                if (interfaceC15832cMo80893c.mo80902o()) {
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                    String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                    String strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                    iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 5);
                    str = strMo80888H4;
                    str2 = strMo80888H5;
                    str3 = strMo80888H3;
                    str4 = strMo80888H2;
                    i10 = 63;
                } else {
                    strMo80888H = null;
                    String strMo80888H6 = null;
                    String strMo80888H7 = null;
                    String strMo80888H8 = null;
                    String strMo80888H9 = null;
                    boolean z10 = true;
                    int iMo80894e2 = 0;
                    int i11 = 0;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        switch (iMo80945g) {
                            case -1:
                                z10 = false;
                                break;
                            case 0:
                                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                                i11 |= 1;
                                break;
                            case 1:
                                strMo80888H9 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                                i11 |= 2;
                                break;
                            case 2:
                                strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                                i11 |= 4;
                                break;
                            case 3:
                                strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                                i11 |= 8;
                                break;
                            case 4:
                                strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                                i11 |= 16;
                                break;
                            case 5:
                                iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 5);
                                i11 |= 32;
                                break;
                            default:
                                C14528d0.m75867a(iMo80945g);
                                return null;
                        }
                    }
                    iMo80894e = iMo80894e2;
                    str = strMo80888H6;
                    str2 = strMo80888H7;
                    str3 = strMo80888H8;
                    str4 = strMo80888H9;
                    i10 = i11;
                }
                String str5 = strMo80888H;
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new b(i10, str5, str4, str3, str, str2, iMo80894e, (C16340s2) null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, b bVar) {
                interfaceC15835f.getClass();
                bVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                b.m9492f(bVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                C16360x2 c16360x2 = C16360x2.f85588a;
                return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, C16354w0.f85579a};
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

        public /* synthetic */ b(int i10, String str, String str2, String str3, String str4, String str5, int i11, C16340s2 c16340s2) {
            if ((i10 & 1) == 0) {
                this.f10195a = "";
            } else {
                this.f10195a = str;
            }
            if ((i10 & 2) == 0) {
                this.f10196b = "";
            } else {
                this.f10196b = str2;
            }
            if ((i10 & 4) == 0) {
                this.f10197c = "";
            } else {
                this.f10197c = str3;
            }
            if ((i10 & 8) == 0) {
                this.f10198d = "";
            } else {
                this.f10198d = str4;
            }
            if ((i10 & 16) == 0) {
                this.f10199e = "";
            } else {
                this.f10199e = str5;
            }
            if ((i10 & 32) == 0) {
                this.f10200f = 1;
            } else {
                this.f10200f = i11;
            }
        }

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ void m9492f(b bVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(bVar.f10195a, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 0, bVar.f10195a);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(bVar.f10196b, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 1, bVar.f10196b);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(bVar.f10197c, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 2, bVar.f10197c);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(bVar.f10198d, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 3, bVar.f10198d);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || !C15526s.m79938b(bVar.f10199e, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 4, bVar.f10199e);
            }
            if (!interfaceC15833d.mo80926i(interfaceC15559f, 5) && bVar.f10200f == 1) {
                return;
            }
            interfaceC15833d.mo80932o(interfaceC15559f, 5, bVar.f10200f);
        }

        /* JADX INFO: renamed from: a */
        public final String m9493a() {
            return this.f10196b;
        }

        /* JADX INFO: renamed from: b */
        public final int m9494b() {
            return this.f10200f;
        }

        /* JADX INFO: renamed from: c */
        public final String m9495c() {
            return this.f10195a;
        }

        /* JADX INFO: renamed from: d */
        public final String m9496d() {
            return this.f10197c;
        }

        /* JADX INFO: renamed from: e */
        public final String m9497e() {
            return this.f10198d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f10195a, bVar.f10195a) && C15526s.m79938b(this.f10196b, bVar.f10196b) && C15526s.m79938b(this.f10197c, bVar.f10197c) && C15526s.m79938b(this.f10198d, bVar.f10198d) && C15526s.m79938b(this.f10199e, bVar.f10199e) && this.f10200f == bVar.f10200f;
        }

        public int hashCode() {
            return (((((((((this.f10195a.hashCode() * 31) + this.f10196b.hashCode()) * 31) + this.f10197c.hashCode()) * 31) + this.f10198d.hashCode()) * 31) + this.f10199e.hashCode()) * 31) + Integer.hashCode(this.f10200f);
        }

        public String toString() {
            return "Body(upgradeContent=" + this.f10195a + ", downloadAddress=" + this.f10196b + ", upgradeTitle=" + this.f10197c + ", upgradeVersion=" + this.f10198d + ", upgradeSize=" + this.f10199e + ", homePopStyle=" + this.f10200f + ")";
        }

        /* JADX INFO: renamed from: cm.k1$b$b, reason: collision with other inner class name */
        public static final class C21457b {
            public C21457b() {
            }

            public final InterfaceC14675b<b> serializer() {
                return a.f10201a;
            }

            public /* synthetic */ C21457b(C15509j c15509j) {
                this();
            }
        }

        public b() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, 0, 63, (C15509j) null);
        }

        public b(String str, String str2, String str3, String str4, String str5, int i10) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            this.f10195a = str;
            this.f10196b = str2;
            this.f10197c = str3;
            this.f10198d = str4;
            this.f10199e = str5;
            this.f10200f = i10;
        }

        public /* synthetic */ b(String str, String str2, String str3, String str4, String str5, int i10, int i11, C15509j c15509j) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? 1 : i10);
        }
    }

    /* JADX INFO: renamed from: cm.k1$c */
    public static final class c {
        public c() {
        }

        public final InterfaceC14675b<C2271k1> serializer() {
            return a.f10194a;
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }
    }

    public C2271k1() {
        this((String) null, (String) null, (b) null, 7, (C15509j) null);
    }

    public C2271k1(String str, String str2, b bVar) {
        str.getClass();
        str2.getClass();
        bVar.getClass();
        this.f10191a = str;
        this.f10192b = str2;
        this.f10193c = bVar;
    }

    public /* synthetic */ C2271k1(String str, String str2, b bVar, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? new b((String) null, (String) null, (String) null, (String) null, (String) null, 0, 63, (C15509j) null) : bVar);
    }
}
