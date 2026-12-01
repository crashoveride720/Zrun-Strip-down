package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.a90;
import com.google.android.gms.internal.ads.b90;
import com.google.android.gms.internal.ads.d90;
import com.google.android.gms.internal.ads.e90;
import com.google.android.gms.internal.ads.n80;
import com.google.android.gms.internal.ads.o80;
import com.google.android.gms.internal.ads.pd0;
import com.google.android.gms.internal.ads.q80;
import com.google.android.gms.internal.ads.qd0;
import com.google.android.gms.internal.ads.r80;
import com.google.android.gms.internal.ads.t80;
import com.google.android.gms.internal.ads.u80;
import com.google.android.gms.internal.ads.w80;
import com.google.android.gms.internal.ads.x80;
import com.google.android.gms.internal.ads.zzbmv;
import com.google.android.gms.internal.ads.zzbtf;

/* JADX INFO: renamed from: vd.p0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19419p0 extends BinderC8945ew implements InterfaceC19425q0 {
    public AbstractBinderC19419p0() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        InterfaceC19371h0 c19359f0 = null;
        C19408n1 c19408n1 = null;
        switch (i10) {
            case 1:
                InterfaceC19407n0 interfaceC19407n0Mo57009i = mo57009i();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19407n0Mo57009i);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    c19359f0 = iInterfaceQueryLocalInterface instanceof InterfaceC19371h0 ? (InterfaceC19371h0) iInterfaceQueryLocalInterface : new C19359f0(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo57000D5(c19359f0);
                parcel2.writeNoException();
                return true;
            case 3:
                o80 o80VarM53310a6 = n80.m53310a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo57003W3(o80VarM53310a6);
                parcel2.writeNoException();
                return true;
            case 4:
                r80 r80VarM54622a6 = q80.m54622a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo57010l2(r80VarM54622a6);
                parcel2.writeNoException();
                return true;
            case 5:
                String string = parcel.readString();
                x80 x80VarM57280a6 = w80.m57280a6(parcel.readStrongBinder());
                u80 u80VarM56031a6 = t80.m56031a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo57006d2(string, x80VarM57280a6, u80VarM56031a6);
                parcel2.writeNoException();
                return true;
            case 6:
                zzbmv zzbmvVar = (zzbmv) C8983fw.m49464b(parcel, zzbmv.CREATOR);
                C8983fw.m49470h(parcel);
                mo57004Y4(zzbmvVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    c19408n1 = iInterfaceQueryLocalInterface2 instanceof C19408n1 ? (C19408n1) iInterfaceQueryLocalInterface2 : new C19408n1(strongBinder2);
                }
                C8983fw.m49470h(parcel);
                mo57002T5(c19408n1);
                parcel2.writeNoException();
                return true;
            case 8:
                b90 b90VarM46109a6 = a90.m46109a6(parcel.readStrongBinder());
                zzr zzrVar = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                C8983fw.m49470h(parcel);
                mo56999A1(b90VarM46109a6, zzrVar);
                parcel2.writeNoException();
                return true;
            case 9:
                PublisherAdViewOptions publisherAdViewOptions = (PublisherAdViewOptions) C8983fw.m49464b(parcel, PublisherAdViewOptions.CREATOR);
                C8983fw.m49470h(parcel);
                mo57008f2(publisherAdViewOptions);
                parcel2.writeNoException();
                return true;
            case 10:
                e90 e90VarM48118a6 = d90.m48118a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo57001Q1(e90VarM48118a6);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzbtf zzbtfVar = (zzbtf) C8983fw.m49464b(parcel, zzbtf.CREATOR);
                C8983fw.m49470h(parcel);
                mo57007e5(zzbtfVar);
                parcel2.writeNoException();
                return true;
            case 14:
                qd0 qd0VarM54221a6 = pd0.m54221a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo57005Z1(qd0VarM54221a6);
                parcel2.writeNoException();
                return true;
            case 15:
                AdManagerAdViewOptions adManagerAdViewOptions = (AdManagerAdViewOptions) C8983fw.m49464b(parcel, AdManagerAdViewOptions.CREATOR);
                C8983fw.m49470h(parcel);
                mo57011y4(adManagerAdViewOptions);
                parcel2.writeNoException();
                return true;
        }
    }
}
