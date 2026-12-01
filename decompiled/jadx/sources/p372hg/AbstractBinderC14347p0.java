package p372hg;

import android.os.Bundle;
import android.util.Log;
import gg.AbstractBinderC13950d;

/* JADX INFO: renamed from: hg.p0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC14347p0 extends AbstractBinderC13950d {
    public /* synthetic */ AbstractBinderC14347p0(C14349q0 c14349q0) {
    }

    /* JADX INFO: renamed from: H0 */
    public abstract void mo61630H0();

    /* JADX INFO: renamed from: I0 */
    public abstract void mo61631I0();

    /* JADX INFO: renamed from: J0 */
    public abstract void mo61632J0();

    /* JADX INFO: renamed from: L0 */
    public abstract void mo61633L0();

    @Override // gg.InterfaceC13951e
    /* JADX INFO: renamed from: V */
    public final void mo73782V(Bundle bundle) {
        int i10 = bundle.getInt("statusCode", 9270);
        if (i10 == 9281) {
            Log.i("HpoaClientImpl", "onStateChange: HPOA_SERVICE_NO_OP");
            return;
        }
        if (i10 == 9282) {
            mo61637j();
            return;
        }
        switch (i10) {
            case 9271:
                mo61633L0();
                break;
            case 9272:
                mo61630H0();
                break;
            case 9273:
                mo61631I0();
                break;
            case 9274:
                zzc();
                break;
            case 9275:
                mo61632J0();
                break;
            case 9276:
                mo61636i();
                break;
            case 9277:
                mo61635e();
                break;
            default:
                mo61634c(i10);
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo61634c(int i10);

    /* JADX INFO: renamed from: e */
    public abstract void mo61635e();

    /* JADX INFO: renamed from: i */
    public abstract void mo61636i();

    /* JADX INFO: renamed from: j */
    public abstract void mo61637j();

    public abstract void zzc();
}
