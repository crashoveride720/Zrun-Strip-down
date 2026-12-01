package cm;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16258c0;
import mp.C16272f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import no.InterfaceC16556a;
import p389i8.C14528d0;
import p399ip.InterfaceC14674a;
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

/* JADX INFO: renamed from: cm.j */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2266j {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f10154a;

    /* JADX INFO: renamed from: b */
    public final String f10155b;

    /* JADX INFO: renamed from: c */
    public final c f10156c;

    /* JADX INFO: renamed from: cm.j$c */
    @InterfaceC14683j
    public static final class c {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: f */
        public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10158f = {null, null, null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.k
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2266j.c.m9461b();
            }
        })};

        /* JADX INFO: renamed from: a */
        public final String f10159a;

        /* JADX INFO: renamed from: b */
        public final int f10160b;

        /* JADX INFO: renamed from: c */
        public final int f10161c;

        /* JADX INFO: renamed from: d */
        public final String f10162d;

        /* JADX INFO: renamed from: e */
        public final List<C21456c> f10163e;

        /* JADX INFO: renamed from: cm.j$c$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<c> {

            /* JADX INFO: renamed from: a */
            public static final a f10164a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f10164a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.AudioToTextModel1.Rows", aVar, 5);
                c16285h2.m82291n("RecognitionStatus", true);
                c16285h2.m82291n("Offset", true);
                c16285h2.m82291n("Duration", true);
                c16285h2.m82291n("DisplayText", true);
                c16285h2.m82291n("NBest", true);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c deserialize(InterfaceC15834e interfaceC15834e) {
                int i10;
                int i11;
                int i12;
                String str;
                String str2;
                List list;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                InterfaceC20227i[] interfaceC20227iArr = c.f10158f;
                if (interfaceC15832cMo80893c.mo80902o()) {
                    String strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    int iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                    int iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                    String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                    list = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 4, (InterfaceC14674a) interfaceC20227iArr[4].getValue(), null);
                    str = strMo80888H;
                    str2 = strMo80888H2;
                    i10 = iMo80894e2;
                    i11 = 31;
                    i12 = iMo80894e;
                } else {
                    boolean z10 = true;
                    int iMo80894e3 = 0;
                    int iMo80894e4 = 0;
                    String strMo80888H3 = null;
                    String strMo80888H4 = null;
                    List list2 = null;
                    int i13 = 0;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        if (iMo80945g == -1) {
                            z10 = false;
                        } else if (iMo80945g == 0) {
                            strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                            i13 |= 1;
                        } else if (iMo80945g == 1) {
                            iMo80894e4 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                            i13 |= 2;
                        } else if (iMo80945g == 2) {
                            iMo80894e3 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                            i13 |= 4;
                        } else if (iMo80945g == 3) {
                            strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                            i13 |= 8;
                        } else {
                            if (iMo80945g != 4) {
                                C14528d0.m75867a(iMo80945g);
                                return null;
                            }
                            list2 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 4, (InterfaceC14674a) interfaceC20227iArr[4].getValue(), list2);
                            i13 |= 16;
                        }
                    }
                    i10 = iMo80894e3;
                    i11 = i13;
                    i12 = iMo80894e4;
                    str = strMo80888H3;
                    str2 = strMo80888H4;
                    list = list2;
                }
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new c(i11, str, i12, i10, str2, list, (C16340s2) null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, c cVar) {
                interfaceC15835f.getClass();
                cVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                c.m9463e(cVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                InterfaceC20227i[] interfaceC20227iArr = c.f10158f;
                C16360x2 c16360x2 = C16360x2.f85588a;
                C16354w0 c16354w0 = C16354w0.f85579a;
                return new InterfaceC14675b[]{c16360x2, c16354w0, c16354w0, c16360x2, interfaceC20227iArr[4].getValue()};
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

        public /* synthetic */ c(int i10, String str, int i11, int i12, String str2, List list, C16340s2 c16340s2) {
            if ((i10 & 1) == 0) {
                this.f10159a = "";
            } else {
                this.f10159a = str;
            }
            if ((i10 & 2) == 0) {
                this.f10160b = 0;
            } else {
                this.f10160b = i11;
            }
            if ((i10 & 4) == 0) {
                this.f10161c = 0;
            } else {
                this.f10161c = i12;
            }
            if ((i10 & 8) == 0) {
                this.f10162d = "";
            } else {
                this.f10162d = str2;
            }
            if ((i10 & 16) == 0) {
                this.f10163e = C20803r.m97725l();
            } else {
                this.f10163e = list;
            }
        }

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ InterfaceC14675b m9461b() {
            return new C16272f(C21456c.a.f10170a);
        }

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ void m9463e(c cVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f10158f;
            if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(cVar.f10159a, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 0, cVar.f10159a);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || cVar.f10160b != 0) {
                interfaceC15833d.mo80932o(interfaceC15559f, 1, cVar.f10160b);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || cVar.f10161c != 0) {
                interfaceC15833d.mo80932o(interfaceC15559f, 2, cVar.f10161c);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(cVar.f10162d, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 3, cVar.f10162d);
            }
            if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && C15526s.m79938b(cVar.f10163e, C20803r.m97725l())) {
                return;
            }
            interfaceC15833d.mo80928k(interfaceC15559f, 4, interfaceC20227iArr[4].getValue(), cVar.f10163e);
        }

        /* JADX INFO: renamed from: d */
        public final String m9464d() {
            return this.f10162d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f10159a, cVar.f10159a) && this.f10160b == cVar.f10160b && this.f10161c == cVar.f10161c && C15526s.m79938b(this.f10162d, cVar.f10162d) && C15526s.m79938b(this.f10163e, cVar.f10163e);
        }

        public int hashCode() {
            return (((((((this.f10159a.hashCode() * 31) + Integer.hashCode(this.f10160b)) * 31) + Integer.hashCode(this.f10161c)) * 31) + this.f10162d.hashCode()) * 31) + this.f10163e.hashCode();
        }

        public String toString() {
            return "Rows(recognitionStatus=" + this.f10159a + ", offset=" + this.f10160b + ", duration=" + this.f10161c + ", displayText=" + this.f10162d + ", nBest=" + this.f10163e + ")";
        }

        /* JADX INFO: renamed from: cm.j$c$c, reason: collision with other inner class name */
        @InterfaceC14683j
        public static final class C21456c {
            public static final b Companion = new b(null);

            /* JADX INFO: renamed from: a */
            public final double f10165a;

            /* JADX INFO: renamed from: b */
            public final String f10166b;

            /* JADX INFO: renamed from: c */
            public final String f10167c;

            /* JADX INFO: renamed from: d */
            public final String f10168d;

            /* JADX INFO: renamed from: e */
            public final String f10169e;

            /* JADX INFO: renamed from: cm.j$c$c$a */
            public static final /* synthetic */ class a implements InterfaceC16308m0<C21456c> {

                /* JADX INFO: renamed from: a */
                public static final a f10170a;
                private static final InterfaceC15559f descriptor;

                static {
                    a aVar = new a();
                    f10170a = aVar;
                    C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.AudioToTextModel1.Rows.NBest", aVar, 5);
                    c16285h2.m82291n("Confidence", true);
                    c16285h2.m82291n("Lexical", true);
                    c16285h2.m82291n("ITN", true);
                    c16285h2.m82291n("MaskedITN", true);
                    c16285h2.m82291n("Display", true);
                    descriptor = c16285h2;
                }

                @Override // p399ip.InterfaceC14674a
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final C21456c deserialize(InterfaceC15834e interfaceC15834e) {
                    String strMo80888H;
                    String strMo80888H2;
                    String strMo80888H3;
                    String str;
                    int i10;
                    double d10;
                    interfaceC15834e.getClass();
                    InterfaceC15559f interfaceC15559f = descriptor;
                    InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                    if (interfaceC15832cMo80893c.mo80902o()) {
                        double dMo80883C = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 0);
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                        strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                        strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                        str = strMo80888H4;
                        i10 = 31;
                        d10 = dMo80883C;
                    } else {
                        strMo80888H = null;
                        String strMo80888H5 = null;
                        boolean z10 = true;
                        int i11 = 0;
                        double dMo80883C2 = 0.0d;
                        String strMo80888H6 = null;
                        String strMo80888H7 = null;
                        while (z10) {
                            int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                            if (iMo80945g == -1) {
                                z10 = false;
                            } else if (iMo80945g == 0) {
                                dMo80883C2 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 0);
                                i11 |= 1;
                            } else if (iMo80945g == 1) {
                                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                                i11 |= 2;
                            } else if (iMo80945g == 2) {
                                strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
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
                        str = strMo80888H5;
                        i10 = i11;
                        d10 = dMo80883C2;
                    }
                    String str2 = strMo80888H;
                    interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                    return new C21456c(i10, d10, str2, str, strMo80888H2, strMo80888H3, (C16340s2) null);
                }

                @Override // p399ip.InterfaceC14685l
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(InterfaceC15835f interfaceC15835f, C21456c c21456c) {
                    interfaceC15835f.getClass();
                    c21456c.getClass();
                    InterfaceC15559f interfaceC15559f = descriptor;
                    InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                    C21456c.m9467a(c21456c, interfaceC15833dMo80921c, interfaceC15559f);
                    interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
                }

                @Override // mp.InterfaceC16308m0
                public final InterfaceC14675b<?>[] childSerializers() {
                    C16360x2 c16360x2 = C16360x2.f85588a;
                    return new InterfaceC14675b[]{C16258c0.f85428a, c16360x2, c16360x2, c16360x2, c16360x2};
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

            public /* synthetic */ C21456c(int i10, double d10, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
                this.f10165a = (i10 & 1) == 0 ? 0.0d : d10;
                if ((i10 & 2) == 0) {
                    this.f10166b = "";
                } else {
                    this.f10166b = str;
                }
                if ((i10 & 4) == 0) {
                    this.f10167c = "";
                } else {
                    this.f10167c = str2;
                }
                if ((i10 & 8) == 0) {
                    this.f10168d = "";
                } else {
                    this.f10168d = str3;
                }
                if ((i10 & 16) == 0) {
                    this.f10169e = "";
                } else {
                    this.f10169e = str4;
                }
            }

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ void m9467a(C21456c c21456c, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
                if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || Double.compare(c21456c.f10165a, 0.0d) != 0) {
                    interfaceC15833d.mo80925h(interfaceC15559f, 0, c21456c.f10165a);
                }
                if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c21456c.f10166b, "")) {
                    interfaceC15833d.mo80917F(interfaceC15559f, 1, c21456c.f10166b);
                }
                if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(c21456c.f10167c, "")) {
                    interfaceC15833d.mo80917F(interfaceC15559f, 2, c21456c.f10167c);
                }
                if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(c21456c.f10168d, "")) {
                    interfaceC15833d.mo80917F(interfaceC15559f, 3, c21456c.f10168d);
                }
                if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && C15526s.m79938b(c21456c.f10169e, "")) {
                    return;
                }
                interfaceC15833d.mo80917F(interfaceC15559f, 4, c21456c.f10169e);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C21456c)) {
                    return false;
                }
                C21456c c21456c = (C21456c) obj;
                return Double.compare(this.f10165a, c21456c.f10165a) == 0 && C15526s.m79938b(this.f10166b, c21456c.f10166b) && C15526s.m79938b(this.f10167c, c21456c.f10167c) && C15526s.m79938b(this.f10168d, c21456c.f10168d) && C15526s.m79938b(this.f10169e, c21456c.f10169e);
            }

            public int hashCode() {
                return (((((((Double.hashCode(this.f10165a) * 31) + this.f10166b.hashCode()) * 31) + this.f10167c.hashCode()) * 31) + this.f10168d.hashCode()) * 31) + this.f10169e.hashCode();
            }

            public String toString() {
                return "NBest(confidence=" + this.f10165a + ", lexical=" + this.f10166b + ", iTN=" + this.f10167c + ", maskedITN=" + this.f10168d + ", display=" + this.f10169e + ")";
            }

            /* JADX INFO: renamed from: cm.j$c$c$b */
            public static final class b {
                public b() {
                }

                public final InterfaceC14675b<C21456c> serializer() {
                    return a.f10170a;
                }

                public /* synthetic */ b(C15509j c15509j) {
                    this();
                }
            }

            public C21456c() {
                this(0.0d, (String) null, (String) null, (String) null, (String) null, 31, (C15509j) null);
            }

            public C21456c(double d10, String str, String str2, String str3, String str4) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                str4.getClass();
                this.f10165a = d10;
                this.f10166b = str;
                this.f10167c = str2;
                this.f10168d = str3;
                this.f10169e = str4;
            }

            public /* synthetic */ C21456c(double d10, String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
                this((i10 & 1) != 0 ? 0.0d : d10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4);
            }
        }

        /* JADX INFO: renamed from: cm.j$c$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<c> serializer() {
                return a.f10164a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }

        public c() {
            this((String) null, 0, 0, (String) null, (List) null, 31, (C15509j) null);
        }

        public c(String str, int i10, int i11, String str2, List<C21456c> list) {
            str.getClass();
            str2.getClass();
            list.getClass();
            this.f10159a = str;
            this.f10160b = i10;
            this.f10161c = i11;
            this.f10162d = str2;
            this.f10163e = list;
        }

        public /* synthetic */ c(String str, int i10, int i11, String str2, List list, int i12, C15509j c15509j) {
            this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? "" : str2, (i12 & 16) != 0 ? C20803r.m97725l() : list);
        }
    }

    public /* synthetic */ C2266j(int i10, String str, String str2, c cVar, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f10154a = "";
        } else {
            this.f10154a = str;
        }
        if ((i10 & 2) == 0) {
            this.f10155b = "";
        } else {
            this.f10155b = str2;
        }
        if ((i10 & 4) != 0) {
            this.f10156c = cVar;
            return;
        }
        this.f10156c = new c((String) null, 0, 0, (String) null, (List) null, 31, (C15509j) null);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m9456b(C2266j c2266j, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2266j.f10154a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2266j.f10154a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c2266j.f10155b, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c2266j.f10155b);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2)) {
            if (C15526s.m79938b(c2266j.f10156c, new c((String) null, 0, 0, (String) null, (List) null, 31, (C15509j) null))) {
                return;
            }
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 2, c.a.f10164a, c2266j.f10156c);
    }

    /* JADX INFO: renamed from: a */
    public final c m9457a() {
        return this.f10156c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2266j)) {
            return false;
        }
        C2266j c2266j = (C2266j) obj;
        return C15526s.m79938b(this.f10154a, c2266j.f10154a) && C15526s.m79938b(this.f10155b, c2266j.f10155b) && C15526s.m79938b(this.f10156c, c2266j.f10156c);
    }

    public int hashCode() {
        return (((this.f10154a.hashCode() * 31) + this.f10155b.hashCode()) * 31) + this.f10156c.hashCode();
    }

    public String toString() {
        return "AudioToTextModel1(status=" + this.f10154a + ", message=" + this.f10155b + ", rows=" + this.f10156c + ")";
    }

    /* JADX INFO: renamed from: cm.j$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2266j> serializer() {
            return a.f10157a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2266j() {
        this((String) null, (String) null, (c) null, 7, (C15509j) null);
    }

    public C2266j(String str, String str2, c cVar) {
        str.getClass();
        str2.getClass();
        cVar.getClass();
        this.f10154a = str;
        this.f10155b = str2;
        this.f10156c = cVar;
    }

    public /* synthetic */ C2266j(String str, String str2, c cVar, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? new c((String) null, 0, 0, (String) null, (List) null, 31, (C15509j) null) : cVar);
    }
}
