package p680vd;

import ae.C0186f;
import ae.C0195o;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfr;
import com.google.android.gms.internal.ads.ed0;
import com.google.android.gms.internal.ads.mg0;
import java.util.Collections;
import java.util.List;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.d4 */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC19351d4 extends AbstractBinderC19456v1 {

    /* JADX INFO: renamed from: a */
    public ed0 f97774a;

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: A2 */
    public final void mo57207A2(InterfaceC19379i2 interfaceC19379i2) {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: J */
    public final void mo57208J(String str) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: J0 */
    public final float mo57209J0() throws RemoteException {
        return 1.0f;
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: K0 */
    public final boolean mo57210K0() throws RemoteException {
        return false;
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: M0 */
    public final String mo57211M0() {
        return "";
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: N0 */
    public final List mo57212N0() throws RemoteException {
        return Collections.EMPTY_LIST;
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: N1 */
    public final void mo57213N1(String str) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: O2 */
    public final void mo57214O2(zzfr zzfrVar) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: Q */
    public final void mo57215Q(String str) {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: T0 */
    public final void mo57216T0(boolean z10) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: X5 */
    public final void mo57217X5(ed0 ed0Var) throws RemoteException {
        this.f97774a = ed0Var;
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: Z0 */
    public final void mo57218Z0(boolean z10) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: b5 */
    public final void mo57220b5(String str, InterfaceC19071a interfaceC19071a) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: f */
    public final void mo57221f() {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: f0 */
    public final void mo57222f0(float f10) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: g2 */
    public final void mo57223g2(mg0 mg0Var) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: g5 */
    public final void mo57224g5(InterfaceC19071a interfaceC19071a, String str) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: i */
    public final void mo57225i() throws RemoteException {
        C0195o.m904c("The initialization is not processed because MobileAdsSettingsManager is not created successfully.");
        C0186f.f763b.post(new Runnable() { // from class: vd.c4
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f97756a.m93507k();
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m93507k() {
        ed0 ed0Var = this.f97774a;
        if (ed0Var != null) {
            try {
                ed0Var.mo46918A4(Collections.EMPTY_LIST);
            } catch (RemoteException e10) {
                C0195o.m908g("Could not notify onComplete event.", e10);
            }
        }
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: w */
    public final void mo57229w() {
    }
}
