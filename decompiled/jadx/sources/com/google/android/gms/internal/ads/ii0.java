package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ii0 extends BinderC8945ew implements ji0 {
    public ii0() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    /* JADX INFO: renamed from: a6 */
    public static ji0 m50743a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return iInterfaceQueryLocalInterface instanceof ji0 ? (ji0) iInterfaceQueryLocalInterface : new hi0(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.internal.ads.ii0, com.google.android.gms.internal.ads.ji0] */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.google.android.gms.internal.ads.gi0] */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.google.android.gms.internal.ads.ci0] */
    /* JADX WARN: Type inference failed for: r5v19, types: [com.google.android.gms.internal.ads.gi0] */
    /* JADX WARN: Type inference failed for: r5v21, types: [com.google.android.gms.internal.ads.wh0] */
    /* JADX WARN: Type inference failed for: r5v24, types: [com.google.android.gms.internal.ads.ci0] */
    /* JADX WARN: Type inference failed for: r5v28, types: [com.google.android.gms.internal.ads.th0] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.wh0] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.google.android.gms.internal.ads.zh0] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.google.android.gms.internal.ads.mi0] */
    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        IInterface rh0Var = null;
        if (i10 == 1) {
            InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            String string = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) C8983fw.m49464b(parcel, creator);
            Bundle bundle2 = (Bundle) C8983fw.m49464b(parcel, creator);
            zzr zzrVar = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                rh0Var = iInterfaceQueryLocalInterface instanceof mi0 ? (mi0) iInterfaceQueryLocalInterface : new ki0(strongBinder);
            }
            C8983fw.m49470h(parcel);
            mo50352I1(interfaceC19071aM92461X, string, bundle, bundle2, zzrVar, rh0Var);
            parcel2.writeNoException();
        } else if (i10 == 2) {
            zzbyu zzbyuVarMo50350G0 = mo50350G0();
            parcel2.writeNoException();
            C8983fw.m49466d(parcel2, zzbyuVarMo50350G0);
        } else if (i10 == 3) {
            zzbyu zzbyuVarMo50358e = mo50358e();
            parcel2.writeNoException();
            C8983fw.m49466d(parcel2, zzbyuVarMo50358e);
        } else if (i10 == 5) {
            InterfaceC19475y2 interfaceC19475y2Mo50351H0 = mo50351H0();
            parcel2.writeNoException();
            C8983fw.m49467e(parcel2, interfaceC19475y2Mo50351H0);
        } else if (i10 == 10) {
            InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            parcel2.writeNoException();
        } else if (i10 != 11) {
            switch (i10) {
                case 13:
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    zzm zzmVar = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                    InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        rh0Var = iInterfaceQueryLocalInterface2 instanceof wh0 ? (wh0) iInterfaceQueryLocalInterface2 : new uh0(strongBinder2);
                    }
                    ?? r10 = rh0Var;
                    sg0 sg0VarM55116a6 = rg0.m55116a6(parcel.readStrongBinder());
                    zzr zzrVar2 = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                    C8983fw.m49470h(parcel);
                    mo50349D3(string2, string3, zzmVar, interfaceC19071aM92461X2, r10, sg0VarM55116a6, zzrVar2);
                    parcel2.writeNoException();
                    break;
                case 14:
                    String string4 = parcel.readString();
                    String string5 = parcel.readString();
                    zzm zzmVar2 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                    InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    IBinder strongBinder3 = parcel.readStrongBinder();
                    if (strongBinder3 != null) {
                        IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                        rh0Var = iInterfaceQueryLocalInterface3 instanceof zh0 ? (zh0) iInterfaceQueryLocalInterface3 : new xh0(strongBinder3);
                    }
                    sg0 sg0VarM55116a7 = rg0.m55116a6(parcel.readStrongBinder());
                    C8983fw.m49470h(parcel);
                    mo50357S2(string4, string5, zzmVar2, interfaceC19071aM92461X3, rh0Var, sg0VarM55116a7);
                    parcel2.writeNoException();
                    break;
                case 15:
                    InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    C8983fw.m49470h(parcel);
                    boolean zMo50361s5 = mo50361s5(interfaceC19071aM92461X4);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo50361s5 ? 1 : 0);
                    break;
                case 16:
                    String string6 = parcel.readString();
                    String string7 = parcel.readString();
                    zzm zzmVar3 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                    InterfaceC19071a interfaceC19071aM92461X5 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    IBinder strongBinder4 = parcel.readStrongBinder();
                    if (strongBinder4 != null) {
                        IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        rh0Var = iInterfaceQueryLocalInterface4 instanceof gi0 ? (gi0) iInterfaceQueryLocalInterface4 : new ei0(strongBinder4);
                    }
                    sg0 sg0VarM55116a8 = rg0.m55116a6(parcel.readStrongBinder());
                    C8983fw.m49470h(parcel);
                    mo50362z3(string6, string7, zzmVar3, interfaceC19071aM92461X5, rh0Var, sg0VarM55116a8);
                    parcel2.writeNoException();
                    break;
                case 17:
                    InterfaceC19071a interfaceC19071aM92461X6 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    C8983fw.m49470h(parcel);
                    boolean zMo50348A0 = mo50348A0(interfaceC19071aM92461X6);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo50348A0 ? 1 : 0);
                    break;
                case 18:
                    String string8 = parcel.readString();
                    String string9 = parcel.readString();
                    zzm zzmVar4 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                    InterfaceC19071a interfaceC19071aM92461X7 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    IBinder strongBinder5 = parcel.readStrongBinder();
                    if (strongBinder5 != null) {
                        IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        rh0Var = iInterfaceQueryLocalInterface5 instanceof ci0 ? (ci0) iInterfaceQueryLocalInterface5 : new ai0(strongBinder5);
                    }
                    sg0 sg0VarM55116a9 = rg0.m55116a6(parcel.readStrongBinder());
                    C8983fw.m49470h(parcel);
                    mo50363z5(string8, string9, zzmVar4, interfaceC19071aM92461X7, rh0Var, sg0VarM55116a9);
                    parcel2.writeNoException();
                    break;
                case 19:
                    String string10 = parcel.readString();
                    C8983fw.m49470h(parcel);
                    mo50359o0(string10);
                    parcel2.writeNoException();
                    break;
                case 20:
                    String string11 = parcel.readString();
                    String string12 = parcel.readString();
                    zzm zzmVar5 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                    InterfaceC19071a interfaceC19071aM92461X8 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    IBinder strongBinder6 = parcel.readStrongBinder();
                    if (strongBinder6 != null) {
                        IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        rh0Var = iInterfaceQueryLocalInterface6 instanceof gi0 ? (gi0) iInterfaceQueryLocalInterface6 : new ei0(strongBinder6);
                    }
                    sg0 sg0VarM55116a10 = rg0.m55116a6(parcel.readStrongBinder());
                    C8983fw.m49470h(parcel);
                    mo50353M4(string11, string12, zzmVar5, interfaceC19071aM92461X8, rh0Var, sg0VarM55116a10);
                    parcel2.writeNoException();
                    break;
                case 21:
                    String string13 = parcel.readString();
                    String string14 = parcel.readString();
                    zzm zzmVar6 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                    InterfaceC19071a interfaceC19071aM92461X9 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    IBinder strongBinder7 = parcel.readStrongBinder();
                    if (strongBinder7 != null) {
                        IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        rh0Var = iInterfaceQueryLocalInterface7 instanceof wh0 ? (wh0) iInterfaceQueryLocalInterface7 : new uh0(strongBinder7);
                    }
                    ?? r11 = rh0Var;
                    sg0 sg0VarM55116a11 = rg0.m55116a6(parcel.readStrongBinder());
                    zzr zzrVar3 = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                    C8983fw.m49470h(parcel);
                    mo50354M5(string13, string14, zzmVar6, interfaceC19071aM92461X9, r11, sg0VarM55116a11, zzrVar3);
                    parcel2.writeNoException();
                    break;
                case 22:
                    String string15 = parcel.readString();
                    String string16 = parcel.readString();
                    zzm zzmVar7 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                    InterfaceC19071a interfaceC19071aM92461X10 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    IBinder strongBinder8 = parcel.readStrongBinder();
                    if (strongBinder8 != null) {
                        IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        rh0Var = iInterfaceQueryLocalInterface8 instanceof ci0 ? (ci0) iInterfaceQueryLocalInterface8 : new ai0(strongBinder8);
                    }
                    sg0 sg0VarM55116a12 = rg0.m55116a6(parcel.readStrongBinder());
                    zzbmv zzbmvVar = (zzbmv) C8983fw.m49464b(parcel, zzbmv.CREATOR);
                    C8983fw.m49470h(parcel);
                    mo50356P3(string15, string16, zzmVar7, interfaceC19071aM92461X10, rh0Var, sg0VarM55116a12, zzbmvVar);
                    parcel2.writeNoException();
                    break;
                case 23:
                    String string17 = parcel.readString();
                    String string18 = parcel.readString();
                    zzm zzmVar8 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                    InterfaceC19071a interfaceC19071aM92461X11 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    IBinder strongBinder9 = parcel.readStrongBinder();
                    if (strongBinder9 != null) {
                        IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                        rh0Var = iInterfaceQueryLocalInterface9 instanceof th0 ? (th0) iInterfaceQueryLocalInterface9 : new rh0(strongBinder9);
                    }
                    sg0 sg0VarM55116a13 = rg0.m55116a6(parcel.readStrongBinder());
                    C8983fw.m49470h(parcel);
                    mo50355O5(string17, string18, zzmVar8, interfaceC19071aM92461X11, rh0Var, sg0VarM55116a13);
                    parcel2.writeNoException();
                    break;
                case 24:
                    InterfaceC19071a interfaceC19071aM92461X12 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                    C8983fw.m49470h(parcel);
                    boolean zMo50360q0 = mo50360q0(interfaceC19071aM92461X12);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo50360q0 ? 1 : 0);
                    break;
                default:
                    return false;
            }
        } else {
            parcel.createStringArray();
            C8983fw.m49470h(parcel);
            parcel2.writeNoException();
        }
        return true;
    }
}
