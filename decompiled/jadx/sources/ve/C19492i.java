package ve;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p782ze.C21224a;
import p782ze.C21238o;

/* JADX INFO: renamed from: ve.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C19492i extends C21224a implements IInterface {
    public C19492i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    /* JADX INFO: renamed from: n1 */
    public final InterfaceC19071a m93646n1(InterfaceC19071a interfaceC19071a, String str, int i10, InterfaceC19071a interfaceC19071a2) throws RemoteException {
        Parcel parcelM99032X = m99032X();
        C21238o.m99052b(parcelM99032X, interfaceC19071a);
        parcelM99032X.writeString(str);
        parcelM99032X.writeInt(i10);
        C21238o.m99052b(parcelM99032X, interfaceC19071a2);
        Parcel parcelM99031P = m99031P(3, parcelM99032X);
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM99031P.readStrongBinder());
        parcelM99031P.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: z0 */
    public final InterfaceC19071a m93647z0(InterfaceC19071a interfaceC19071a, String str, int i10, InterfaceC19071a interfaceC19071a2) throws RemoteException {
        Parcel parcelM99032X = m99032X();
        C21238o.m99052b(parcelM99032X, interfaceC19071a);
        parcelM99032X.writeString(str);
        parcelM99032X.writeInt(i10);
        C21238o.m99052b(parcelM99032X, interfaceC19071a2);
        Parcel parcelM99031P = m99031P(2, parcelM99032X);
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM99031P.readStrongBinder());
        parcelM99031P.recycle();
        return interfaceC19071aM92461X;
    }
}
