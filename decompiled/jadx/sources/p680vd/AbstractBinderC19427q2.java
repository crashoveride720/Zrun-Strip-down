package p680vd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.q2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19427q2 extends BinderC8945ew implements InterfaceC19433r2 {
    public AbstractBinderC19427q2() {
        super("com.google.android.gms.ads.internal.client.IOutOfContextTester");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        String string = parcel.readString();
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
        InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
        C8983fw.m49470h(parcel);
        mo54609y2(string, interfaceC19071aM92461X, interfaceC19071aM92461X2);
        parcel2.writeNoException();
        return true;
    }
}
