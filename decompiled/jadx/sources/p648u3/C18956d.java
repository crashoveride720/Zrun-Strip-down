package p648u3;

import p472m3.C15903z;
import p472m3.InterfaceC15891q;
import p631t2.C18598a;

/* JADX INFO: renamed from: u3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C18956d extends C15903z {

    /* JADX INFO: renamed from: b */
    public final long f96356b;

    public C18956d(InterfaceC15891q interfaceC15891q, long j10) {
        super(interfaceC15891q);
        C18598a.m90012a(interfaceC15891q.getPosition() >= j10);
        this.f96356b = j10;
    }

    @Override // p472m3.C15903z, p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: f */
    public long mo81221f() {
        return super.mo81221f() - this.f96356b;
    }

    @Override // p472m3.C15903z, p472m3.InterfaceC15891q
    public long getLength() {
        return super.getLength() - this.f96356b;
    }

    @Override // p472m3.C15903z, p472m3.InterfaceC15891q
    public long getPosition() {
        return super.getPosition() - this.f96356b;
    }
}
