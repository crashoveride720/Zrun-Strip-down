package p352gj;

import p490n6.C16412h0;

/* JADX INFO: renamed from: gj.i */
/* JADX INFO: loaded from: classes2.dex */
public class C14014i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14018m f77531a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14008c f77532b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14015j f77533c;

    /* JADX INFO: renamed from: d */
    public int f77534d;

    public C14014i(InterfaceC14018m interfaceC14018m, InterfaceC14008c interfaceC14008c, InterfaceC14015j interfaceC14015j) {
        if (interfaceC14018m == null || interfaceC14008c == null || interfaceC14015j == null) {
            C16412h0.m82600a("executor/reader/callbacks 均不得为 null");
            throw null;
        }
        this.f77531a = interfaceC14018m;
        this.f77532b = interfaceC14008c;
        this.f77533c = interfaceC14015j;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m73953a() {
        if (!this.f77532b.mo73939a()) {
            C14010e.m73947d("[CtkdBondHelper]", "checkAndBond: BluetoothDevice is null");
            this.f77533c.onDeviceUnavailable();
            return;
        }
        int iPairConnectedState = this.f77531a.pairConnectedState();
        C14010e.m73946c("[CtkdBondHelper]", "checkAndBond: pairConnectedState = " + iPairConnectedState + ", activeBondCount = " + this.f77534d);
        if (iPairConnectedState != 2) {
            int i10 = this.f77534d;
            if (i10 < 6) {
                this.f77534d = i10 + 1;
                this.f77531a.createBond(1);
            }
        } else {
            this.f77534d = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m73954b() {
        this.f77534d = 0;
    }
}
