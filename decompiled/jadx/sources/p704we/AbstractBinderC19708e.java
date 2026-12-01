package p704we;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: we.e */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC19708e extends BinderC19705b implements InterfaceC19709f {
    /* JADX INFO: renamed from: P */
    public static InterfaceC19709f m94219P(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19709f ? (InterfaceC19709f) iInterfaceQueryLocalInterface : new C19707d(iBinder);
    }
}
