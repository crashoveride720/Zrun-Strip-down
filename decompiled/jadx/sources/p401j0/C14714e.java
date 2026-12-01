package p401j0;

import androidx.camera.core.InterfaceC0667d;
import p022b0.C1435x;
import p022b0.EnumC1407q;
import p022b0.EnumC1415s;
import p022b0.EnumC1423u;
import p022b0.InterfaceC1431w;
import p742y.InterfaceC20358y0;

/* JADX INFO: renamed from: j0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C14714e extends C14710a<InterfaceC0667d> {
    public C14714e(int i10, InterfaceC14712c<InterfaceC0667d> interfaceC14712c) {
        super(i10, interfaceC14712c);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: d */
    public void m76418d(InterfaceC0667d interfaceC0667d) {
        if (m76419e(interfaceC0667d.mo160e1())) {
            super.m76397b(interfaceC0667d);
        } else {
            this.f80310d.mo76414a((T) interfaceC0667d);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m76419e(InterfaceC20358y0 interfaceC20358y0) {
        InterfaceC1431w interfaceC1431wM7622a = C1435x.m7622a(interfaceC20358y0);
        return (interfaceC1431wM7622a.mo3171g() == EnumC1415s.LOCKED_FOCUSED || interfaceC1431wM7622a.mo3171g() == EnumC1415s.PASSIVE_FOCUSED) && interfaceC1431wM7622a.mo3174j() == EnumC1407q.CONVERGED && interfaceC1431wM7622a.mo3172h() == EnumC1423u.CONVERGED;
    }
}
