package p730xe;

import com.google.android.gms.appset.zzc;
import com.google.android.gms.common.api.Status;
import ne.C16465c;
import p306ef.C13351j;
import p516oe.C16812o;

/* JADX INFO: renamed from: xe.o */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC20150o extends AbstractBinderC20140e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13351j f99764a;

    public BinderC20150o(C20151p c20151p, C13351j c13351j) {
        this.f99764a = c13351j;
    }

    @Override // p730xe.InterfaceC20141f
    /* JADX INFO: renamed from: p2 */
    public final void mo95343p2(Status status, zzc zzcVar) {
        C16812o.m84112a(status, zzcVar != null ? new C16465c(zzcVar.zzb(), zzcVar.zza()) : null, this.f99764a);
    }
}
