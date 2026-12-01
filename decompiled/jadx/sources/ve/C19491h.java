package ve;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p782ze.C21224a;
import p782ze.C21238o;

/* JADX INFO: renamed from: ve.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C19491h extends C21224a implements IInterface {
    public C19491h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    /* JADX INFO: renamed from: L0 */
    public final int m93639L0() throws RemoteException {
        Parcel parcelM99031P = m99031P(6, m99032X());
        int i10 = parcelM99031P.readInt();
        parcelM99031P.recycle();
        return i10;
    }

    /* JADX INFO: renamed from: R1 */
    public final InterfaceC19071a m93640R1(InterfaceC19071a interfaceC19071a, String str, int i10) throws RemoteException {
        Parcel parcelM99032X = m99032X();
        C21238o.m99052b(parcelM99032X, interfaceC19071a);
        parcelM99032X.writeString(str);
        parcelM99032X.writeInt(i10);
        Parcel parcelM99031P = m99031P(4, parcelM99032X);
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM99031P.readStrongBinder());
        parcelM99031P.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: b2 */
    public final int m93641b2(InterfaceC19071a interfaceC19071a, String str, boolean z10) throws RemoteException {
        Parcel parcelM99032X = m99032X();
        C21238o.m99052b(parcelM99032X, interfaceC19071a);
        parcelM99032X.writeString(str);
        parcelM99032X.writeInt(z10 ? 1 : 0);
        Parcel parcelM99031P = m99031P(5, parcelM99032X);
        int i10 = parcelM99031P.readInt();
        parcelM99031P.recycle();
        return i10;
    }

    /* JADX INFO: renamed from: n1 */
    public final int m93642n1(InterfaceC19071a interfaceC19071a, String str, boolean z10) throws RemoteException {
        Parcel parcelM99032X = m99032X();
        C21238o.m99052b(parcelM99032X, interfaceC19071a);
        parcelM99032X.writeString(str);
        parcelM99032X.writeInt(z10 ? 1 : 0);
        Parcel parcelM99031P = m99031P(3, parcelM99032X);
        int i10 = parcelM99031P.readInt();
        parcelM99031P.recycle();
        return i10;
    }

    /* JADX INFO: renamed from: o2 */
    public final InterfaceC19071a m93643o2(InterfaceC19071a interfaceC19071a, String str, boolean z10, long j10) throws RemoteException {
        Parcel parcelM99032X = m99032X();
        C21238o.m99052b(parcelM99032X, interfaceC19071a);
        parcelM99032X.writeString(str);
        parcelM99032X.writeInt(z10 ? 1 : 0);
        parcelM99032X.writeLong(j10);
        Parcel parcelM99031P = m99031P(7, parcelM99032X);
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM99031P.readStrongBinder());
        parcelM99031P.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: v3 */
    public final InterfaceC19071a m93644v3(InterfaceC19071a interfaceC19071a, String str, int i10, InterfaceC19071a interfaceC19071a2) throws RemoteException {
        Parcel parcelM99032X = m99032X();
        C21238o.m99052b(parcelM99032X, interfaceC19071a);
        parcelM99032X.writeString(str);
        parcelM99032X.writeInt(i10);
        C21238o.m99052b(parcelM99032X, interfaceC19071a2);
        Parcel parcelM99031P = m99031P(8, parcelM99032X);
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM99031P.readStrongBinder());
        parcelM99031P.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: z0 */
    public final InterfaceC19071a m93645z0(InterfaceC19071a interfaceC19071a, String str, int i10) throws RemoteException {
        Parcel parcelM99032X = m99032X();
        C21238o.m99052b(parcelM99032X, interfaceC19071a);
        parcelM99032X.writeString(str);
        parcelM99032X.writeInt(i10);
        Parcel parcelM99031P = m99031P(2, parcelM99032X);
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM99031P.readStrongBinder());
        parcelM99031P.recycle();
        return interfaceC19071aM92461X;
    }
}
