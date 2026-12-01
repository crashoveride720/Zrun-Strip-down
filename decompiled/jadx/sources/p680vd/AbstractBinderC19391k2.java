package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.BinderC8945ew;

/* JADX INFO: renamed from: vd.k2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19391k2 extends BinderC8945ew implements InterfaceC19397l2 {
    /* JADX INFO: renamed from: a6 */
    public static InterfaceC19397l2 m93560a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19397l2 ? (InterfaceC19397l2) iInterfaceQueryLocalInterface : new C19385j2(iBinder);
    }
}
