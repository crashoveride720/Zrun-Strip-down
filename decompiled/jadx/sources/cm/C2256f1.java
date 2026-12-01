package cm;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16258c0;
import mp.C16265d2;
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

/* JADX INFO: renamed from: cm.f1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2256f1 {
    public static final c Companion = new c(null);

    /* JADX INFO: renamed from: h */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10097h = {C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.e1
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2256f1.m9406b();
        }
    }), null, null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final List<b> f10098a;

    /* JADX INFO: renamed from: b */
    public final int f10099b;

    /* JADX INFO: renamed from: c */
    public final int f10100c;

    /* JADX INFO: renamed from: d */
    public final String f10101d;

    /* JADX INFO: renamed from: e */
    public final String f10102e;

    /* JADX INFO: renamed from: f */
    public final d f10103f;

    /* JADX INFO: renamed from: g */
    public final e f10104g;

    /* JADX INFO: renamed from: cm.f1$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2256f1> {

        /* JADX INFO: renamed from: a */
        public static final a f10105a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10105a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleResponseModel", aVar, 7);
            c16285h2.m82291n("choices", false);
            c16285h2.m82291n("code", false);
            c16285h2.m82291n("created", false);
            c16285h2.m82291n("id", false);
            c16285h2.m82291n("message", false);
            c16285h2.m82291n("usage", false);
            c16285h2.m82291n("workflow_step", false);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2256f1 deserialize(InterfaceC15834e interfaceC15834e) {
            int iMo80894e;
            e eVar;
            d dVar;
            int i10;
            int i11;
            List list;
            String str;
            String str2;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            InterfaceC20227i[] interfaceC20227iArr = C2256f1.f10097h;
            int i12 = 6;
            int i13 = 5;
            int i14 = 2;
            if (interfaceC15832cMo80893c.mo80902o()) {
                List list2 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, (InterfaceC14674a) interfaceC20227iArr[0].getValue(), null);
                iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                int iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                String strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                d dVar2 = (d) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 5, d.a.f10117a, null);
                list = list2;
                eVar = (e) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 6, e.a.f10120a, null);
                dVar = dVar2;
                str = strMo80888H;
                str2 = strMo80888H2;
                i10 = iMo80894e2;
                i11 = 127;
            } else {
                boolean z10 = true;
                iMo80894e = 0;
                int i15 = 0;
                e eVar2 = null;
                List list3 = null;
                String strMo80888H3 = null;
                String strMo80888H4 = null;
                int iMo80894e3 = 0;
                d dVar3 = null;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    switch (iMo80945g) {
                        case -1:
                            z10 = false;
                            i13 = 5;
                            break;
                        case 0:
                            list3 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, (InterfaceC14674a) interfaceC20227iArr[0].getValue(), list3);
                            i15 |= 1;
                            i12 = 6;
                            i13 = 5;
                            break;
                        case 1:
                            i15 |= 2;
                            iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                            break;
                        case 2:
                            iMo80894e3 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, i14);
                            i15 |= 4;
                            break;
                        case 3:
                            strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                            i15 |= 8;
                            i14 = 2;
                            break;
                        case 4:
                            strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                            i15 |= 16;
                            i14 = 2;
                            break;
                        case 5:
                            dVar3 = (d) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, i13, d.a.f10117a, dVar3);
                            i15 |= 32;
                            i14 = 2;
                            break;
                        case 6:
                            eVar2 = (e) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, i12, e.a.f10120a, eVar2);
                            i15 |= 64;
                            i14 = 2;
                            break;
                        default:
                            C14528d0.m75867a(iMo80945g);
                            return null;
                    }
                }
                eVar = eVar2;
                dVar = dVar3;
                i10 = iMo80894e3;
                i11 = i15;
                list = list3;
                str = strMo80888H3;
                str2 = strMo80888H4;
            }
            int i16 = iMo80894e;
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2256f1(i11, list, i16, i10, str, str2, dVar, eVar, null);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2256f1 c2256f1) {
            interfaceC15835f.getClass();
            c2256f1.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2256f1.m9408f(c2256f1, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            C16354w0 c16354w0 = C16354w0.f85579a;
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{C2256f1.f10097h[0].getValue(), c16354w0, c16354w0, c16360x2, c16360x2, d.a.f10117a, e.a.f10120a};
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

    /* JADX INFO: renamed from: cm.f1$b */
    @InterfaceC14683j
    public static final class b {
        public static final C21454b Companion = new C21454b(null);

        /* JADX INFO: renamed from: a */
        public final c f10106a;

        /* JADX INFO: renamed from: b */
        public final String f10107b;

        /* JADX INFO: renamed from: c */
        public final int f10108c;

        /* JADX INFO: renamed from: cm.f1$b$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<b> {

            /* JADX INFO: renamed from: a */
            public static final a f10109a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f10109a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleResponseModel.Choice", aVar, 3);
                c16285h2.m82291n("delta", false);
                c16285h2.m82291n("finish_reason", false);
                c16285h2.m82291n("index", false);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b deserialize(InterfaceC15834e interfaceC15834e) {
                int iMo80894e;
                int i10;
                c cVar;
                String str;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                if (interfaceC15832cMo80893c.mo80902o()) {
                    c cVar2 = (c) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, c.a.f10113a, null);
                    String strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    cVar = cVar2;
                    iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                    str = strMo80888H;
                    i10 = 7;
                } else {
                    boolean z10 = true;
                    int iMo80894e2 = 0;
                    c cVar3 = null;
                    String strMo80888H2 = null;
                    int i11 = 0;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        if (iMo80945g == -1) {
                            z10 = false;
                        } else if (iMo80945g == 0) {
                            cVar3 = (c) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, c.a.f10113a, cVar3);
                            i11 |= 1;
                        } else if (iMo80945g == 1) {
                            strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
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
                    i10 = i11;
                    cVar = cVar3;
                    str = strMo80888H2;
                }
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new b(i10, cVar, str, iMo80894e, null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, b bVar) {
                interfaceC15835f.getClass();
                bVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                b.m9413b(bVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                return new InterfaceC14675b[]{c.a.f10113a, C16360x2.f85588a, C16354w0.f85579a};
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

        public /* synthetic */ b(int i10, c cVar, String str, int i11, C16340s2 c16340s2) {
            if (7 != (i10 & 7)) {
                C16265d2.m82246a(i10, 7, a.f10109a.getDescriptor());
            }
            this.f10106a = cVar;
            this.f10107b = str;
            this.f10108c = i11;
        }

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ void m9413b(b bVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            interfaceC15833d.mo80928k(interfaceC15559f, 0, c.a.f10113a, bVar.f10106a);
            interfaceC15833d.mo80917F(interfaceC15559f, 1, bVar.f10107b);
            interfaceC15833d.mo80932o(interfaceC15559f, 2, bVar.f10108c);
        }

        /* JADX INFO: renamed from: a */
        public final c m9414a() {
            return this.f10106a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f10106a, bVar.f10106a) && C15526s.m79938b(this.f10107b, bVar.f10107b) && this.f10108c == bVar.f10108c;
        }

        public int hashCode() {
            return (((this.f10106a.hashCode() * 31) + this.f10107b.hashCode()) * 31) + Integer.hashCode(this.f10108c);
        }

        public String toString() {
            return "Choice(delta=" + this.f10106a + ", finish_reason=" + this.f10107b + ", index=" + this.f10108c + ")";
        }

        /* JADX INFO: renamed from: cm.f1$b$c */
        @InterfaceC14683j
        public static final class c {
            public static final C21455b Companion = new C21455b(null);

            /* JADX INFO: renamed from: a */
            public final String f10110a;

            /* JADX INFO: renamed from: b */
            public final String f10111b;

            /* JADX INFO: renamed from: c */
            public final String f10112c;

            /* JADX INFO: renamed from: cm.f1$b$c$a */
            public static final /* synthetic */ class a implements InterfaceC16308m0<c> {

                /* JADX INFO: renamed from: a */
                public static final a f10113a;
                private static final InterfaceC15559f descriptor;

                static {
                    a aVar = new a();
                    f10113a = aVar;
                    C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleResponseModel.Choice.Delta", aVar, 3);
                    c16285h2.m82291n("content", false);
                    c16285h2.m82291n("reasoning_content", false);
                    c16285h2.m82291n("role", false);
                    descriptor = c16285h2;
                }

                @Override // p399ip.InterfaceC14674a
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final c deserialize(InterfaceC15834e interfaceC15834e) {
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
                    return new c(i10, str2, str, strMo80888H2, null);
                }

                @Override // p399ip.InterfaceC14685l
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(InterfaceC15835f interfaceC15835f, c cVar) {
                    interfaceC15835f.getClass();
                    cVar.getClass();
                    InterfaceC15559f interfaceC15559f = descriptor;
                    InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                    c.m9417b(cVar, interfaceC15833dMo80921c, interfaceC15559f);
                    interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
                }

                @Override // mp.InterfaceC16308m0
                public final InterfaceC14675b<?>[] childSerializers() {
                    C16360x2 c16360x2 = C16360x2.f85588a;
                    return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2};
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

            public /* synthetic */ c(int i10, String str, String str2, String str3, C16340s2 c16340s2) {
                if (7 != (i10 & 7)) {
                    C16265d2.m82246a(i10, 7, a.f10113a.getDescriptor());
                }
                this.f10110a = str;
                this.f10111b = str2;
                this.f10112c = str3;
            }

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ void m9417b(c cVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
                interfaceC15833d.mo80917F(interfaceC15559f, 0, cVar.f10110a);
                interfaceC15833d.mo80917F(interfaceC15559f, 1, cVar.f10111b);
                interfaceC15833d.mo80917F(interfaceC15559f, 2, cVar.f10112c);
            }

            /* JADX INFO: renamed from: a */
            public final String m9418a() {
                return this.f10110a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return C15526s.m79938b(this.f10110a, cVar.f10110a) && C15526s.m79938b(this.f10111b, cVar.f10111b) && C15526s.m79938b(this.f10112c, cVar.f10112c);
            }

            public int hashCode() {
                return (((this.f10110a.hashCode() * 31) + this.f10111b.hashCode()) * 31) + this.f10112c.hashCode();
            }

            public String toString() {
                return "Delta(content=" + this.f10110a + ", reasoning_content=" + this.f10111b + ", role=" + this.f10112c + ")";
            }

            /* JADX INFO: renamed from: cm.f1$b$c$b, reason: collision with other inner class name */
            public static final class C21455b {
                public C21455b() {
                }

                public final InterfaceC14675b<c> serializer() {
                    return a.f10113a;
                }

                public /* synthetic */ C21455b(C15509j c15509j) {
                    this();
                }
            }
        }

        /* JADX INFO: renamed from: cm.f1$b$b, reason: collision with other inner class name */
        public static final class C21454b {
            public C21454b() {
            }

            public final InterfaceC14675b<b> serializer() {
                return a.f10109a;
            }

            public /* synthetic */ C21454b(C15509j c15509j) {
                this();
            }
        }
    }

    public /* synthetic */ C2256f1(int i10, List list, int i11, int i12, String str, String str2, d dVar, e eVar, C16340s2 c16340s2) {
        if (127 != (i10 & 127)) {
            C16265d2.m82246a(i10, 127, a.f10105a.getDescriptor());
        }
        this.f10098a = list;
        this.f10099b = i11;
        this.f10100c = i12;
        this.f10101d = str;
        this.f10102e = str2;
        this.f10103f = dVar;
        this.f10104g = eVar;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m9406b() {
        return new C16272f(b.a.f10109a);
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ void m9408f(C2256f1 c2256f1, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80928k(interfaceC15559f, 0, f10097h[0].getValue(), c2256f1.f10098a);
        interfaceC15833d.mo80932o(interfaceC15559f, 1, c2256f1.f10099b);
        interfaceC15833d.mo80932o(interfaceC15559f, 2, c2256f1.f10100c);
        interfaceC15833d.mo80917F(interfaceC15559f, 3, c2256f1.f10101d);
        interfaceC15833d.mo80917F(interfaceC15559f, 4, c2256f1.f10102e);
        interfaceC15833d.mo80928k(interfaceC15559f, 5, d.a.f10117a, c2256f1.f10103f);
        interfaceC15833d.mo80928k(interfaceC15559f, 6, e.a.f10120a, c2256f1.f10104g);
    }

    /* JADX INFO: renamed from: d */
    public final List<b> m9409d() {
        return this.f10098a;
    }

    /* JADX INFO: renamed from: e */
    public final String m9410e() {
        return this.f10102e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2256f1)) {
            return false;
        }
        C2256f1 c2256f1 = (C2256f1) obj;
        return C15526s.m79938b(this.f10098a, c2256f1.f10098a) && this.f10099b == c2256f1.f10099b && this.f10100c == c2256f1.f10100c && C15526s.m79938b(this.f10101d, c2256f1.f10101d) && C15526s.m79938b(this.f10102e, c2256f1.f10102e) && C15526s.m79938b(this.f10103f, c2256f1.f10103f) && C15526s.m79938b(this.f10104g, c2256f1.f10104g);
    }

    public int hashCode() {
        return (((((((((((this.f10098a.hashCode() * 31) + Integer.hashCode(this.f10099b)) * 31) + Integer.hashCode(this.f10100c)) * 31) + this.f10101d.hashCode()) * 31) + this.f10102e.hashCode()) * 31) + this.f10103f.hashCode()) * 31) + this.f10104g.hashCode();
    }

    public String toString() {
        return "ScheduleResponseModel(choices=" + this.f10098a + ", code=" + this.f10099b + ", created=" + this.f10100c + ", id=" + this.f10101d + ", message=" + this.f10102e + ", usage=" + this.f10103f + ", workflow_step=" + this.f10104g + ")";
    }

    /* JADX INFO: renamed from: cm.f1$d */
    @InterfaceC14683j
    public static final class d {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: a */
        public final int f10114a;

        /* JADX INFO: renamed from: b */
        public final int f10115b;

        /* JADX INFO: renamed from: c */
        public final int f10116c;

        /* JADX INFO: renamed from: cm.f1$d$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<d> {

            /* JADX INFO: renamed from: a */
            public static final a f10117a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f10117a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleResponseModel.Usage", aVar, 3);
                c16285h2.m82291n("completion_tokens", false);
                c16285h2.m82291n("prompt_tokens", false);
                c16285h2.m82291n("total_tokens", false);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final d deserialize(InterfaceC15834e interfaceC15834e) {
                int iMo80894e;
                int iMo80894e2;
                int i10;
                int i11;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                if (interfaceC15832cMo80893c.mo80902o()) {
                    iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 0);
                    int iMo80894e3 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                    iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                    i10 = iMo80894e3;
                    i11 = 7;
                } else {
                    boolean z10 = true;
                    iMo80894e = 0;
                    int iMo80894e4 = 0;
                    int iMo80894e5 = 0;
                    int i12 = 0;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        if (iMo80945g == -1) {
                            z10 = false;
                        } else if (iMo80945g == 0) {
                            iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 0);
                            i12 |= 1;
                        } else if (iMo80945g == 1) {
                            iMo80894e5 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                            i12 |= 2;
                        } else {
                            if (iMo80945g != 2) {
                                C14528d0.m75867a(iMo80945g);
                                return null;
                            }
                            iMo80894e4 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                            i12 |= 4;
                        }
                    }
                    iMo80894e2 = iMo80894e4;
                    i10 = iMo80894e5;
                    i11 = i12;
                }
                int i13 = iMo80894e;
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new d(i11, i13, i10, iMo80894e2, null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, d dVar) {
                interfaceC15835f.getClass();
                dVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                d.m9421a(dVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                C16354w0 c16354w0 = C16354w0.f85579a;
                return new InterfaceC14675b[]{c16354w0, c16354w0, c16354w0};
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

        public /* synthetic */ d(int i10, int i11, int i12, int i13, C16340s2 c16340s2) {
            if (7 != (i10 & 7)) {
                C16265d2.m82246a(i10, 7, a.f10117a.getDescriptor());
            }
            this.f10114a = i11;
            this.f10115b = i12;
            this.f10116c = i13;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ void m9421a(d dVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            interfaceC15833d.mo80932o(interfaceC15559f, 0, dVar.f10114a);
            interfaceC15833d.mo80932o(interfaceC15559f, 1, dVar.f10115b);
            interfaceC15833d.mo80932o(interfaceC15559f, 2, dVar.f10116c);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f10114a == dVar.f10114a && this.f10115b == dVar.f10115b && this.f10116c == dVar.f10116c;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f10114a) * 31) + Integer.hashCode(this.f10115b)) * 31) + Integer.hashCode(this.f10116c);
        }

        public String toString() {
            return "Usage(completion_tokens=" + this.f10114a + ", prompt_tokens=" + this.f10115b + ", total_tokens=" + this.f10116c + ")";
        }

        /* JADX INFO: renamed from: cm.f1$d$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<d> serializer() {
                return a.f10117a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }
    }

    /* JADX INFO: renamed from: cm.f1$e */
    @InterfaceC14683j
    public static final class e {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: a */
        public final double f10118a;

        /* JADX INFO: renamed from: b */
        public final int f10119b;

        /* JADX INFO: renamed from: cm.f1$e$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<e> {

            /* JADX INFO: renamed from: a */
            public static final a f10120a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f10120a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleResponseModel.WorkflowStep", aVar, 2);
                c16285h2.m82291n("progress", false);
                c16285h2.m82291n("seq", false);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final e deserialize(InterfaceC15834e interfaceC15834e) {
                int iMo80894e;
                int i10;
                double d10;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                if (interfaceC15832cMo80893c.mo80902o()) {
                    double dMo80883C = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 0);
                    iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                    i10 = 3;
                    d10 = dMo80883C;
                } else {
                    boolean z10 = true;
                    iMo80894e = 0;
                    double dMo80883C2 = 0.0d;
                    int i11 = 0;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        if (iMo80945g == -1) {
                            z10 = false;
                        } else if (iMo80945g == 0) {
                            dMo80883C2 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 0);
                            i11 |= 1;
                        } else {
                            if (iMo80945g != 1) {
                                C14528d0.m75867a(iMo80945g);
                                return null;
                            }
                            iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                            i11 |= 2;
                        }
                    }
                    i10 = i11;
                    d10 = dMo80883C2;
                }
                int i12 = iMo80894e;
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new e(i10, d10, i12, null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, e eVar) {
                interfaceC15835f.getClass();
                eVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                e.m9424a(eVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                return new InterfaceC14675b[]{C16258c0.f85428a, C16354w0.f85579a};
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

        public /* synthetic */ e(int i10, double d10, int i11, C16340s2 c16340s2) {
            if (3 != (i10 & 3)) {
                C16265d2.m82246a(i10, 3, a.f10120a.getDescriptor());
            }
            this.f10118a = d10;
            this.f10119b = i11;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ void m9424a(e eVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            interfaceC15833d.mo80925h(interfaceC15559f, 0, eVar.f10118a);
            interfaceC15833d.mo80932o(interfaceC15559f, 1, eVar.f10119b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Double.compare(this.f10118a, eVar.f10118a) == 0 && this.f10119b == eVar.f10119b;
        }

        public int hashCode() {
            return (Double.hashCode(this.f10118a) * 31) + Integer.hashCode(this.f10119b);
        }

        public String toString() {
            return "WorkflowStep(progress=" + this.f10118a + ", seq=" + this.f10119b + ")";
        }

        /* JADX INFO: renamed from: cm.f1$e$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<e> serializer() {
                return a.f10120a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }
    }

    /* JADX INFO: renamed from: cm.f1$c */
    public static final class c {
        public c() {
        }

        public final InterfaceC14675b<C2256f1> serializer() {
            return a.f10105a;
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }
    }
}
