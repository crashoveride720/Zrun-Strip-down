package com.zijun.zrun.model;

import com.zijun.zrun.model.DetailedDialResponse;
import java.util.List;
import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16272f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import no.InterfaceC16556a;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class DetailedDialResponse {
    public static final C12364a Companion = new C12364a(null);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f69741d = {null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.s
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return DetailedDialResponse.m67095b();
        }
    })};

    /* JADX INFO: renamed from: a */
    public final String f69742a;

    /* JADX INFO: renamed from: b */
    public final String f69743b;

    /* JADX INFO: renamed from: c */
    public final List<C12365b> f69744c;

    public /* synthetic */ DetailedDialResponse(int i10, String str, String str2, List list, C16340s2 c16340s2) {
        if (3 != (i10 & 3)) {
            C16265d2.m82246a(i10, 3, DetailedDialResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.f69742a = str;
        this.f69743b = str2;
        if ((i10 & 4) == 0) {
            this.f69744c = C20803r.m97725l();
        } else {
            this.f69744c = list;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m67095b() {
        return new C16272f(C12365b.a.f69751a);
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ void m67097e(DetailedDialResponse detailedDialResponse, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f69741d;
        interfaceC15833d.mo80917F(interfaceC15559f, 0, detailedDialResponse.f69742a);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, detailedDialResponse.f69743b);
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && C15526s.m79938b(detailedDialResponse.f69744c, C20803r.m97725l())) {
            return;
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 2, interfaceC20227iArr[2].getValue(), detailedDialResponse.f69744c);
    }

    /* JADX INFO: renamed from: d */
    public final List<C12365b> m67098d() {
        return this.f69744c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailedDialResponse)) {
            return false;
        }
        DetailedDialResponse detailedDialResponse = (DetailedDialResponse) obj;
        return C15526s.m79938b(this.f69742a, detailedDialResponse.f69742a) && C15526s.m79938b(this.f69743b, detailedDialResponse.f69743b) && C15526s.m79938b(this.f69744c, detailedDialResponse.f69744c);
    }

    public int hashCode() {
        return (((this.f69742a.hashCode() * 31) + this.f69743b.hashCode()) * 31) + this.f69744c.hashCode();
    }

    public String toString() {
        return "DetailedDialResponse(code=" + this.f69742a + ", msg=" + this.f69743b + ", data=" + this.f69744c + ")";
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.DetailedDialResponse$b */
    @InterfaceC14683j
    public static final class C12365b {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: a */
        public final String f69745a;

        /* JADX INFO: renamed from: b */
        public final String f69746b;

        /* JADX INFO: renamed from: c */
        public final String f69747c;

        /* JADX INFO: renamed from: d */
        public final String f69748d;

        /* JADX INFO: renamed from: e */
        public final int f69749e;

        /* JADX INFO: renamed from: f */
        public final String f69750f;

        /* JADX INFO: renamed from: com.zijun.zrun.model.DetailedDialResponse$b$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<C12365b> {

            /* JADX INFO: renamed from: a */
            public static final a f69751a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f69751a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.DetailedDialResponse.Item", aVar, 6);
                c16285h2.m82291n("dial_num", true);
                c16285h2.m82291n("dial_id", true);
                c16285h2.m82291n("img", true);
                c16285h2.m82291n("bin", true);
                c16285h2.m82291n("bin_size", true);
                c16285h2.m82291n("categoryName", true);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final C12365b deserialize(InterfaceC15834e interfaceC15834e) {
                int i10;
                int i11;
                String str;
                String str2;
                String str3;
                String str4;
                String strMo80888H;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                int i12 = 5;
                if (interfaceC15832cMo80893c.mo80902o()) {
                    C16360x2 c16360x2 = C16360x2.f85588a;
                    String str5 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, c16360x2, null);
                    String str6 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, c16360x2, null);
                    String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                    String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                    int iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 4);
                    str2 = str6;
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                    str4 = strMo80888H3;
                    i10 = iMo80894e;
                    str3 = strMo80888H2;
                    i11 = 63;
                    str = str5;
                } else {
                    boolean z10 = true;
                    int iMo80894e2 = 0;
                    String str7 = null;
                    String str8 = null;
                    String strMo80888H4 = null;
                    String strMo80888H5 = null;
                    String strMo80888H6 = null;
                    int i13 = 0;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        switch (iMo80945g) {
                            case -1:
                                z10 = false;
                                continue;
                            case 0:
                                str7 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16360x2.f85588a, str7);
                                i13 |= 1;
                                break;
                            case 1:
                                str8 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16360x2.f85588a, str8);
                                i13 |= 2;
                                break;
                            case 2:
                                strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                                i13 |= 4;
                                continue;
                            case 3:
                                strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                                i13 |= 8;
                                continue;
                            case 4:
                                iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 4);
                                i13 |= 16;
                                continue;
                            case 5:
                                strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, i12);
                                i13 |= 32;
                                continue;
                            default:
                                C14528d0.m75867a(iMo80945g);
                                return null;
                        }
                        i12 = 5;
                    }
                    i10 = iMo80894e2;
                    i11 = i13;
                    str = str7;
                    str2 = str8;
                    str3 = strMo80888H4;
                    str4 = strMo80888H5;
                    strMo80888H = strMo80888H6;
                }
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new C12365b(i11, str, str2, str3, str4, i10, strMo80888H, (C16340s2) null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, C12365b c12365b) {
                interfaceC15835f.getClass();
                c12365b.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                C12365b.m67101f(c12365b, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                C16360x2 c16360x2 = C16360x2.f85588a;
                return new InterfaceC14675b[]{C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), c16360x2, c16360x2, C16354w0.f85579a, c16360x2};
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

        public /* synthetic */ C12365b(int i10, String str, String str2, String str3, String str4, int i11, String str5, C16340s2 c16340s2) {
            if ((i10 & 1) == 0) {
                this.f69745a = null;
            } else {
                this.f69745a = str;
            }
            if ((i10 & 2) == 0) {
                this.f69746b = null;
            } else {
                this.f69746b = str2;
            }
            if ((i10 & 4) == 0) {
                this.f69747c = "";
            } else {
                this.f69747c = str3;
            }
            if ((i10 & 8) == 0) {
                this.f69748d = "";
            } else {
                this.f69748d = str4;
            }
            if ((i10 & 16) == 0) {
                this.f69749e = 0;
            } else {
                this.f69749e = i11;
            }
            if ((i10 & 32) == 0) {
                this.f69750f = "";
            } else {
                this.f69750f = str5;
            }
        }

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ void m67101f(C12365b c12365b, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || c12365b.f69745a != null) {
                interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, c12365b.f69745a);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || c12365b.f69746b != null) {
                interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, c12365b.f69746b);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(c12365b.f69747c, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 2, c12365b.f69747c);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(c12365b.f69748d, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 3, c12365b.f69748d);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || c12365b.f69749e != 0) {
                interfaceC15833d.mo80932o(interfaceC15559f, 4, c12365b.f69749e);
            }
            if (!interfaceC15833d.mo80926i(interfaceC15559f, 5) && C15526s.m79938b(c12365b.f69750f, "")) {
                return;
            }
            interfaceC15833d.mo80917F(interfaceC15559f, 5, c12365b.f69750f);
        }

        /* JADX INFO: renamed from: a */
        public final String m67102a() {
            return this.f69748d;
        }

        /* JADX INFO: renamed from: b */
        public final int m67103b() {
            return this.f69749e;
        }

        /* JADX INFO: renamed from: c */
        public final String m67104c() {
            return this.f69750f;
        }

        /* JADX INFO: renamed from: d */
        public final String m67105d() {
            return this.f69747c;
        }

        /* JADX INFO: renamed from: e */
        public final String m67106e() {
            String str = this.f69746b;
            if (str != null) {
                return str;
            }
            String str2 = this.f69745a;
            return str2 == null ? "" : str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12365b)) {
                return false;
            }
            C12365b c12365b = (C12365b) obj;
            return C15526s.m79938b(this.f69745a, c12365b.f69745a) && C15526s.m79938b(this.f69746b, c12365b.f69746b) && C15526s.m79938b(this.f69747c, c12365b.f69747c) && C15526s.m79938b(this.f69748d, c12365b.f69748d) && this.f69749e == c12365b.f69749e && C15526s.m79938b(this.f69750f, c12365b.f69750f);
        }

        public int hashCode() {
            String str = this.f69745a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f69746b;
            return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f69747c.hashCode()) * 31) + this.f69748d.hashCode()) * 31) + Integer.hashCode(this.f69749e)) * 31) + this.f69750f.hashCode();
        }

        public String toString() {
            return "Item(dialNum=" + this.f69745a + ", dialId=" + this.f69746b + ", img=" + this.f69747c + ", bin=" + this.f69748d + ", binSize=" + this.f69749e + ", categoryName=" + this.f69750f + ")";
        }

        /* JADX INFO: renamed from: com.zijun.zrun.model.DetailedDialResponse$b$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<C12365b> serializer() {
                return a.f69751a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }

        public C12365b() {
            this((String) null, (String) null, (String) null, (String) null, 0, (String) null, 63, (C15509j) null);
        }

        public C12365b(String str, String str2, String str3, String str4, int i10, String str5) {
            str3.getClass();
            str4.getClass();
            str5.getClass();
            this.f69745a = str;
            this.f69746b = str2;
            this.f69747c = str3;
            this.f69748d = str4;
            this.f69749e = i10;
            this.f69750f = str5;
        }

        public /* synthetic */ C12365b(String str, String str2, String str3, String str4, int i10, String str5, int i11, C15509j c15509j) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? "" : str5);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.DetailedDialResponse$a */
    public static final class C12364a {
        public C12364a() {
        }

        public final InterfaceC14675b<DetailedDialResponse> serializer() {
            return DetailedDialResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ C12364a(C15509j c15509j) {
            this();
        }
    }
}
