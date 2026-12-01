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

/* JADX INFO: renamed from: cm.c */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2245c {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10031d = {null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.b
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2245c.m9374b();
        }
    })};

    /* JADX INFO: renamed from: a */
    public final String f10032a;

    /* JADX INFO: renamed from: b */
    public final String f10033b;

    /* JADX INFO: renamed from: c */
    public final List<C2248d> f10034c;

    public /* synthetic */ C2245c(int i10, String str, String str2, List list, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f10032a = "";
        } else {
            this.f10032a = str;
        }
        if ((i10 & 2) == 0) {
            this.f10033b = "";
        } else {
            this.f10033b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f10034c = C20803r.m97725l();
        } else {
            this.f10034c = list;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m9374b() {
        return new C16272f(C2248d.a.f10078a);
    }

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ void m9376g(C2245c c2245c, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f10031d;
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2245c.f10032a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2245c.f10032a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c2245c.f10033b, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c2245c.f10033b);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && C15526s.m79938b(c2245c.f10034c, C20803r.m97725l())) {
            return;
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 2, interfaceC20227iArr[2].getValue(), c2245c.f10034c);
    }

    /* JADX INFO: renamed from: d */
    public final List<C2248d> m9377d() {
        return this.f10034c;
    }

    /* JADX INFO: renamed from: e */
    public final String m9378e() {
        return this.f10033b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2245c)) {
            return false;
        }
        C2245c c2245c = (C2245c) obj;
        return C15526s.m79938b(this.f10032a, c2245c.f10032a) && C15526s.m79938b(this.f10033b, c2245c.f10033b) && C15526s.m79938b(this.f10034c, c2245c.f10034c);
    }

    /* JADX INFO: renamed from: f */
    public final String m9379f() {
        return this.f10032a;
    }

    public int hashCode() {
        return (((this.f10032a.hashCode() * 31) + this.f10033b.hashCode()) * 31) + this.f10034c.hashCode();
    }

    public String toString() {
        return "AlarmContentModel(operate=" + this.f10032a + ", message=" + this.f10033b + ", data=" + this.f10034c + ")";
    }

    /* JADX INFO: renamed from: cm.c$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2245c> serializer() {
            return a.f10035a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2245c() {
        this((String) null, (String) null, (List) null, 7, (C15509j) null);
    }

    public C2245c(String str, String str2, List<C2248d> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f10032a = str;
        this.f10033b = str2;
        this.f10034c = list;
    }

    public /* synthetic */ C2245c(String str, String str2, List list, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? C20803r.m97725l() : list);
    }
}
