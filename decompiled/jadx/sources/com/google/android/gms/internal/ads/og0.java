package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.ArrayList;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class og0 extends BinderC8945ew implements pg0 {
    public og0() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        sg0 qg0Var;
        sg0 qg0Var2;
        sg0 qg0Var3;
        sg0 qg0Var4;
        sg0 qg0Var5;
        sg0 qg0Var6;
        sg0 qg0Var7;
        sg0 qg0Var8;
        sg0 qg0Var9 = null;
        switch (i10) {
            case 1:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzr zzrVar = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                zzm zzmVar = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    qg0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var = iInterfaceQueryLocalInterface instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface : new qg0(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo52807U1(interfaceC19071aM92461X, zzrVar, zzmVar, string, qg0Var);
                parcel2.writeNoException();
                return true;
            case 2:
                InterfaceC19071a interfaceC19071aMo52796G0 = mo52796G0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo52796G0);
                return true;
            case 3:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzm zzmVar2 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    qg0Var2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var2 = iInterfaceQueryLocalInterface2 instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface2 : new qg0(strongBinder2);
                }
                C8983fw.m49470h(parcel);
                mo52814b1(interfaceC19071aM92461X2, zzmVar2, string2, qg0Var2);
                parcel2.writeNoException();
                return true;
            case 4:
                mo52797H0();
                parcel2.writeNoException();
                return true;
            case 5:
                mo52801L0();
                parcel2.writeNoException();
                return true;
            case 6:
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                zzm zzmVar3 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    qg0Var3 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var3 = iInterfaceQueryLocalInterface3 instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface3 : new qg0(strongBinder3);
                }
                C8983fw.m49470h(parcel);
                mo52825q2(interfaceC19071aM92461X3, zzrVar2, zzmVar3, string3, string4, qg0Var3);
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzm zzmVar4 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    qg0Var4 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var4 = iInterfaceQueryLocalInterface4 instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface4 : new qg0(strongBinder4);
                }
                C8983fw.m49470h(parcel);
                mo52792A5(interfaceC19071aM92461X4, zzmVar4, string5, string6, qg0Var4);
                parcel2.writeNoException();
                return true;
            case 8:
                mo52800K0();
                parcel2.writeNoException();
                return true;
            case 9:
                mo52802M0();
                parcel2.writeNoException();
                return true;
            case 10:
                InterfaceC19071a interfaceC19071aM92461X5 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzm zzmVar5 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string7 = parcel.readString();
                xm0 xm0VarM57482a6 = wm0.m57482a6(parcel.readStrongBinder());
                String string8 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo52826q5(interfaceC19071aM92461X5, zzmVar5, string7, xm0VarM57482a6, string8);
                parcel2.writeNoException();
                return true;
            case 11:
                zzm zzmVar6 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string9 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo52809V3(zzmVar6, string9);
                parcel2.writeNoException();
                return true;
            case 12:
                mo52821g();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zMo52803N0 = mo52803N0();
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeInt(zMo52803N0 ? 1 : 0);
                return true;
            case 14:
                InterfaceC19071a interfaceC19071aM92461X6 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzm zzmVar7 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 == null) {
                    qg0Var5 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var5 = iInterfaceQueryLocalInterface5 instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface5 : new qg0(strongBinder5);
                }
                zzbmv zzbmvVar = (zzbmv) C8983fw.m49464b(parcel, zzbmv.CREATOR);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                C8983fw.m49470h(parcel);
                mo52811a5(interfaceC19071aM92461X6, zzmVar7, string10, string11, qg0Var5, zzbmvVar, arrayListCreateStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                ClassLoader classLoader2 = C8983fw.f47756a;
                parcel2.writeStrongBinder(null);
                return true;
            case 16:
                parcel2.writeNoException();
                ClassLoader classLoader3 = C8983fw.f47756a;
                parcel2.writeStrongBinder(null);
                return true;
            case 17:
                Bundle bundleMo52820f = mo52820f();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo52820f);
                return true;
            case 18:
                Bundle bundleMo52805Q0 = mo52805Q0();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo52805Q0);
                return true;
            case 19:
                Bundle bundleMo52823m = mo52823m();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo52823m);
                return true;
            case 20:
                zzm zzmVar8 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo52816c1(zzmVar8, string12, string13);
                parcel2.writeNoException();
                return true;
            case 21:
                InterfaceC19071a interfaceC19071aM92461X7 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo52831v0(interfaceC19071aM92461X7);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                ClassLoader classLoader4 = C8983fw.f47756a;
                parcel2.writeInt(0);
                return true;
            case 23:
                InterfaceC19071a interfaceC19071aM92461X8 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                xm0 xm0VarM57482a7 = wm0.m57482a6(parcel.readStrongBinder());
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                C8983fw.m49470h(parcel);
                mo52818d1(interfaceC19071aM92461X8, xm0VarM57482a7, arrayListCreateStringArrayList2);
                parcel2.writeNoException();
                return true;
            case 24:
                k80 k80VarMo52824q = mo52824q();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, k80VarMo52824q);
                return true;
            case 25:
                boolean zM49463a = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo52808V1(zM49463a);
                parcel2.writeNoException();
                return true;
            case 26:
                InterfaceC19475y2 interfaceC19475y2Mo52798I = mo52798I();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19475y2Mo52798I);
                return true;
            case 27:
                ah0 ah0VarMo52791A = mo52791A();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, ah0VarMo52791A);
                return true;
            case 28:
                InterfaceC19071a interfaceC19071aM92461X9 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzm zzmVar9 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string14 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 == null) {
                    qg0Var6 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var6 = iInterfaceQueryLocalInterface6 instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface6 : new qg0(strongBinder6);
                }
                C8983fw.m49470h(parcel);
                mo52817c2(interfaceC19071aM92461X9, zzmVar9, string14, qg0Var6);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                InterfaceC19071a interfaceC19071aM92461X10 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo52828t4(interfaceC19071aM92461X10);
                parcel2.writeNoException();
                return true;
            case 31:
                InterfaceC19071a interfaceC19071aM92461X11 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                ad0 ad0VarM58615a6 = zc0.m58615a6(parcel.readStrongBinder());
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzbtd.CREATOR);
                C8983fw.m49470h(parcel);
                mo52830u2(interfaceC19071aM92461X11, ad0VarM58615a6, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                InterfaceC19071a interfaceC19071aM92461X12 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzm zzmVar10 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string15 = parcel.readString();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 == null) {
                    qg0Var7 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var7 = iInterfaceQueryLocalInterface7 instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface7 : new qg0(strongBinder7);
                }
                C8983fw.m49470h(parcel);
                mo52795F5(interfaceC19071aM92461X12, zzmVar10, string15, qg0Var7);
                parcel2.writeNoException();
                return true;
            case 33:
                zzbyu zzbyuVarMo52793C = mo52793C();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, zzbyuVarMo52793C);
                return true;
            case 34:
                zzbyu zzbyuVarMo52794D = mo52794D();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, zzbyuVarMo52794D);
                return true;
            case 35:
                InterfaceC19071a interfaceC19071aM92461X13 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                zzm zzmVar11 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 == null) {
                    qg0Var8 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var8 = iInterfaceQueryLocalInterface8 instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface8 : new qg0(strongBinder8);
                }
                C8983fw.m49470h(parcel);
                mo52810a2(interfaceC19071aM92461X13, zzrVar3, zzmVar11, string16, string17, qg0Var8);
                parcel2.writeNoException();
                return true;
            case 36:
                vg0 vg0VarMo52827r = mo52827r();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, vg0VarMo52827r);
                return true;
            case 37:
                InterfaceC19071a interfaceC19071aM92461X14 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo52822i1(interfaceC19071aM92461X14);
                parcel2.writeNoException();
                return true;
            case 38:
                InterfaceC19071a interfaceC19071aM92461X15 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzm zzmVar12 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                String string18 = parcel.readString();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    qg0Var9 = iInterfaceQueryLocalInterface9 instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface9 : new qg0(strongBinder9);
                }
                C8983fw.m49470h(parcel);
                mo52799J3(interfaceC19071aM92461X15, zzmVar12, string18, qg0Var9);
                parcel2.writeNoException();
                return true;
            case 39:
                InterfaceC19071a interfaceC19071aM92461X16 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo52804P1(interfaceC19071aM92461X16);
                parcel2.writeNoException();
                return true;
        }
    }
}
