package cm;

import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16272f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p467lq.C15836a;
import p687vo.C19614g0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: renamed from: cm.p1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2286p1 {

    /* JADX INFO: renamed from: a */
    public static final C2286p1 f10240a = new C2286p1();

    /* JADX INFO: renamed from: b */
    public static final AbstractC16581b f10241b = C16613x.m83265b(null, new InterfaceC16567l() { // from class: cm.n1
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C2286p1.m9535a((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: c */
    public static final C19626o f10242c = new C19626o("^\\d{1,2}:\\d{2}$");

    /* JADX INFO: renamed from: cm.p1$c */
    public enum c {
        SCHEDULE,
        ALARM,
        UNKNOWN,
        EMPTY;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f10256f = C13782b.m73170a(m9552a());
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m9535a(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public final c m9536b(String str) {
        int i10;
        str.getClass();
        int i11 = 0;
        try {
            AbstractC16581b abstractC16581b = f10241b;
            String strM9537c = m9537c(str);
            abstractC16581b.m83166d();
            a aVar = (a) abstractC16581b.m83163a(a.Companion.serializer(), strM9537c);
            if (aVar.m9542d().isEmpty()) {
                return c.EMPTY;
            }
            List<b> listM9542d = aVar.m9542d();
            if ((listM9542d instanceof Collection) && listM9542d.isEmpty()) {
                i10 = 0;
            } else {
                i10 = 0;
                for (b bVar : listM9542d) {
                    if (!C19614g0.m93923o0(bVar.m9547b()) || !C19614g0.m93923o0(bVar.m9548c())) {
                        i10++;
                        if (i10 < 0) {
                            C20803r.m97733t();
                        }
                    }
                }
            }
            List<b> listM9542d2 = aVar.m9542d();
            if (!(listM9542d2 instanceof Collection) || !listM9542d2.isEmpty()) {
                for (b bVar2 : listM9542d2) {
                    if (!C19614g0.m93923o0(bVar2.m9546a()) || (f10242c.m93975g(bVar2.m9549d()) && C19614g0.m93923o0(bVar2.m9547b()) && C19614g0.m93923o0(bVar2.m9548c()))) {
                        i11++;
                        if (i11 < 0) {
                            C20803r.m97733t();
                        }
                    }
                }
            }
            if (i10 <= 0 || i11 != 0) {
                return (i11 <= 0 || i10 != 0) ? c.UNKNOWN : c.ALARM;
            }
            return c.SCHEDULE;
        } catch (Exception unused) {
            C15836a.f84054a.mo80959n("WorkflowContentShape: 解析失败，按 UNKNOWN 处理", new Object[0]);
            return c.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m9537c(String str) {
        int i10;
        str.getClass();
        StringBuilder sb2 = new StringBuilder(str.length());
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '\\' || (i10 = i11 + 1) >= str.length()) {
                if (cCharAt == '\"' && !z10) {
                    z11 = !z11;
                    sb2.append(cCharAt);
                } else if (cCharAt != '\'' || z11) {
                    sb2.append(cCharAt);
                } else {
                    z10 = !z10;
                    sb2.append('\"');
                }
                i11++;
            } else {
                sb2.append(cCharAt);
                sb2.append(str.charAt(i10));
                i11 += 2;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: cm.p1$a */
    @InterfaceC14683j
    public static final class a {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: b */
        public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10243b = {C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.o1
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2286p1.a.m9539b();
            }
        })};

        /* JADX INFO: renamed from: a */
        public final List<b> f10244a;

        public /* synthetic */ a(int i10, List list, C16340s2 c16340s2) {
            if ((i10 & 1) == 0) {
                this.f10244a = C20803r.m97725l();
            } else {
                this.f10244a = list;
            }
        }

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ InterfaceC14675b m9539b() {
            return new C16272f(b.a.f10250a);
        }

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ void m9541e(a aVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f10243b;
            if (!interfaceC15833d.mo80926i(interfaceC15559f, 0) && C15526s.m79938b(aVar.f10244a, C20803r.m97725l())) {
                return;
            }
            interfaceC15833d.mo80928k(interfaceC15559f, 0, interfaceC20227iArr[0].getValue(), aVar.f10244a);
        }

        /* JADX INFO: renamed from: d */
        public final List<b> m9542d() {
            return this.f10244a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C15526s.m79938b(this.f10244a, ((a) obj).f10244a);
        }

        public int hashCode() {
            return this.f10244a.hashCode();
        }

        public String toString() {
            return "LenientContent(data=" + this.f10244a + ")";
        }

        /* JADX INFO: renamed from: cm.p1$a$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<a> serializer() {
                return C21459a.f10245a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this((List) null, 1, (C15509j) (0 == true ? 1 : 0));
        }

        public a(List<b> list) {
            list.getClass();
            this.f10244a = list;
        }

        public /* synthetic */ a(List list, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? C20803r.m97725l() : list);
        }
    }

    /* JADX INFO: renamed from: cm.p1$b */
    @InterfaceC14683j
    public static final class b {
        public static final C21460b Companion = new C21460b(null);

        /* JADX INFO: renamed from: a */
        public final String f10246a;

        /* JADX INFO: renamed from: b */
        public final String f10247b;

        /* JADX INFO: renamed from: c */
        public final String f10248c;

        /* JADX INFO: renamed from: d */
        public final String f10249d;

        /* JADX INFO: renamed from: cm.p1$b$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<b> {

            /* JADX INFO: renamed from: a */
            public static final a f10250a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f10250a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.WorkflowContentShape.LenientItem", aVar, 4);
                c16285h2.m82291n("date", true);
                c16285h2.m82291n("next_time", true);
                c16285h2.m82291n("time", true);
                c16285h2.m82291n("alarmMsg", true);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b deserialize(InterfaceC15834e interfaceC15834e) {
                String strMo80888H;
                String strMo80888H2;
                String str;
                String str2;
                int i10;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                if (interfaceC15832cMo80893c.mo80902o()) {
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                    strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                    str = strMo80888H4;
                    str2 = strMo80888H3;
                    i10 = 15;
                } else {
                    strMo80888H = null;
                    String strMo80888H5 = null;
                    String strMo80888H6 = null;
                    String strMo80888H7 = null;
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
                            strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                            i11 |= 2;
                        } else if (iMo80945g == 2) {
                            strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                            i11 |= 4;
                        } else {
                            if (iMo80945g != 3) {
                                C14528d0.m75867a(iMo80945g);
                                return null;
                            }
                            strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                            i11 |= 8;
                        }
                    }
                    strMo80888H2 = strMo80888H5;
                    str = strMo80888H6;
                    str2 = strMo80888H7;
                    i10 = i11;
                }
                String str3 = strMo80888H;
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new b(i10, str3, str2, str, strMo80888H2, (C16340s2) null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, b bVar) {
                interfaceC15835f.getClass();
                bVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                b.m9545e(bVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                C16360x2 c16360x2 = C16360x2.f85588a;
                return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2};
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

        public /* synthetic */ b(int i10, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
            if ((i10 & 1) == 0) {
                this.f10246a = "";
            } else {
                this.f10246a = str;
            }
            if ((i10 & 2) == 0) {
                this.f10247b = "";
            } else {
                this.f10247b = str2;
            }
            if ((i10 & 4) == 0) {
                this.f10248c = "";
            } else {
                this.f10248c = str3;
            }
            if ((i10 & 8) == 0) {
                this.f10249d = "";
            } else {
                this.f10249d = str4;
            }
        }

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ void m9545e(b bVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(bVar.f10246a, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 0, bVar.f10246a);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(bVar.f10247b, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 1, bVar.f10247b);
            }
            if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(bVar.f10248c, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 2, bVar.f10248c);
            }
            if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && C15526s.m79938b(bVar.f10249d, "")) {
                return;
            }
            interfaceC15833d.mo80917F(interfaceC15559f, 3, bVar.f10249d);
        }

        /* JADX INFO: renamed from: a */
        public final String m9546a() {
            return this.f10249d;
        }

        /* JADX INFO: renamed from: b */
        public final String m9547b() {
            return this.f10246a;
        }

        /* JADX INFO: renamed from: c */
        public final String m9548c() {
            return this.f10247b;
        }

        /* JADX INFO: renamed from: d */
        public final String m9549d() {
            return this.f10248c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f10246a, bVar.f10246a) && C15526s.m79938b(this.f10247b, bVar.f10247b) && C15526s.m79938b(this.f10248c, bVar.f10248c) && C15526s.m79938b(this.f10249d, bVar.f10249d);
        }

        public int hashCode() {
            return (((((this.f10246a.hashCode() * 31) + this.f10247b.hashCode()) * 31) + this.f10248c.hashCode()) * 31) + this.f10249d.hashCode();
        }

        public String toString() {
            return "LenientItem(date=" + this.f10246a + ", next_time=" + this.f10247b + ", time=" + this.f10248c + ", alarmMsg=" + this.f10249d + ")";
        }

        /* JADX INFO: renamed from: cm.p1$b$b, reason: collision with other inner class name */
        public static final class C21460b {
            public C21460b() {
            }

            public final InterfaceC14675b<b> serializer() {
                return a.f10250a;
            }

            public /* synthetic */ C21460b(C15509j c15509j) {
                this();
            }
        }

        public b() {
            this((String) null, (String) null, (String) null, (String) null, 15, (C15509j) null);
        }

        public b(String str, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            this.f10246a = str;
            this.f10247b = str2;
            this.f10248c = str3;
            this.f10249d = str4;
        }

        public /* synthetic */ b(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
        }
    }
}
