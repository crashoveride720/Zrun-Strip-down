package com.zijun.zrun.model;

import com.zijun.zrun.model.ClassifyClockDialResponse;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16272f;
import mp.C16285h2;
import mp.C16287i;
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

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class ClassifyClockDialResponse {
    public static final C12362a Companion = new C12362a(null);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f69728e = {null, null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.p
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return ClassifyClockDialResponse.m67074b();
        }
    })};

    /* JADX INFO: renamed from: a */
    public final String f69729a;

    /* JADX INFO: renamed from: b */
    public final String f69730b;

    /* JADX INFO: renamed from: c */
    public final Boolean f69731c;

    /* JADX INFO: renamed from: d */
    public final List<C12363b> f69732d;

    /* JADX INFO: renamed from: com.zijun.zrun.model.ClassifyClockDialResponse$b */
    @InterfaceC14683j
    public static final class C12363b {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: c */
        public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f69733c = {C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.q
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return ClassifyClockDialResponse.C12363b.m67081b();
            }
        }), null};

        /* JADX INFO: renamed from: a */
        public final List<c> f69734a;

        /* JADX INFO: renamed from: b */
        public final String f69735b;

        /* JADX INFO: renamed from: com.zijun.zrun.model.ClassifyClockDialResponse$b$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<C12363b> {

            /* JADX INFO: renamed from: a */
            public static final a f69736a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f69736a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ClassifyClockDialResponse.Data", aVar, 2);
                c16285h2.m82291n("dataList", false);
                c16285h2.m82291n("categoryName", false);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final C12363b deserialize(InterfaceC15834e interfaceC15834e) {
                List list;
                String strMo80888H;
                int i10;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                InterfaceC20227i[] interfaceC20227iArr = C12363b.f69733c;
                C16340s2 c16340s2 = null;
                if (interfaceC15832cMo80893c.mo80902o()) {
                    list = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, (InterfaceC14674a) interfaceC20227iArr[0].getValue(), null);
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    i10 = 3;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    List list2 = null;
                    String strMo80888H2 = null;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        if (iMo80945g == -1) {
                            z10 = false;
                        } else if (iMo80945g == 0) {
                            list2 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, (InterfaceC14674a) interfaceC20227iArr[0].getValue(), list2);
                            i11 |= 1;
                        } else {
                            if (iMo80945g != 1) {
                                C14528d0.m75867a(iMo80945g);
                                return null;
                            }
                            strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                            i11 |= 2;
                        }
                    }
                    list = list2;
                    strMo80888H = strMo80888H2;
                    i10 = i11;
                }
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new C12363b(i10, list, strMo80888H, c16340s2);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, C12363b c12363b) {
                interfaceC15835f.getClass();
                c12363b.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                C12363b.m67083f(c12363b, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                return new InterfaceC14675b[]{C12363b.f69733c[0].getValue(), C16360x2.f85588a};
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

        public /* synthetic */ C12363b(int i10, List list, String str, C16340s2 c16340s2) {
            if (3 != (i10 & 3)) {
                C16265d2.m82246a(i10, 3, a.f69736a.getDescriptor());
            }
            this.f69734a = list;
            this.f69735b = str;
        }

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ InterfaceC14675b m67081b() {
            return new C16272f(c.a.f69740a);
        }

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ void m67083f(C12363b c12363b, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            interfaceC15833d.mo80928k(interfaceC15559f, 0, f69733c[0].getValue(), c12363b.f69734a);
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c12363b.f69735b);
        }

        /* JADX INFO: renamed from: d */
        public final String m67084d() {
            return this.f69735b;
        }

        /* JADX INFO: renamed from: e */
        public final List<c> m67085e() {
            return this.f69734a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12363b)) {
                return false;
            }
            C12363b c12363b = (C12363b) obj;
            return C15526s.m79938b(this.f69734a, c12363b.f69734a) && C15526s.m79938b(this.f69735b, c12363b.f69735b);
        }

        public int hashCode() {
            return (this.f69734a.hashCode() * 31) + this.f69735b.hashCode();
        }

        public String toString() {
            return "Data(dataList=" + this.f69734a + ", categoryName=" + this.f69735b + ")";
        }

        /* JADX INFO: renamed from: com.zijun.zrun.model.ClassifyClockDialResponse$b$c */
        @InterfaceC14683j
        public static final class c {
            public static final b Companion = new b(null);

            /* JADX INFO: renamed from: a */
            public final String f69737a;

            /* JADX INFO: renamed from: b */
            public final String f69738b;

            /* JADX INFO: renamed from: c */
            public final int f69739c;

            /* JADX INFO: renamed from: com.zijun.zrun.model.ClassifyClockDialResponse$b$c$a */
            public static final /* synthetic */ class a implements InterfaceC16308m0<c> {

                /* JADX INFO: renamed from: a */
                public static final a f69740a;
                private static final InterfaceC15559f descriptor;

                static {
                    a aVar = new a();
                    f69740a = aVar;
                    C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ClassifyClockDialResponse.Data.Data", aVar, 3);
                    c16285h2.m82291n("img", false);
                    c16285h2.m82291n("bin", false);
                    c16285h2.m82291n("bin_size", true);
                    descriptor = c16285h2;
                }

                @Override // p399ip.InterfaceC14674a
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final c deserialize(InterfaceC15834e interfaceC15834e) {
                    String strMo80888H;
                    int iMo80894e;
                    String str;
                    int i10;
                    interfaceC15834e.getClass();
                    InterfaceC15559f interfaceC15559f = descriptor;
                    InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                    if (interfaceC15832cMo80893c.mo80902o()) {
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                        str = strMo80888H2;
                        i10 = 7;
                    } else {
                        strMo80888H = null;
                        String strMo80888H3 = null;
                        boolean z10 = true;
                        int iMo80894e2 = 0;
                        int i11 = 0;
                        while (z10) {
                            int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                            if (iMo80945g == -1) {
                                z10 = false;
                            } else if (iMo80945g == 0) {
                                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                                i11 |= 1;
                            } else if (iMo80945g == 1) {
                                strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                                i11 |= 2;
                            } else {
                                if (iMo80945g != 2) {
                                    C14528d0.m75867a(iMo80945g);
                                    return null;
                                }
                                iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                                i11 |= 4;
                            }
                        }
                        iMo80894e = iMo80894e2;
                        str = strMo80888H3;
                        i10 = i11;
                    }
                    String str2 = strMo80888H;
                    interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                    return new c(i10, str2, str, iMo80894e, null);
                }

                @Override // p399ip.InterfaceC14685l
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(InterfaceC15835f interfaceC15835f, c cVar) {
                    interfaceC15835f.getClass();
                    cVar.getClass();
                    InterfaceC15559f interfaceC15559f = descriptor;
                    InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                    c.m67088d(cVar, interfaceC15833dMo80921c, interfaceC15559f);
                    interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
                }

                @Override // mp.InterfaceC16308m0
                public final InterfaceC14675b<?>[] childSerializers() {
                    C16360x2 c16360x2 = C16360x2.f85588a;
                    return new InterfaceC14675b[]{c16360x2, c16360x2, C16354w0.f85579a};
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

            public /* synthetic */ c(int i10, String str, String str2, int i11, C16340s2 c16340s2) {
                if (3 != (i10 & 3)) {
                    C16265d2.m82246a(i10, 3, a.f69740a.getDescriptor());
                }
                this.f69737a = str;
                this.f69738b = str2;
                if ((i10 & 4) == 0) {
                    this.f69739c = 0;
                } else {
                    this.f69739c = i11;
                }
            }

            /* JADX INFO: renamed from: d */
            public static final /* synthetic */ void m67088d(c cVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
                interfaceC15833d.mo80917F(interfaceC15559f, 0, cVar.f69737a);
                interfaceC15833d.mo80917F(interfaceC15559f, 1, cVar.f69738b);
                if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && cVar.f69739c == 0) {
                    return;
                }
                interfaceC15833d.mo80932o(interfaceC15559f, 2, cVar.f69739c);
            }

            /* JADX INFO: renamed from: a */
            public final String m67089a() {
                return this.f69738b;
            }

            /* JADX INFO: renamed from: b */
            public final int m67090b() {
                return this.f69739c;
            }

            /* JADX INFO: renamed from: c */
            public final String m67091c() {
                return this.f69737a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return C15526s.m79938b(this.f69737a, cVar.f69737a) && C15526s.m79938b(this.f69738b, cVar.f69738b) && this.f69739c == cVar.f69739c;
            }

            public int hashCode() {
                return (((this.f69737a.hashCode() * 31) + this.f69738b.hashCode()) * 31) + Integer.hashCode(this.f69739c);
            }

            public String toString() {
                return "Data(img=" + this.f69737a + ", bin=" + this.f69738b + ", binSize=" + this.f69739c + ")";
            }

            /* JADX INFO: renamed from: com.zijun.zrun.model.ClassifyClockDialResponse$b$c$b */
            public static final class b {
                public b() {
                }

                public final InterfaceC14675b<c> serializer() {
                    return a.f69740a;
                }

                public /* synthetic */ b(C15509j c15509j) {
                    this();
                }
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.model.ClassifyClockDialResponse$b$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<C12363b> serializer() {
                return a.f69736a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }
    }

    public /* synthetic */ ClassifyClockDialResponse(int i10, String str, String str2, Boolean bool, List list, C16340s2 c16340s2) {
        if (11 != (i10 & 11)) {
            C16265d2.m82246a(i10, 11, ClassifyClockDialResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.f69729a = str;
        this.f69730b = str2;
        if ((i10 & 4) == 0) {
            this.f69731c = null;
        } else {
            this.f69731c = bool;
        }
        this.f69732d = list;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m67074b() {
        return new C16272f(C12363b.a.f69736a);
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ void m67076e(ClassifyClockDialResponse classifyClockDialResponse, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f69728e;
        interfaceC15833d.mo80917F(interfaceC15559f, 0, classifyClockDialResponse.f69729a);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, classifyClockDialResponse.f69730b);
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || classifyClockDialResponse.f69731c != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16287i.f85485a, classifyClockDialResponse.f69731c);
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 3, interfaceC20227iArr[3].getValue(), classifyClockDialResponse.f69732d);
    }

    /* JADX INFO: renamed from: d */
    public final List<C12363b> m67077d() {
        return this.f69732d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassifyClockDialResponse)) {
            return false;
        }
        ClassifyClockDialResponse classifyClockDialResponse = (ClassifyClockDialResponse) obj;
        return C15526s.m79938b(this.f69729a, classifyClockDialResponse.f69729a) && C15526s.m79938b(this.f69730b, classifyClockDialResponse.f69730b) && C15526s.m79938b(this.f69731c, classifyClockDialResponse.f69731c) && C15526s.m79938b(this.f69732d, classifyClockDialResponse.f69732d);
    }

    public int hashCode() {
        int iHashCode = ((this.f69729a.hashCode() * 31) + this.f69730b.hashCode()) * 31;
        Boolean bool = this.f69731c;
        return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.f69732d.hashCode();
    }

    public String toString() {
        return "ClassifyClockDialResponse(code=" + this.f69729a + ", msg=" + this.f69730b + ", classify=" + this.f69731c + ", data=" + this.f69732d + ")";
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.ClassifyClockDialResponse$a */
    public static final class C12362a {
        public C12362a() {
        }

        public final InterfaceC14675b<ClassifyClockDialResponse> serializer() {
            return ClassifyClockDialResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ C12362a(C15509j c15509j) {
            this();
        }
    }
}
