package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.ck0;
import com.google.android.gms.internal.ads.dk0;
import com.google.android.gms.internal.ads.dn0;
import com.google.android.gms.internal.ads.en0;
import com.google.android.gms.internal.ads.fp0;
import com.google.android.gms.internal.ads.gp0;
import com.google.android.gms.internal.ads.mg0;
import com.google.android.gms.internal.ads.tj0;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.ads.w70;
import com.google.android.gms.internal.ads.x70;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.k1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19390k1 extends C8908dw implements InterfaceC19402m1 {
    public C19390k1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: I2 */
    public final uj0 mo45544I2(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(15, parcelM48399P);
        uj0 uj0VarM56152a6 = tj0.m56152a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return uj0VarM56152a6;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: L4 */
    public final InterfaceC19449u0 mo45545L4(InterfaceC19071a interfaceC19071a, zzr zzrVar, String str, mg0 mg0Var, int i10) throws RemoteException {
        InterfaceC19449u0 c19437s0;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(2, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19437s0 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            c19437s0 = iInterfaceQueryLocalInterface instanceof InterfaceC19449u0 ? (InterfaceC19449u0) iInterfaceQueryLocalInterface : new C19437s0(strongBinder);
        }
        parcelM48400X.recycle();
        return c19437s0;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: R5 */
    public final InterfaceC19360f1 mo45547R5(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) throws RemoteException {
        InterfaceC19360f1 c19348d1;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(18, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19348d1 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
            c19348d1 = iInterfaceQueryLocalInterface instanceof InterfaceC19360f1 ? (InterfaceC19360f1) iInterfaceQueryLocalInterface : new C19348d1(strongBinder);
        }
        parcelM48400X.recycle();
        return c19348d1;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: S3 */
    public final InterfaceC19449u0 mo45548S3(InterfaceC19071a interfaceC19071a, zzr zzrVar, String str, mg0 mg0Var, int i10) throws RemoteException {
        InterfaceC19449u0 c19437s0;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19437s0 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            c19437s0 = iInterfaceQueryLocalInterface instanceof InterfaceC19449u0 ? (InterfaceC19449u0) iInterfaceQueryLocalInterface : new C19437s0(strongBinder);
        }
        parcelM48400X.recycle();
        return c19437s0;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: W1 */
    public final en0 mo45549W1(InterfaceC19071a interfaceC19071a, String str, mg0 mg0Var, int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(12, parcelM48399P);
        en0 en0VarM48280a6 = dn0.m48280a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return en0VarM48280a6;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: Y2 */
    public final InterfaceC19462w1 mo45552Y2(InterfaceC19071a interfaceC19071a, int i10) throws RemoteException {
        InterfaceC19462w1 c19450u1;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(9, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19450u1 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            c19450u1 = iInterfaceQueryLocalInterface instanceof InterfaceC19462w1 ? (InterfaceC19462w1) iInterfaceQueryLocalInterface : new C19450u1(strongBinder);
        }
        parcelM48400X.recycle();
        return c19450u1;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: d3 */
    public final x70 mo45554d3(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a2);
        Parcel parcelM48400X = m48400X(5, parcelM48399P);
        x70 x70VarM57274a6 = w70.m57274a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return x70VarM57274a6;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: i5 */
    public final InterfaceC19449u0 mo45555i5(InterfaceC19071a interfaceC19071a, zzr zzrVar, String str, mg0 mg0Var, int i10) throws RemoteException {
        InterfaceC19449u0 c19437s0;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(13, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19437s0 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            c19437s0 = iInterfaceQueryLocalInterface instanceof InterfaceC19449u0 ? (InterfaceC19449u0) iInterfaceQueryLocalInterface : new C19437s0(strongBinder);
        }
        parcelM48400X.recycle();
        return c19437s0;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: m2 */
    public final gp0 mo45556m2(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(14, parcelM48399P);
        gp0 gp0VarM49410a6 = fp0.m49410a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return gp0VarM49410a6;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: m4 */
    public final InterfaceC19425q0 mo45557m4(InterfaceC19071a interfaceC19071a, String str, mg0 mg0Var, int i10) throws RemoteException {
        InterfaceC19425q0 c19413o0;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(3, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19413o0 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            c19413o0 = iInterfaceQueryLocalInterface instanceof InterfaceC19425q0 ? (InterfaceC19425q0) iInterfaceQueryLocalInterface : new C19413o0(strongBinder);
        }
        parcelM48400X.recycle();
        return c19413o0;
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: r3 */
    public final InterfaceC19433r2 mo45558r3(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) throws RemoteException {
        InterfaceC19433r2 c19421p2;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(17, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19421p2 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            c19421p2 = iInterfaceQueryLocalInterface instanceof InterfaceC19433r2 ? (InterfaceC19433r2) iInterfaceQueryLocalInterface : new C19421p2(strongBinder);
        }
        parcelM48400X.recycle();
        return c19421p2;
    }

    @Override // p680vd.InterfaceC19402m1
    public final dk0 zzf(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        Parcel parcelM48400X = m48400X(8, parcelM48399P);
        dk0 dk0VarM47815a6 = ck0.m47815a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return dk0VarM47815a6;
    }
}
