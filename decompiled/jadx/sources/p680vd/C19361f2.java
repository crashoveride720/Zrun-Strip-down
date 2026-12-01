package p680vd;

import ae.C0195o;
import android.os.RemoteException;

/* JADX INFO: renamed from: vd.f2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19361f2 {

    /* JADX INFO: renamed from: a */
    public final String f97793a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19355e2 f97794b;

    public C19361f2(InterfaceC19355e2 interfaceC19355e2) {
        String strMo93478i;
        this.f97794b = interfaceC19355e2;
        try {
            strMo93478i = interfaceC19355e2.mo93478i();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            strMo93478i = null;
        }
        this.f97793a = strMo93478i;
    }

    public final String toString() {
        return this.f97793a;
    }
}
