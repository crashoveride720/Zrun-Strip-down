package p680vd;

import ae.C0186f;
import ae.C0195o;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.Objects;

/* JADX INFO: renamed from: vd.y3 */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC19476y3 extends AbstractBinderC19401m0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC19482z3 f97914a;

    public /* synthetic */ BinderC19476y3(BinderC19482z3 binderC19482z3, byte[] bArr) {
        Objects.requireNonNull(binderC19482z3);
        this.f97914a = binderC19482z3;
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: G0 */
    public final String mo57477G0() throws RemoteException {
        return null;
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: H0 */
    public final String mo57478H0() throws RemoteException {
        return null;
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: e */
    public final boolean mo57479e() throws RemoteException {
        return false;
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: g4 */
    public final void mo57480g4(zzm zzmVar, int i10) throws RemoteException {
        C0195o.m904c("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        C0186f.f763b.post(new RunnableC19470x3(this));
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: l4 */
    public final void mo57481l4(zzm zzmVar) throws RemoteException {
        mo57480g4(zzmVar, 1);
    }
}
