package p680vd;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.cd0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import td.InterfaceC18877b;
import td.InterfaceC18878c;

/* JADX INFO: renamed from: vd.n3 */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC19410n3 extends cd0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19416o3 f97841a;

    public /* synthetic */ BinderC19410n3(C19416o3 c19416o3, byte[] bArr) {
        Objects.requireNonNull(c19416o3);
        this.f97841a = c19416o3;
    }

    @Override // com.google.android.gms.internal.ads.ed0
    /* JADX INFO: renamed from: A4 */
    public final void mo46918A4(List list) throws RemoteException {
        int i10;
        ArrayList arrayList;
        C19416o3 c19416o3 = this.f97841a;
        synchronized (c19416o3.m93575n()) {
            c19416o3.m93577p(false);
            c19416o3.m93578q(true);
            arrayList = new ArrayList(c19416o3.m93576o());
            c19416o3.m93576o().clear();
        }
        InterfaceC18877b interfaceC18877bM93562a = C19416o3.m93562a(list);
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((InterfaceC18878c) arrayList.get(i10)).mo9332a(interfaceC18877bM93562a);
        }
    }
}
