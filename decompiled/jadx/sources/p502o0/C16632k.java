package p502o0;

import p022b0.C1434w2;
import p022b0.EnumC1403p;
import p022b0.EnumC1407q;
import p022b0.EnumC1411r;
import p022b0.EnumC1415s;
import p022b0.EnumC1419t;
import p022b0.EnumC1423u;
import p022b0.EnumC1427v;
import p022b0.InterfaceC1431w;
import p614rp.C18248r0;

/* JADX INFO: renamed from: o0.k */
/* JADX INFO: loaded from: classes.dex */
public class C16632k implements InterfaceC1431w {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1431w f86479a;

    /* JADX INFO: renamed from: b */
    public final C1434w2 f86480b;

    /* JADX INFO: renamed from: c */
    public final long f86481c;

    public C16632k(InterfaceC1431w interfaceC1431w, C1434w2 c1434w2, long j10) {
        this.f86479a = interfaceC1431w;
        this.f86480b = c1434w2;
        this.f86481c = j10;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: b */
    public C1434w2 mo3166b() {
        return this.f86480b;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: c */
    public EnumC1427v mo3167c() {
        InterfaceC1431w interfaceC1431w = this.f86479a;
        return interfaceC1431w != null ? interfaceC1431w.mo3167c() : EnumC1427v.UNKNOWN;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: d */
    public EnumC1419t mo3168d() {
        InterfaceC1431w interfaceC1431w = this.f86479a;
        return interfaceC1431w != null ? interfaceC1431w.mo3168d() : EnumC1419t.UNKNOWN;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: f */
    public EnumC1403p mo3170f() {
        InterfaceC1431w interfaceC1431w = this.f86479a;
        return interfaceC1431w != null ? interfaceC1431w.mo3170f() : EnumC1403p.UNKNOWN;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: g */
    public EnumC1415s mo3171g() {
        InterfaceC1431w interfaceC1431w = this.f86479a;
        return interfaceC1431w != null ? interfaceC1431w.mo3171g() : EnumC1415s.UNKNOWN;
    }

    @Override // p022b0.InterfaceC1431w
    public long getTimestamp() {
        InterfaceC1431w interfaceC1431w = this.f86479a;
        if (interfaceC1431w != null) {
            return interfaceC1431w.getTimestamp();
        }
        long j10 = this.f86481c;
        if (j10 != -1) {
            return j10;
        }
        C18248r0.m88772a("No timestamp is available.");
        return 0L;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: h */
    public EnumC1423u mo3172h() {
        InterfaceC1431w interfaceC1431w = this.f86479a;
        return interfaceC1431w != null ? interfaceC1431w.mo3172h() : EnumC1423u.UNKNOWN;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: i */
    public EnumC1411r mo3173i() {
        InterfaceC1431w interfaceC1431w = this.f86479a;
        return interfaceC1431w != null ? interfaceC1431w.mo3173i() : EnumC1411r.UNKNOWN;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: j */
    public EnumC1407q mo3174j() {
        InterfaceC1431w interfaceC1431w = this.f86479a;
        return interfaceC1431w != null ? interfaceC1431w.mo3174j() : EnumC1407q.UNKNOWN;
    }

    public C16632k(C1434w2 c1434w2, long j10) {
        this(null, c1434w2, j10);
    }

    public C16632k(C1434w2 c1434w2, InterfaceC1431w interfaceC1431w) {
        this(interfaceC1431w, c1434w2, -1L);
    }
}
