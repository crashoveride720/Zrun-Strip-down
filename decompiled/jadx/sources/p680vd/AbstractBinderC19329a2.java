package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.BinderC8945ew;

/* JADX INFO: renamed from: vd.a2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19329a2 extends BinderC8945ew implements InterfaceC19336b2 {
    /* JADX INFO: renamed from: a6 */
    public static InterfaceC19336b2 m93455a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdListener");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19336b2 ? (InterfaceC19336b2) iInterfaceQueryLocalInterface : new C19480z1(iBinder);
    }
}
