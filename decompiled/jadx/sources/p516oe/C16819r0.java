package p516oe;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C8623a;
import p306ef.C13351j;

/* JADX INFO: renamed from: oe.r0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16819r0 extends AbstractC16810n {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC16810n.a f87187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16819r0(AbstractC16810n.a aVar, Feature[] featureArr, boolean z10, int i10) {
        super(featureArr, z10, i10);
        this.f87187d = aVar;
    }

    @Override // p516oe.AbstractC16810n
    /* JADX INFO: renamed from: b */
    public final void mo84102b(C8623a.b bVar, C13351j c13351j) throws RemoteException {
        this.f87187d.f87166a.accept(bVar, c13351j);
    }
}
