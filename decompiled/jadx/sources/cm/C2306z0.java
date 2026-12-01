package cm;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16272f;
import mp.C16340s2;
import no.InterfaceC16556a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: renamed from: cm.z0 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2306z0 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10378d = {null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.y0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2306z0.m9635b();
        }
    })};

    /* JADX INFO: renamed from: a */
    public final String f10379a;

    /* JADX INFO: renamed from: b */
    public final String f10380b;

    /* JADX INFO: renamed from: c */
    public final List<C2241a1> f10381c;

    public /* synthetic */ C2306z0(int i10, String str, String str2, List list, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f10379a = "";
        } else {
            this.f10379a = str;
        }
        if ((i10 & 2) == 0) {
            this.f10380b = "";
        } else {
            this.f10380b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f10381c = C20803r.m97725l();
        } else {
            this.f10381c = list;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m9635b() {
        return new C16272f(C2241a1.a.f10023a);
    }

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ void m9637g(C2306z0 c2306z0, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f10378d;
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2306z0.f10379a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2306z0.f10379a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c2306z0.f10380b, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c2306z0.f10380b);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && C15526s.m79938b(c2306z0.f10381c, C20803r.m97725l())) {
            return;
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 2, interfaceC20227iArr[2].getValue(), c2306z0.f10381c);
    }

    /* JADX INFO: renamed from: d */
    public final List<C2241a1> m9638d() {
        return this.f10381c;
    }

    /* JADX INFO: renamed from: e */
    public final String m9639e() {
        return this.f10380b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2306z0)) {
            return false;
        }
        C2306z0 c2306z0 = (C2306z0) obj;
        return C15526s.m79938b(this.f10379a, c2306z0.f10379a) && C15526s.m79938b(this.f10380b, c2306z0.f10380b) && C15526s.m79938b(this.f10381c, c2306z0.f10381c);
    }

    /* JADX INFO: renamed from: f */
    public final String m9640f() {
        return this.f10379a;
    }

    public int hashCode() {
        return (((this.f10379a.hashCode() * 31) + this.f10380b.hashCode()) * 31) + this.f10381c.hashCode();
    }

    public String toString() {
        return "ScheduleContentModel(operate=" + this.f10379a + ", message=" + this.f10380b + ", data=" + this.f10381c + ")";
    }

    /* JADX INFO: renamed from: cm.z0$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2306z0> serializer() {
            return a.f10382a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2306z0() {
        this((String) null, (String) null, (List) null, 7, (C15509j) null);
    }

    public C2306z0(String str, String str2, List<C2241a1> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f10379a = str;
        this.f10380b = str2;
        this.f10381c = list;
    }

    public /* synthetic */ C2306z0(String str, String str2, List list, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? C20803r.m97725l() : list);
    }
}
