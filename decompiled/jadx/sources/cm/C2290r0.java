package cm;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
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

/* JADX INFO: renamed from: cm.r0 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2290r0 {
    public static final c Companion = new c(null);

    /* JADX INFO: renamed from: h */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10273h = {C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.q0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2290r0.m9555b();
        }
    }), null, null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final List<b> f10274a;

    /* JADX INFO: renamed from: b */
    public final int f10275b;

    /* JADX INFO: renamed from: c */
    public final String f10276c;

    /* JADX INFO: renamed from: d */
    public final String f10277d;

    /* JADX INFO: renamed from: e */
    public final String f10278e;

    /* JADX INFO: renamed from: f */
    public final String f10279f;

    /* JADX INFO: renamed from: g */
    public final String f10280g;

    /* JADX INFO: renamed from: cm.r0$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2290r0> {

        /* JADX INFO: renamed from: a */
        public static final a f10281a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10281a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.NewAiChatOverseaModel", aVar, 7);
            c16285h2.m82291n("choices", false);
            c16285h2.m82291n("created", false);
            c16285h2.m82291n("finish_reason", false);
            c16285h2.m82291n("id", false);
            c16285h2.m82291n("model", false);
            c16285h2.m82291n("object", false);
            c16285h2.m82291n(MapBundleKey.MapObjKey.OBJ_QID, false);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2290r0 deserialize(InterfaceC15834e interfaceC15834e) {
            int iMo80894e;
            int i10;
            List list;
            String str;
            String str2;
            String str3;
            String str4;
            String strMo80888H;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            InterfaceC20227i[] interfaceC20227iArr = C2290r0.f10273h;
            int i11 = 6;
            if (interfaceC15832cMo80893c.mo80902o()) {
                List list2 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, (InterfaceC14674a) interfaceC20227iArr[0].getValue(), null);
                iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                String strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                list = list2;
                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
                str4 = strMo80888H5;
                str2 = strMo80888H3;
                str3 = strMo80888H4;
                str = strMo80888H2;
                i10 = 127;
            } else {
                boolean z10 = true;
                iMo80894e = 0;
                List list3 = null;
                String strMo80888H6 = null;
                String strMo80888H7 = null;
                String strMo80888H8 = null;
                String strMo80888H9 = null;
                String strMo80888H10 = null;
                int i12 = 0;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    switch (iMo80945g) {
                        case -1:
                            z10 = false;
                            break;
                        case 0:
                            list3 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, (InterfaceC14674a) interfaceC20227iArr[0].getValue(), list3);
                            i12 |= 1;
                            i11 = 6;
                            break;
                        case 1:
                            iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 1);
                            i12 |= 2;
                            break;
                        case 2:
                            strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                            i12 |= 4;
                            break;
                        case 3:
                            strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                            i12 |= 8;
                            break;
                        case 4:
                            strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                            i12 |= 16;
                            break;
                        case 5:
                            strMo80888H9 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                            i12 |= 32;
                            break;
                        case 6:
                            strMo80888H10 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, i11);
                            i12 |= 64;
                            break;
                        default:
                            C14528d0.m75867a(iMo80945g);
                            return null;
                    }
                }
                i10 = i12;
                list = list3;
                str = strMo80888H6;
                str2 = strMo80888H7;
                str3 = strMo80888H8;
                str4 = strMo80888H9;
                strMo80888H = strMo80888H10;
            }
            int i13 = iMo80894e;
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2290r0(i10, list, i13, str, str2, str3, str4, strMo80888H, null);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2290r0 c2290r0) {
            interfaceC15835f.getClass();
            c2290r0.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2290r0.m9557e(c2290r0, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{C2290r0.f10273h[0].getValue(), C16354w0.f85579a, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2};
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

    /* JADX INFO: renamed from: cm.r0$b */
    @InterfaceC14683j
    public static final class b {
        public static final C21461b Companion = new C21461b(null);

        /* JADX INFO: renamed from: a */
        public final c f10282a;

        /* JADX INFO: renamed from: b */
        public final String f10283b;

        /* JADX INFO: renamed from: cm.r0$b$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<b> {

            /* JADX INFO: renamed from: a */
            public static final a f10284a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f10284a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.NewAiChatOverseaModel.Choice", aVar, 2);
                c16285h2.m82291n("delta", false);
                c16285h2.m82291n("finish_reason", false);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b deserialize(InterfaceC15834e interfaceC15834e) {
                c cVar;
                String strMo80888H;
                int i10;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                C16340s2 c16340s2 = null;
                if (interfaceC15832cMo80893c.mo80902o()) {
                    cVar = (c) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, c.a.f10286a, null);
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    i10 = 3;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    cVar = null;
                    String strMo80888H2 = null;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        if (iMo80945g == -1) {
                            z10 = false;
                        } else if (iMo80945g == 0) {
                            cVar = (c) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 0, c.a.f10286a, cVar);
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
                    strMo80888H = strMo80888H2;
                    i10 = i11;
                }
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new b(i10, cVar, strMo80888H, c16340s2);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, b bVar) {
                interfaceC15835f.getClass();
                bVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                b.m9561b(bVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                return new InterfaceC14675b[]{c.a.f10286a, C16360x2.f85588a};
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

        public /* synthetic */ b(int i10, c cVar, String str, C16340s2 c16340s2) {
            if (3 != (i10 & 3)) {
                C16265d2.m82246a(i10, 3, a.f10284a.getDescriptor());
            }
            this.f10282a = cVar;
            this.f10283b = str;
        }

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ void m9561b(b bVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            interfaceC15833d.mo80928k(interfaceC15559f, 0, c.a.f10286a, bVar.f10282a);
            interfaceC15833d.mo80917F(interfaceC15559f, 1, bVar.f10283b);
        }

        /* JADX INFO: renamed from: a */
        public final c m9562a() {
            return this.f10282a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f10282a, bVar.f10282a) && C15526s.m79938b(this.f10283b, bVar.f10283b);
        }

        public int hashCode() {
            return (this.f10282a.hashCode() * 31) + this.f10283b.hashCode();
        }

        public String toString() {
            return "Choice(delta=" + this.f10282a + ", finishReason=" + this.f10283b + ")";
        }

        /* JADX INFO: renamed from: cm.r0$b$c */
        @InterfaceC14683j
        public static final class c {
            public static final C21462b Companion = new C21462b(null);

            /* JADX INFO: renamed from: a */
            public final String f10285a;

            /* JADX INFO: renamed from: cm.r0$b$c$a */
            public static final /* synthetic */ class a implements InterfaceC16308m0<c> {

                /* JADX INFO: renamed from: a */
                public static final a f10286a;
                private static final InterfaceC15559f descriptor;

                static {
                    a aVar = new a();
                    f10286a = aVar;
                    C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.NewAiChatOverseaModel.Choice.Delta", aVar, 1);
                    c16285h2.m82291n("content", false);
                    descriptor = c16285h2;
                }

                @Override // p399ip.InterfaceC14674a
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final c deserialize(InterfaceC15834e interfaceC15834e) {
                    String strMo80888H;
                    interfaceC15834e.getClass();
                    InterfaceC15559f interfaceC15559f = descriptor;
                    InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                    int i10 = 1;
                    C16340s2 c16340s2 = null;
                    if (interfaceC15832cMo80893c.mo80902o()) {
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    } else {
                        boolean z10 = true;
                        int i11 = 0;
                        strMo80888H = null;
                        while (z10) {
                            int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                            if (iMo80945g == -1) {
                                z10 = false;
                            } else {
                                if (iMo80945g != 0) {
                                    C14528d0.m75867a(iMo80945g);
                                    return null;
                                }
                                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                                i11 = 1;
                            }
                        }
                        i10 = i11;
                    }
                    interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                    return new c(i10, strMo80888H, c16340s2);
                }

                @Override // p399ip.InterfaceC14685l
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(InterfaceC15835f interfaceC15835f, c cVar) {
                    interfaceC15835f.getClass();
                    cVar.getClass();
                    InterfaceC15559f interfaceC15559f = descriptor;
                    InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                    c.m9565b(cVar, interfaceC15833dMo80921c, interfaceC15559f);
                    interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
                }

                @Override // mp.InterfaceC16308m0
                public final InterfaceC14675b<?>[] childSerializers() {
                    return new InterfaceC14675b[]{C16360x2.f85588a};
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

            public /* synthetic */ c(int i10, String str, C16340s2 c16340s2) {
                if (1 != (i10 & 1)) {
                    C16265d2.m82246a(i10, 1, a.f10286a.getDescriptor());
                }
                this.f10285a = str;
            }

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ void m9565b(c cVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
                interfaceC15833d.mo80917F(interfaceC15559f, 0, cVar.f10285a);
            }

            /* JADX INFO: renamed from: a */
            public final String m9566a() {
                return this.f10285a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && C15526s.m79938b(this.f10285a, ((c) obj).f10285a);
            }

            public int hashCode() {
                return this.f10285a.hashCode();
            }

            public String toString() {
                return "Delta(content=" + this.f10285a + ")";
            }

            /* JADX INFO: renamed from: cm.r0$b$c$b, reason: collision with other inner class name */
            public static final class C21462b {
                public C21462b() {
                }

                public final InterfaceC14675b<c> serializer() {
                    return a.f10286a;
                }

                public /* synthetic */ C21462b(C15509j c15509j) {
                    this();
                }
            }
        }

        /* JADX INFO: renamed from: cm.r0$b$b, reason: collision with other inner class name */
        public static final class C21461b {
            public C21461b() {
            }

            public final InterfaceC14675b<b> serializer() {
                return a.f10284a;
            }

            public /* synthetic */ C21461b(C15509j c15509j) {
                this();
            }
        }
    }

    public /* synthetic */ C2290r0(int i10, List list, int i11, String str, String str2, String str3, String str4, String str5, C16340s2 c16340s2) {
        if (127 != (i10 & 127)) {
            C16265d2.m82246a(i10, 127, a.f10281a.getDescriptor());
        }
        this.f10274a = list;
        this.f10275b = i11;
        this.f10276c = str;
        this.f10277d = str2;
        this.f10278e = str3;
        this.f10279f = str4;
        this.f10280g = str5;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m9555b() {
        return new C16272f(b.a.f10284a);
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ void m9557e(C2290r0 c2290r0, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80928k(interfaceC15559f, 0, f10273h[0].getValue(), c2290r0.f10274a);
        interfaceC15833d.mo80932o(interfaceC15559f, 1, c2290r0.f10275b);
        interfaceC15833d.mo80917F(interfaceC15559f, 2, c2290r0.f10276c);
        interfaceC15833d.mo80917F(interfaceC15559f, 3, c2290r0.f10277d);
        interfaceC15833d.mo80917F(interfaceC15559f, 4, c2290r0.f10278e);
        interfaceC15833d.mo80917F(interfaceC15559f, 5, c2290r0.f10279f);
        interfaceC15833d.mo80917F(interfaceC15559f, 6, c2290r0.f10280g);
    }

    /* JADX INFO: renamed from: d */
    public final List<b> m9558d() {
        return this.f10274a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2290r0)) {
            return false;
        }
        C2290r0 c2290r0 = (C2290r0) obj;
        return C15526s.m79938b(this.f10274a, c2290r0.f10274a) && this.f10275b == c2290r0.f10275b && C15526s.m79938b(this.f10276c, c2290r0.f10276c) && C15526s.m79938b(this.f10277d, c2290r0.f10277d) && C15526s.m79938b(this.f10278e, c2290r0.f10278e) && C15526s.m79938b(this.f10279f, c2290r0.f10279f) && C15526s.m79938b(this.f10280g, c2290r0.f10280g);
    }

    public int hashCode() {
        return (((((((((((this.f10274a.hashCode() * 31) + Integer.hashCode(this.f10275b)) * 31) + this.f10276c.hashCode()) * 31) + this.f10277d.hashCode()) * 31) + this.f10278e.hashCode()) * 31) + this.f10279f.hashCode()) * 31) + this.f10280g.hashCode();
    }

    public String toString() {
        return "NewAiChatOverseaModel(choices=" + this.f10274a + ", created=" + this.f10275b + ", finishReason=" + this.f10276c + ", id=" + this.f10277d + ", model=" + this.f10278e + ", objectX=" + this.f10279f + ", qid=" + this.f10280g + ")";
    }

    /* JADX INFO: renamed from: cm.r0$c */
    public static final class c {
        public c() {
        }

        public final InterfaceC14675b<C2290r0> serializer() {
            return a.f10281a;
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }
    }
}
