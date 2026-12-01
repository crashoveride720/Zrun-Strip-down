package p680vd;

import android.os.RemoteException;

/* JADX INFO: renamed from: vd.q3 */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC19428q3 extends AbstractBinderC19349d2 {

    /* JADX INFO: renamed from: a */
    public final String f97866a;

    /* JADX INFO: renamed from: b */
    public final String f97867b;

    public BinderC19428q3(String str, String str2) {
        this.f97866a = str;
        this.f97867b = str2;
    }

    @Override // p680vd.InterfaceC19355e2
    /* JADX INFO: renamed from: G0 */
    public final String mo93477G0() throws RemoteException {
        return this.f97867b;
    }

    @Override // p680vd.InterfaceC19355e2
    /* JADX INFO: renamed from: i */
    public final String mo93478i() throws RemoteException {
        return this.f97866a;
    }
}
