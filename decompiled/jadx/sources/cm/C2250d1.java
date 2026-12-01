package cm;

import com.baidu.nplatform.comapi.MapItem;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16285h2;
import mp.C16287i;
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

/* JADX INFO: renamed from: cm.d1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2250d1 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f10083a;

    /* JADX INFO: renamed from: b */
    public final String f10084b;

    /* JADX INFO: renamed from: c */
    public final C2247c1 f10085c;

    /* JADX INFO: renamed from: d */
    public final C2244b1 f10086d;

    /* JADX INFO: renamed from: e */
    public final boolean f10087e;

    /* JADX INFO: renamed from: cm.d1$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2250d1> {

        /* JADX INFO: renamed from: a */
        public static final a f10088a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10088a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleRequest", aVar, 5);
            c16285h2.m82291n("flow_id", false);
            c16285h2.m82291n("uid", false);
            c16285h2.m82291n("parameters", false);
            c16285h2.m82291n(MapItem.KEY_EXT, false);
            c16285h2.m82291n("stream", true);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2250d1 deserialize(InterfaceC15834e interfaceC15834e) {
            boolean zMo80912z;
            int i10;
            String str;
            String str2;
            C2247c1 c2247c1;
            C2244b1 c2244b1;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            if (interfaceC15832cMo80893c.mo80902o()) {
                String strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                C2247c1 c2247c2 = (C2247c1) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 2, C2247c1.a.f10073a, null);
                str = strMo80888H;
                c2244b1 = (C2244b1) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 3, C2244b1.a.f10030a, null);
                zMo80912z = interfaceC15832cMo80893c.mo80912z(interfaceC15559f, 4);
                c2247c1 = c2247c2;
                str2 = strMo80888H2;
                i10 = 31;
            } else {
                boolean z10 = true;
                boolean zMo80912z2 = false;
                String strMo80888H3 = null;
                String strMo80888H4 = null;
                C2247c1 c2247c3 = null;
                C2244b1 c2244b2 = null;
                int i11 = 0;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    if (iMo80945g == -1) {
                        z10 = false;
                    } else if (iMo80945g == 0) {
                        strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        i11 |= 1;
                    } else if (iMo80945g == 1) {
                        strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        i11 |= 2;
                    } else if (iMo80945g == 2) {
                        c2247c3 = (C2247c1) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 2, C2247c1.a.f10073a, c2247c3);
                        i11 |= 4;
                    } else if (iMo80945g == 3) {
                        c2244b2 = (C2244b1) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 3, C2244b1.a.f10030a, c2244b2);
                        i11 |= 8;
                    } else {
                        if (iMo80945g != 4) {
                            C14528d0.m75867a(iMo80945g);
                            return null;
                        }
                        zMo80912z2 = interfaceC15832cMo80893c.mo80912z(interfaceC15559f, 4);
                        i11 |= 16;
                    }
                }
                zMo80912z = zMo80912z2;
                i10 = i11;
                str = strMo80888H3;
                str2 = strMo80888H4;
                c2247c1 = c2247c3;
                c2244b1 = c2244b2;
            }
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2250d1(i10, str, str2, c2247c1, c2244b1, zMo80912z, null);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2250d1 c2250d1) {
            interfaceC15835f.getClass();
            c2250d1.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2250d1.m9395a(c2250d1, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{c16360x2, c16360x2, C2247c1.a.f10073a, C2244b1.a.f10030a, C16287i.f85485a};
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

    public /* synthetic */ C2250d1(int i10, String str, String str2, C2247c1 c2247c1, C2244b1 c2244b1, boolean z10, C16340s2 c16340s2) {
        if (15 != (i10 & 15)) {
            C16265d2.m82246a(i10, 15, a.f10088a.getDescriptor());
        }
        this.f10083a = str;
        this.f10084b = str2;
        this.f10085c = c2247c1;
        this.f10086d = c2244b1;
        if ((i10 & 16) == 0) {
            this.f10087e = false;
        } else {
            this.f10087e = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m9395a(C2250d1 c2250d1, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80917F(interfaceC15559f, 0, c2250d1.f10083a);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, c2250d1.f10084b);
        interfaceC15833d.mo80928k(interfaceC15559f, 2, C2247c1.a.f10073a, c2250d1.f10085c);
        interfaceC15833d.mo80928k(interfaceC15559f, 3, C2244b1.a.f10030a, c2250d1.f10086d);
        interfaceC15833d.mo80915C(interfaceC15559f, 4, c2250d1.f10087e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2250d1)) {
            return false;
        }
        C2250d1 c2250d1 = (C2250d1) obj;
        return C15526s.m79938b(this.f10083a, c2250d1.f10083a) && C15526s.m79938b(this.f10084b, c2250d1.f10084b) && C15526s.m79938b(this.f10085c, c2250d1.f10085c) && C15526s.m79938b(this.f10086d, c2250d1.f10086d) && this.f10087e == c2250d1.f10087e;
    }

    public int hashCode() {
        return (((((((this.f10083a.hashCode() * 31) + this.f10084b.hashCode()) * 31) + this.f10085c.hashCode()) * 31) + this.f10086d.hashCode()) * 31) + Boolean.hashCode(this.f10087e);
    }

    public String toString() {
        return "ScheduleRequest(flow_id=" + this.f10083a + ", uid=" + this.f10084b + ", parameters=" + this.f10085c + ", ext=" + this.f10086d + ", stream=" + this.f10087e + ")";
    }

    /* JADX INFO: renamed from: cm.d1$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2250d1> serializer() {
            return a.f10088a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2250d1(String str, String str2, C2247c1 c2247c1, C2244b1 c2244b1, boolean z10) {
        str.getClass();
        str2.getClass();
        c2247c1.getClass();
        c2244b1.getClass();
        this.f10083a = str;
        this.f10084b = str2;
        this.f10085c = c2247c1;
        this.f10086d = c2244b1;
        this.f10087e = z10;
    }
}
