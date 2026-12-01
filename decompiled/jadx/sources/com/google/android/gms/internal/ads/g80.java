package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g80 extends BinderC8945ew implements h80 {
    public g80() {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 2:
                InterfaceC19071a interfaceC19071aMo50225k = mo50225k();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo50225k);
                return true;
            case 3:
                String strMo50227p = mo50227p();
                parcel2.writeNoException();
                parcel2.writeString(strMo50227p);
                return true;
            case 4:
                List listZzc = zzc();
                parcel2.writeNoException();
                parcel2.writeList(listZzc);
                return true;
            case 5:
                String strMo50224j = mo50224j();
                parcel2.writeNoException();
                parcel2.writeString(strMo50224j);
                return true;
            case 6:
                t70 t70VarMo50223i = mo50223i();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, t70VarMo50223i);
                return true;
            case 7:
                String strMo50215G0 = mo50215G0();
                parcel2.writeNoException();
                parcel2.writeString(strMo50215G0);
                return true;
            case 8:
                String strMo50221e = mo50221e();
                parcel2.writeNoException();
                parcel2.writeString(strMo50221e);
                return true;
            case 9:
                Bundle bundleMo50216H0 = mo50216H0();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo50216H0);
                return true;
            case 10:
                mo50218L0();
                parcel2.writeNoException();
                return true;
            case 11:
                InterfaceC19475y2 interfaceC19475y2Mo50217I0 = mo50217I0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19475y2Mo50217I0);
                return true;
            case 12:
                Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo50228p0(bundle);
                parcel2.writeNoException();
                return true;
            case 13:
                Bundle bundle2 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                boolean zMo50229t2 = mo50229t2(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zMo50229t2 ? 1 : 0);
                return true;
            case 14:
                Bundle bundle3 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo50226k0(bundle3);
                parcel2.writeNoException();
                return true;
            case 15:
                l70 l70VarMo50219O0 = mo50219O0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, l70VarMo50219O0);
                return true;
            case 16:
                InterfaceC19071a interfaceC19071aMo50220P0 = mo50220P0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo50220P0);
                return true;
            case 17:
                String strMo50222g = mo50222g();
                parcel2.writeNoException();
                parcel2.writeString(strMo50222g);
                return true;
            default:
                return false;
        }
    }
}
