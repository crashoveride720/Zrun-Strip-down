package id;

import p438kd.InterfaceC15300e;
import p456ld.C15678a;
import p603rc.C18081q0;
import p603rc.InterfaceC18082r;
import p640tb.AbstractC18809l3;
import p640tb.C18835r;
import p640tb.InterfaceC18754a3;

/* JADX INFO: renamed from: id.a0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14586a0 {

    /* JADX INFO: renamed from: a */
    public a f79854a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15300e f79855b;

    /* JADX INFO: renamed from: id.a0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo75938a();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC15300e m75930a() {
        return (InterfaceC15300e) C15678a.m80393e(this.f79855b);
    }

    /* JADX INFO: renamed from: b */
    public C14612z mo75931b() {
        return C14612z.f79988z;
    }

    /* JADX INFO: renamed from: c */
    public final void m75932c(a aVar, InterfaceC15300e interfaceC15300e) {
        this.f79854a = aVar;
        this.f79855b = interfaceC15300e;
    }

    /* JADX INFO: renamed from: d */
    public final void m75933d() {
        a aVar = this.f79854a;
        if (aVar != null) {
            aVar.mo75938a();
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean mo75934e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo75935f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract C14588b0 mo75936g(InterfaceC18754a3[] interfaceC18754a3Arr, C18081q0 c18081q0, InterfaceC18082r.b bVar, AbstractC18809l3 abstractC18809l3) throws C18835r;

    /* JADX INFO: renamed from: h */
    public void mo75937h(C14612z c14612z) {
    }
}
