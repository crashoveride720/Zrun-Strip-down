package p680vd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.internal.ads.AbstractBinderC9283ny;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.InterfaceC9320oy;
import com.google.android.gms.internal.ads.lk0;
import com.google.android.gms.internal.ads.mk0;
import com.google.android.gms.internal.ads.ok0;
import com.google.android.gms.internal.ads.pk0;
import com.google.android.gms.internal.ads.rm0;
import com.google.android.gms.internal.ads.sm0;
import com.google.android.gms.internal.ads.w40;
import com.google.android.gms.internal.ads.x40;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.t0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19443t0 extends BinderC8945ew implements InterfaceC19449u0 {
    public AbstractBinderC19443t0() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        InterfaceC19371h0 c19359f0 = null;
        InterfaceC19426q1 c19414o1 = null;
        InterfaceC19389k0 c19377i0 = null;
        InterfaceC19415o2 c19403m2 = null;
        InterfaceC19473y0 c19461w0 = null;
        C19408n1 c19408n1 = null;
        InterfaceC19353e0 c19341c0 = null;
        InterfaceC19384j1 c19372h1 = null;
        switch (i10) {
            case 1:
                InterfaceC19071a interfaceC19071aMo47536k = mo47536k();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo47536k);
                return true;
            case 2:
                mo47543p();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzc = zzc();
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeInt(zZzc ? 1 : 0);
                return true;
            case 4:
                zzm zzmVar = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                C8983fw.m49470h(parcel);
                boolean zMo47507E2 = mo47507E2(zzmVar);
                parcel2.writeNoException();
                parcel2.writeInt(zMo47507E2 ? 1 : 0);
                return true;
            case 5:
                mo47534i();
                parcel2.writeNoException();
                return true;
            case 6:
                mo47508G0();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    c19359f0 = iInterfaceQueryLocalInterface instanceof InterfaceC19371h0 ? (InterfaceC19371h0) iInterfaceQueryLocalInterface : new C19359f0(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo47542n5(c19359f0);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    c19372h1 = iInterfaceQueryLocalInterface2 instanceof InterfaceC19384j1 ? (InterfaceC19384j1) iInterfaceQueryLocalInterface2 : new C19372h1(strongBinder2);
                }
                C8983fw.m49470h(parcel);
                mo47550x2(c19372h1);
                parcel2.writeNoException();
                return true;
            case 9:
                mo47512J0();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                mo47513K0();
                parcel2.writeNoException();
                return true;
            case 12:
                zzr zzrVarMo47515M0 = mo47515M0();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, zzrVarMo47515M0);
                return true;
            case 13:
                zzr zzrVar = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                C8983fw.m49470h(parcel);
                mo47547s3(zzrVar);
                parcel2.writeNoException();
                return true;
            case 14:
                mk0 mk0VarM52328a6 = lk0.m52328a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47516M2(mk0VarM52328a6);
                parcel2.writeNoException();
                return true;
            case 15:
                pk0 pk0VarM53909a6 = ok0.m53909a6(parcel.readStrongBinder());
                String string = parcel.readString();
                C8983fw.m49470h(parcel);
                mo47520V0(pk0VarM53909a6, string);
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                String strMo47517N0 = mo47517N0();
                parcel2.writeNoException();
                parcel2.writeString(strMo47517N0);
                return true;
            case 19:
                x40 x40VarM57242a6 = w40.m57242a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47533h2(x40VarM57242a6);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    c19341c0 = iInterfaceQueryLocalInterface3 instanceof InterfaceC19353e0 ? (InterfaceC19353e0) iInterfaceQueryLocalInterface3 : new C19341c0(strongBinder3);
                }
                C8983fw.m49470h(parcel);
                mo47532h1(c19341c0);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    c19408n1 = iInterfaceQueryLocalInterface4 instanceof C19408n1 ? (C19408n1) iInterfaceQueryLocalInterface4 : new C19408n1(strongBinder4);
                }
                C8983fw.m49470h(parcel);
                mo47524a3(c19408n1);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean zM49463a = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo47540m0(zM49463a);
                parcel2.writeNoException();
                return true;
            case 23:
                boolean zMo47548u = mo47548u();
                parcel2.writeNoException();
                ClassLoader classLoader2 = C8983fw.f47756a;
                parcel2.writeInt(zMo47548u ? 1 : 0);
                return true;
            case 24:
                sm0 sm0VarM55150a6 = rm0.m55150a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47505B4(sm0VarM55150a6);
                parcel2.writeNoException();
                return true;
            case 25:
                String string2 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo47544p4(string2);
                parcel2.writeNoException();
                return true;
            case 26:
                InterfaceC19475y2 interfaceC19475y2Mo47551y = mo47551y();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19475y2Mo47551y);
                return true;
            case 29:
                zzfw zzfwVar = (zzfw) C8983fw.m49464b(parcel, zzfw.CREATOR);
                C8983fw.m49470h(parcel);
                mo47535j4(zzfwVar);
                parcel2.writeNoException();
                return true;
            case 30:
                zzee zzeeVar = (zzee) C8983fw.m49464b(parcel, zzee.CREATOR);
                C8983fw.m49470h(parcel);
                mo47553z2(zzeeVar);
                parcel2.writeNoException();
                return true;
            case 31:
                String strMo47518Q0 = mo47518Q0();
                parcel2.writeNoException();
                parcel2.writeString(strMo47518Q0);
                return true;
            case 32:
                InterfaceC19384j1 interfaceC19384j1Mo47539m = mo47539m();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19384j1Mo47539m);
                return true;
            case 33:
                InterfaceC19371h0 interfaceC19371h0Mo47552z = mo47552z();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19371h0Mo47552z);
                return true;
            case 34:
                boolean zM49463a2 = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo47510I3(zM49463a2);
                parcel2.writeNoException();
                return true;
            case 35:
                String strMo47538l = mo47538l();
                parcel2.writeNoException();
                parcel2.writeString(strMo47538l);
                return true;
            case 36:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    c19461w0 = iInterfaceQueryLocalInterface5 instanceof InterfaceC19473y0 ? (InterfaceC19473y0) iInterfaceQueryLocalInterface5 : new C19461w0(strongBinder5);
                }
                C8983fw.m49470h(parcel);
                mo47511I4(c19461w0);
                parcel2.writeNoException();
                return true;
            case 37:
                Bundle bundleMo47509I0 = mo47509I0();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo47509I0);
                return true;
            case 38:
                String string3 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo47541m5(string3);
                parcel2.writeNoException();
                return true;
            case 39:
                zzx zzxVar = (zzx) C8983fw.m49464b(parcel, zzx.CREATOR);
                C8983fw.m49470h(parcel);
                mo47514K2(zzxVar);
                parcel2.writeNoException();
                return true;
            case 40:
                InterfaceC9320oy interfaceC9320oyM53656a6 = AbstractBinderC9283ny.m53656a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47537k2(interfaceC9320oyM53656a6);
                parcel2.writeNoException();
                return true;
            case 41:
                InterfaceC19457v2 interfaceC19457v2Mo47530f = mo47530f();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19457v2Mo47530f);
                return true;
            case 42:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    c19403m2 = iInterfaceQueryLocalInterface6 instanceof InterfaceC19415o2 ? (InterfaceC19415o2) iInterfaceQueryLocalInterface6 : new C19403m2(strongBinder6);
                }
                C8983fw.m49470h(parcel);
                mo47549v1(c19403m2);
                parcel2.writeNoException();
                return true;
            case 43:
                zzm zzmVar2 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    c19377i0 = iInterfaceQueryLocalInterface7 instanceof InterfaceC19389k0 ? (InterfaceC19389k0) iInterfaceQueryLocalInterface7 : new C19377i0(strongBinder7);
                }
                C8983fw.m49470h(parcel);
                mo47506C4(zzmVar2, c19377i0);
                parcel2.writeNoException();
                return true;
            case 44:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47519R2(interfaceC19071aM92461X);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    c19414o1 = iInterfaceQueryLocalInterface8 instanceof InterfaceC19426q1 ? (InterfaceC19426q1) iInterfaceQueryLocalInterface8 : new C19414o1(strongBinder8);
                }
                C8983fw.m49470h(parcel);
                mo47522Z3(c19414o1);
                parcel2.writeNoException();
                return true;
            case 46:
                boolean zMo47545q = mo47545q();
                parcel2.writeNoException();
                ClassLoader classLoader3 = C8983fw.f47756a;
                parcel2.writeInt(zMo47545q ? 1 : 0);
                return true;
            case 47:
                long jMo47523a0 = mo47523a0();
                parcel2.writeNoException();
                parcel2.writeLong(jMo47523a0);
                return true;
            case 48:
                long j10 = parcel.readLong();
                C8983fw.m49470h(parcel);
                mo47521X0(j10);
                parcel2.writeNoException();
                return true;
        }
    }
}
