package cc;

import p456ld.C15678a;
import p754yb.C20599r;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: cc.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C2164c extends C20599r {

    /* JADX INFO: renamed from: b */
    public final long f9834b;

    public C2164c(InterfaceC20590i interfaceC20590i, long j10) {
        super(interfaceC20590i);
        C15678a.m80389a(interfaceC20590i.getPosition() >= j10);
        this.f9834b = j10;
    }

    @Override // p754yb.C20599r, p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: f */
    public long mo9212f() {
        return super.mo9212f() - this.f9834b;
    }

    @Override // p754yb.C20599r, p754yb.InterfaceC20590i
    public long getLength() {
        return super.getLength() - this.f9834b;
    }

    @Override // p754yb.C20599r, p754yb.InterfaceC20590i
    public long getPosition() {
        return super.getPosition() - this.f9834b;
    }
}
