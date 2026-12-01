package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e80 extends BinderC8945ew implements f80 {
    public e80() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 2:
                InterfaceC19071a interfaceC19071aMo49127k = mo49127k();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo49127k);
                return true;
            case 3:
                String strMo49130p = mo49130p();
                parcel2.writeNoException();
                parcel2.writeString(strMo49130p);
                return true;
            case 4:
                List listZzc = zzc();
                parcel2.writeNoException();
                parcel2.writeList(listZzc);
                return true;
            case 5:
                String strMo49126j = mo49126j();
                parcel2.writeNoException();
                parcel2.writeString(strMo49126j);
                return true;
            case 6:
                t70 t70VarMo49124i = mo49124i();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, t70VarMo49124i);
                return true;
            case 7:
                String strMo49115G0 = mo49115G0();
                parcel2.writeNoException();
                parcel2.writeString(strMo49115G0);
                return true;
            case 8:
                double dMo49122e = mo49122e();
                parcel2.writeNoException();
                parcel2.writeDouble(dMo49122e);
                return true;
            case 9:
                String strMo49116H0 = mo49116H0();
                parcel2.writeNoException();
                parcel2.writeString(strMo49116H0);
                return true;
            case 10:
                String strMo49120L0 = mo49120L0();
                parcel2.writeNoException();
                parcel2.writeString(strMo49120L0);
                return true;
            case 11:
                Bundle bundleMo49117I0 = mo49117I0();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo49117I0);
                return true;
            case 12:
                mo49118J0();
                parcel2.writeNoException();
                return true;
            case 13:
                InterfaceC19475y2 interfaceC19475y2Mo49119K0 = mo49119K0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19475y2Mo49119K0);
                return true;
            case 14:
                Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo49128k0(bundle);
                parcel2.writeNoException();
                return true;
            case 15:
                Bundle bundle2 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                boolean zMo49125i0 = mo49125i0(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zMo49125i0 ? 1 : 0);
                return true;
            case 16:
                Bundle bundle3 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo49131y1(bundle3);
                parcel2.writeNoException();
                return true;
            case 17:
                l70 l70VarMo49123g = mo49123g();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, l70VarMo49123g);
                return true;
            case 18:
                InterfaceC19071a interfaceC19071aMo49121N0 = mo49121N0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo49121N0);
                return true;
            case 19:
                String strMo49129l = mo49129l();
                parcel2.writeNoException();
                parcel2.writeString(strMo49129l);
                return true;
            default:
                return false;
        }
    }
}
