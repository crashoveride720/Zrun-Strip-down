package p405j4;

import android.util.SparseArray;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;

/* JADX INFO: renamed from: j4.t */
/* JADX INFO: loaded from: classes.dex */
public final class C14754t implements InterfaceC15893r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15893r f80384a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14753s.a f80385b;

    /* JADX INFO: renamed from: c */
    public final SparseArray<C14756v> f80386c = new SparseArray<>();

    /* JADX INFO: renamed from: d */
    public boolean f80387d;

    public C14754t(InterfaceC15893r interfaceC15893r, InterfaceC14753s.a aVar) {
        this.f80384a = interfaceC15893r;
        this.f80385b = aVar;
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: j */
    public void mo72500j() {
        this.f80384a.mo72500j();
        if (this.f80387d) {
            for (int i10 = 0; i10 < this.f80386c.size(); i10++) {
                this.f80386c.valueAt(i10).m76500k(true);
            }
        }
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: l */
    public InterfaceC15888o0 mo72503l(int i10, int i11) {
        if (i11 != 3) {
            this.f80387d = true;
            return this.f80384a.mo72503l(i10, i11);
        }
        C14756v c14756v = this.f80386c.get(i10);
        if (c14756v != null) {
            return c14756v;
        }
        C14756v c14756v2 = new C14756v(this.f80384a.mo72503l(i10, i11), this.f80385b);
        this.f80386c.put(i10, c14756v2);
        return c14756v2;
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: u */
    public void mo72505u(InterfaceC15878j0 interfaceC15878j0) {
        this.f80384a.mo72505u(interfaceC15878j0);
    }
}
