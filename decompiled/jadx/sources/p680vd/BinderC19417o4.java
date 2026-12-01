package p680vd;

import com.google.android.gms.ads.internal.client.zze;
import p515od.AbstractC16752e;

/* JADX INFO: renamed from: vd.o4 */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC19417o4 extends AbstractBinderC19383j0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC16752e f97860a;

    /* JADX INFO: renamed from: b */
    public final Object f97861b;

    public BinderC19417o4(AbstractC16752e abstractC16752e, Object obj) {
        this.f97860a = abstractC16752e;
        this.f97861b = obj;
    }

    @Override // p680vd.InterfaceC19389k0
    /* JADX INFO: renamed from: d5 */
    public final void mo52277d5(zze zzeVar) {
        AbstractC16752e abstractC16752e = this.f97860a;
        if (abstractC16752e != null) {
            abstractC16752e.mo9348a(zzeVar.zzb());
        }
    }

    @Override // p680vd.InterfaceC19389k0
    /* JADX INFO: renamed from: k */
    public final void mo52278k() {
        Object obj;
        AbstractC16752e abstractC16752e = this.f97860a;
        if (abstractC16752e == null || (obj = this.f97861b) == null) {
            return;
        }
        abstractC16752e.mo9349b(obj);
    }
}
