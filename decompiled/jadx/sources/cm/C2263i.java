package cm;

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

/* JADX INFO: renamed from: cm.i */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2263i {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10143f = {null, null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.h
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2263i.m9447b();
        }
    }), null};

    /* JADX INFO: renamed from: a */
    public final String f10144a;

    /* JADX INFO: renamed from: b */
    public final String f10145b;

    /* JADX INFO: renamed from: c */
    public final int f10146c;

    /* JADX INFO: renamed from: d */
    public final List<String> f10147d;

    /* JADX INFO: renamed from: e */
    public final String f10148e;

    public /* synthetic */ C2263i(int i10, String str, String str2, int i11, List list, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f10144a = "";
        } else {
            this.f10144a = str;
        }
        if ((i10 & 2) == 0) {
            this.f10145b = "";
        } else {
            this.f10145b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f10146c = 0;
        } else {
            this.f10146c = i11;
        }
        if ((i10 & 8) == 0) {
            this.f10147d = C20803r.m97725l();
        } else {
            this.f10147d = list;
        }
        if ((i10 & 16) == 0) {
            this.f10148e = "";
        } else {
            this.f10148e = str3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m9447b() {
        return new C16272f(C16360x2.f85588a);
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ void m9449e(C2263i c2263i, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f10143f;
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2263i.f10144a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2263i.f10144a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c2263i.f10145b, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c2263i.f10145b);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || c2263i.f10146c != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 2, c2263i.f10146c);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(c2263i.f10147d, C20803r.m97725l())) {
            interfaceC15833d.mo80928k(interfaceC15559f, 3, interfaceC20227iArr[3].getValue(), c2263i.f10147d);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && C15526s.m79938b(c2263i.f10148e, "")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 4, c2263i.f10148e);
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m9450d() {
        return this.f10147d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2263i)) {
            return false;
        }
        C2263i c2263i = (C2263i) obj;
        return C15526s.m79938b(this.f10144a, c2263i.f10144a) && C15526s.m79938b(this.f10145b, c2263i.f10145b) && this.f10146c == c2263i.f10146c && C15526s.m79938b(this.f10147d, c2263i.f10147d) && C15526s.m79938b(this.f10148e, c2263i.f10148e);
    }

    public int hashCode() {
        return (((((((this.f10144a.hashCode() * 31) + this.f10145b.hashCode()) * 31) + Integer.hashCode(this.f10146c)) * 31) + this.f10147d.hashCode()) * 31) + this.f10148e.hashCode();
    }

    public String toString() {
        return "AudioToTextModel(corpusNo=" + this.f10144a + ", errMsg=" + this.f10145b + ", errNo=" + this.f10146c + ", result=" + this.f10147d + ", sn=" + this.f10148e + ")";
    }

    /* JADX INFO: renamed from: cm.i$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2263i> serializer() {
            return a.f10149a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2263i() {
        this((String) null, (String) null, 0, (List) null, (String) null, 31, (C15509j) null);
    }

    public C2263i(String str, String str2, int i10, List<String> list, String str3) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        this.f10144a = str;
        this.f10145b = str2;
        this.f10146c = i10;
        this.f10147d = list;
        this.f10148e = str3;
    }

    public /* synthetic */ C2263i(String str, String str2, int i10, List list, String str3, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? C20803r.m97725l() : list, (i11 & 16) != 0 ? "" : str3);
    }
}
