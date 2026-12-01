package p774z5;

import androidx.lifecycle.C1014a0;
import p407j6.C14777d;
import p748y5.InterfaceC20545m;

/* JADX INFO: renamed from: z5.c */
/* JADX INFO: loaded from: classes.dex */
public class C21075c implements InterfaceC20545m {

    /* JADX INFO: renamed from: c */
    public final C1014a0<InterfaceC20545m.b> f102411c = new C1014a0<>();

    /* JADX INFO: renamed from: d */
    public final C14777d<InterfaceC20545m.b.c> f102412d = C14777d.m76606t();

    public C21075c() {
        m98427a(InterfaceC20545m.f101190b);
    }

    /* JADX INFO: renamed from: a */
    public void m98427a(InterfaceC20545m.b bVar) {
        this.f102411c.postValue(bVar);
        if (bVar instanceof InterfaceC20545m.b.c) {
            this.f102412d.mo76596p((InterfaceC20545m.b.c) bVar);
        } else if (bVar instanceof InterfaceC20545m.b.a) {
            this.f102412d.mo76597q(((InterfaceC20545m.b.a) bVar).m96949a());
        }
    }
}
