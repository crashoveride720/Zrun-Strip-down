package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.BinderC8945ew;

/* JADX INFO: renamed from: vd.x0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19467x0 extends BinderC8945ew implements InterfaceC19473y0 {
    /* JADX INFO: renamed from: a6 */
    public static InterfaceC19473y0 m93630a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19473y0 ? (InterfaceC19473y0) iInterfaceQueryLocalInterface : new C19461w0(iBinder);
    }
}
