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

/* JADX INFO: renamed from: cm.b1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2244b1 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f10028a;

    /* JADX INFO: renamed from: b */
    public final String f10029b;

    /* JADX INFO: renamed from: cm.b1$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2244b1> {

        /* JADX INFO: renamed from: a */
        public static final a f10030a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10030a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleExt", aVar, 2);
            c16285h2.m82291n("bot_id", false);
            c16285h2.m82291n("caller", true);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2244b1 deserialize(InterfaceC15834e interfaceC15834e) {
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
            return new C2244b1(i10, strMo80888H, strMo80888H2, c16340s2);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2244b1 c2244b1) {
            interfaceC15835f.getClass();
            c2244b1.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2244b1.m9370a(c2244b1, interfaceC15833dMo80921c, interfaceC15559f);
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

    public /* synthetic */ C2244b1(int i10, String str, String str2, C16340s2 c16340s2) {
        if (1 != (i10 & 1)) {
            C16265d2.m82246a(i10, 1, a.f10030a.getDescriptor());
        }
        this.f10028a = str;
        if ((i10 & 2) == 0) {
            this.f10029b = "workflow";
        } else {
            this.f10029b = str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m9370a(C2244b1 c2244b1, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80917F(interfaceC15559f, 0, c2244b1.f10028a);
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 1) && C15526s.m79938b(c2244b1.f10029b, "workflow")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 1, c2244b1.f10029b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2244b1)) {
            return false;
        }
        C2244b1 c2244b1 = (C2244b1) obj;
        return C15526s.m79938b(this.f10028a, c2244b1.f10028a) && C15526s.m79938b(this.f10029b, c2244b1.f10029b);
    }

    public int hashCode() {
        return (this.f10028a.hashCode() * 31) + this.f10029b.hashCode();
    }

    public String toString() {
        return "ScheduleExt(bot_id=" + this.f10028a + ", caller=" + this.f10029b + ")";
    }

    /* JADX INFO: renamed from: cm.b1$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2244b1> serializer() {
            return a.f10030a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2244b1(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f10028a = str;
        this.f10029b = str2;
    }

    public /* synthetic */ C2244b1(String str, String str2, int i10, C15509j c15509j) {
        this(str, (i10 & 2) != 0 ? "workflow" : str2);
    }
}
