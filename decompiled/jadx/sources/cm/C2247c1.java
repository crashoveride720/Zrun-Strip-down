package cm;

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

/* JADX INFO: renamed from: cm.c1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2247c1 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f10071a;

    /* JADX INFO: renamed from: b */
    public final String f10072b;

    /* JADX INFO: renamed from: cm.c1$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2247c1> {

        /* JADX INFO: renamed from: a */
        public static final a f10073a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10073a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleParameters", aVar, 2);
            c16285h2.m82291n("AGENT_USER_INPUT", false);
            c16285h2.m82291n("bind_id", false);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2247c1 deserialize(InterfaceC15834e interfaceC15834e) {
            String strMo80888H;
            String strMo80888H2;
            int i10;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            C16340s2 c16340s2 = null;
            if (interfaceC15832cMo80893c.mo80902o()) {
                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                i10 = 3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                strMo80888H = null;
                String strMo80888H3 = null;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    if (iMo80945g == -1) {
                        z10 = false;
                    } else if (iMo80945g == 0) {
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        i11 |= 1;
                    } else {
                        if (iMo80945g != 1) {
                            C14528d0.m75867a(iMo80945g);
                            return null;
                        }
                        strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        i11 |= 2;
                    }
                }
                strMo80888H2 = strMo80888H3;
                i10 = i11;
            }
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2247c1(i10, strMo80888H, strMo80888H2, c16340s2);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2247c1 c2247c1) {
            interfaceC15835f.getClass();
            c2247c1.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2247c1.m9383a(c2247c1, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{c16360x2, c16360x2};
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

    public /* synthetic */ C2247c1(int i10, String str, String str2, C16340s2 c16340s2) {
        if (3 != (i10 & 3)) {
            C16265d2.m82246a(i10, 3, a.f10073a.getDescriptor());
        }
        this.f10071a = str;
        this.f10072b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m9383a(C2247c1 c2247c1, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80917F(interfaceC15559f, 0, c2247c1.f10071a);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, c2247c1.f10072b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2247c1)) {
            return false;
        }
        C2247c1 c2247c1 = (C2247c1) obj;
        return C15526s.m79938b(this.f10071a, c2247c1.f10071a) && C15526s.m79938b(this.f10072b, c2247c1.f10072b);
    }

    public int hashCode() {
        return (this.f10071a.hashCode() * 31) + this.f10072b.hashCode();
    }

    public String toString() {
        return "ScheduleParameters(AGENT_USER_INPUT=" + this.f10071a + ", bind_id=" + this.f10072b + ")";
    }

    /* JADX INFO: renamed from: cm.c1$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2247c1> serializer() {
            return a.f10073a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2247c1(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f10071a = str;
        this.f10072b = str2;
    }
}
