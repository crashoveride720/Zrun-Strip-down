package p680vd;

import ae.C0186f;
import ae.C0195o;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.bn0;
import com.google.android.gms.internal.ads.dn0;
import com.google.android.gms.internal.ads.hn0;
import com.google.android.gms.internal.ads.ln0;
import com.google.android.gms.internal.ads.mn0;
import com.google.android.gms.internal.ads.zzcea;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.g4 */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC19369g4 extends dn0 {
    /* JADX INFO: renamed from: b6 */
    public static void m93526b6(final ln0 ln0Var) {
        C0195o.m904c("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        C0186f.f763b.post(new Runnable() { // from class: vd.f4
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                ln0 ln0Var2 = ln0Var;
                if (ln0Var2 != null) {
                    try {
                        ln0Var2.mo50164c(1);
                    } catch (RemoteException e10) {
                        C0195o.m910i("#007 Could not call remote method.", e10);
                    }
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: B2 */
    public final void mo48777B2(InterfaceC19415o2 interfaceC19415o2) {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: C2 */
    public final void mo48778C2(InterfaceC19071a interfaceC19071a, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: G0 */
    public final Bundle mo48779G0() throws RemoteException {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: G5 */
    public final void mo48780G5(boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: H0 */
    public final boolean mo48781H0() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: J0 */
    public final bn0 mo48782J0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: K0 */
    public final InterfaceC19457v2 mo47862K0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: L0 */
    public final String mo48783L0() throws RemoteException {
        return "";
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: M0 */
    public final String mo48784M0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: Q5 */
    public final void mo48785Q5(InterfaceC19397l2 interfaceC19397l2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: T3 */
    public final void mo47863T3(hn0 hn0Var) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: T4 */
    public final void mo48786T4(long j10) {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: e1 */
    public final void mo47864e1(zzm zzmVar, ln0 ln0Var) throws RemoteException {
        m93526b6(ln0Var);
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: g */
    public final long mo48787g() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: n0 */
    public final void mo47865n0(InterfaceC19071a interfaceC19071a) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: o3 */
    public final void mo48788o3(mn0 mn0Var) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: p3 */
    public final void mo48789p3(zzcea zzceaVar) {
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: t1 */
    public final void mo47866t1(zzm zzmVar, ln0 ln0Var) throws RemoteException {
        m93526b6(ln0Var);
    }
}
