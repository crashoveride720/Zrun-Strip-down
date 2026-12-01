package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfr;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.cd0;
import com.google.android.gms.internal.ads.ed0;
import com.google.android.gms.internal.ads.lg0;
import com.google.android.gms.internal.ads.mg0;
import java.util.List;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.v1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19456v1 extends BinderC8945ew implements InterfaceC19462w1 {
    public AbstractBinderC19456v1() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        InterfaceC19379i2 c19367g2;
        switch (i10) {
            case 1:
                mo57225i();
                parcel2.writeNoException();
                return true;
            case 2:
                float f10 = parcel.readFloat();
                C8983fw.m49470h(parcel);
                mo57222f0(f10);
                parcel2.writeNoException();
                return true;
            case 3:
                String string = parcel.readString();
                C8983fw.m49470h(parcel);
                mo57208J(string);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean zM49463a = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo57216T0(zM49463a);
                parcel2.writeNoException();
                return true;
            case 5:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                String string2 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo57224g5(interfaceC19071aM92461X, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                String string3 = parcel.readString();
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo57220b5(string3, interfaceC19071aM92461X2);
                parcel2.writeNoException();
                return true;
            case 7:
                float fMo57209J0 = mo57209J0();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo57209J0);
                return true;
            case 8:
                boolean zMo57210K0 = mo57210K0();
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeInt(zMo57210K0 ? 1 : 0);
                return true;
            case 9:
                String strMo57211M0 = mo57211M0();
                parcel2.writeNoException();
                parcel2.writeString(strMo57211M0);
                return true;
            case 10:
                String string4 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo57213N1(string4);
                parcel2.writeNoException();
                return true;
            case 11:
                mg0 mg0VarM52283a6 = lg0.m52283a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo57223g2(mg0VarM52283a6);
                parcel2.writeNoException();
                return true;
            case 12:
                ed0 ed0VarM47735a6 = cd0.m47735a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo57217X5(ed0VarM47735a6);
                parcel2.writeNoException();
                return true;
            case 13:
                List listMo57212N0 = mo57212N0();
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo57212N0);
                return true;
            case 14:
                zzfr zzfrVar = (zzfr) C8983fw.m49464b(parcel, zzfr.CREATOR);
                C8983fw.m49470h(parcel);
                mo57214O2(zzfrVar);
                parcel2.writeNoException();
                return true;
            case 15:
                mo57221f();
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    c19367g2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                    c19367g2 = iInterfaceQueryLocalInterface instanceof InterfaceC19379i2 ? (InterfaceC19379i2) iInterfaceQueryLocalInterface : new C19367g2(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo57207A2(c19367g2);
                parcel2.writeNoException();
                return true;
            case 17:
                boolean zM49463a2 = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo57218Z0(zM49463a2);
                parcel2.writeNoException();
                return true;
            case 18:
                String string5 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo57215Q(string5);
                parcel2.writeNoException();
                return true;
            case 19:
                mo57229w();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
