package p336fl;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16272f;
import mp.C16340s2;
import mp.C16360x2;
import no.InterfaceC16556a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: renamed from: fl.j */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C13744j {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f76610e = {null, null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: fl.i
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13744j.m73155b();
        }
    })};

    /* JADX INFO: renamed from: a */
    public final int f76611a;

    /* JADX INFO: renamed from: b */
    public final boolean f76612b;

    /* JADX INFO: renamed from: c */
    public final String f76613c;

    /* JADX INFO: renamed from: d */
    public final List<C13742h> f76614d;

    public /* synthetic */ C13744j(int i10, int i11, boolean z10, String str, List list, C16340s2 c16340s2) {
        this.f76611a = (i10 & 1) == 0 ? -1 : i11;
        if ((i10 & 2) == 0) {
            this.f76612b = false;
        } else {
            this.f76612b = z10;
        }
        if ((i10 & 4) == 0) {
            this.f76613c = null;
        } else {
            this.f76613c = str;
        }
        if ((i10 & 8) == 0) {
            this.f76614d = C20803r.m97725l();
        } else {
            this.f76614d = list;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m73155b() {
        return new C16272f(C13742h.a.f76609a);
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ void m73157f(C13744j c13744j, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f76610e;
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || c13744j.f76611a != -1) {
            interfaceC15833d.mo80932o(interfaceC15559f, 0, c13744j.f76611a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || c13744j.f76612b) {
            interfaceC15833d.mo80915C(interfaceC15559f, 1, c13744j.f76612b);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || c13744j.f76613c != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, c13744j.f76613c);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && C15526s.m79938b(c13744j.f76614d, C20803r.m97725l())) {
            return;
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 3, interfaceC20227iArr[3].getValue(), c13744j.f76614d);
    }

    /* JADX INFO: renamed from: d */
    public final List<C13742h> m73158d() {
        return this.f76614d;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m73159e() {
        return this.f76612b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13744j)) {
            return false;
        }
        C13744j c13744j = (C13744j) obj;
        return this.f76611a == c13744j.f76611a && this.f76612b == c13744j.f76612b && C15526s.m79938b(this.f76613c, c13744j.f76613c) && C15526s.m79938b(this.f76614d, c13744j.f76614d);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f76611a) * 31) + Boolean.hashCode(this.f76612b)) * 31;
        String str = this.f76613c;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f76614d.hashCode();
    }

    public String toString() {
        return "CtTranslateListResponse(code=" + this.f76611a + ", success=" + this.f76612b + ", message=" + this.f76613c + ", data=" + this.f76614d + ")";
    }

    /* JADX INFO: renamed from: fl.j$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C13744j> serializer() {
            return a.f76615a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C13744j() {
        this(0, false, (String) null, (List) null, 15, (C15509j) null);
    }

    public C13744j(int i10, boolean z10, String str, List<C13742h> list) {
        list.getClass();
        this.f76611a = i10;
        this.f76612b = z10;
        this.f76613c = str;
        this.f76614d = list;
    }

    public /* synthetic */ C13744j(int i10, boolean z10, String str, List list, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? -1 : i10, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? C20803r.m97725l() : list);
    }
}
