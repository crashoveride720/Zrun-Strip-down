package p658ue;

import android.os.IBinder;
import android.os.IInterface;
import p782ze.BinderC21237n;

/* JADX INFO: renamed from: ue.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC19071a extends IInterface {

    /* JADX INFO: renamed from: ue.a$a */
    public static abstract class a extends BinderC21237n implements InterfaceC19071a {
        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        /* JADX INFO: renamed from: X */
        public static InterfaceC19071a m92461X(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof InterfaceC19071a ? (InterfaceC19071a) iInterfaceQueryLocalInterface : new C19074d(iBinder);
        }
    }
}
