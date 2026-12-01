package p680vd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.c80;
import com.google.android.gms.internal.ads.dk0;
import com.google.android.gms.internal.ads.en0;
import com.google.android.gms.internal.ads.gc0;
import com.google.android.gms.internal.ads.gp0;
import com.google.android.gms.internal.ads.hc0;
import com.google.android.gms.internal.ads.jc0;
import com.google.android.gms.internal.ads.lg0;
import com.google.android.gms.internal.ads.mg0;
import com.google.android.gms.internal.ads.pm0;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.ads.x70;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.l1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19396l1 extends BinderC8945ew implements InterfaceC19402m1 {
    public AbstractBinderC19396l1() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzr zzrVar = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                String string = parcel.readString();
                mg0 mg0VarM52283a6 = lg0.m52283a6(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                C8983fw.m49470h(parcel);
                InterfaceC19449u0 interfaceC19449u0Mo45548S3 = mo45548S3(interfaceC19071aM92461X, zzrVar, string, mg0VarM52283a6, i12);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19449u0Mo45548S3);
                return true;
            case 2:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                String string2 = parcel.readString();
                mg0 mg0VarM52283a7 = lg0.m52283a6(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                C8983fw.m49470h(parcel);
                InterfaceC19449u0 interfaceC19449u0Mo45545L4 = mo45545L4(interfaceC19071aM92461X2, zzrVar2, string2, mg0VarM52283a7, i13);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19449u0Mo45545L4);
                return true;
            case 3:
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                String string3 = parcel.readString();
                mg0 mg0VarM52283a8 = lg0.m52283a6(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                C8983fw.m49470h(parcel);
                InterfaceC19425q0 interfaceC19425q0Mo45557m4 = mo45557m4(interfaceC19071aM92461X3, string3, mg0VarM52283a8, i14);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19425q0Mo45557m4);
                return true;
            case 4:
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                InterfaceC19071a interfaceC19071aM92461X5 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                x70 x70VarMo45554d3 = mo45554d3(interfaceC19071aM92461X4, interfaceC19071aM92461X5);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, x70VarMo45554d3);
                return true;
            case 6:
                InterfaceC19071a interfaceC19071aM92461X6 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                mg0 mg0VarM52283a9 = lg0.m52283a6(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                C8983fw.m49470h(parcel);
                pm0 pm0VarMo45551Y = mo45551Y(interfaceC19071aM92461X6, mg0VarM52283a9, i15);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, pm0VarMo45551Y);
                return true;
            case 7:
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 8:
                InterfaceC19071a interfaceC19071aM92461X7 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                dk0 dk0VarZzf = zzf(interfaceC19071aM92461X7);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, dk0VarZzf);
                return true;
            case 9:
                InterfaceC19071a interfaceC19071aM92461X8 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                int i16 = parcel.readInt();
                C8983fw.m49470h(parcel);
                InterfaceC19462w1 interfaceC19462w1Mo45552Y2 = mo45552Y2(interfaceC19071aM92461X8, i16);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19462w1Mo45552Y2);
                return true;
            case 10:
                InterfaceC19071a interfaceC19071aM92461X9 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                String string4 = parcel.readString();
                int i17 = parcel.readInt();
                C8983fw.m49470h(parcel);
                InterfaceC19449u0 interfaceC19449u0Mo45553Y3 = mo45553Y3(interfaceC19071aM92461X9, zzrVar3, string4, i17);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19449u0Mo45553Y3);
                return true;
            case 11:
                InterfaceC19071a interfaceC19071aM92461X10 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                InterfaceC19071a interfaceC19071aM92461X11 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                InterfaceC19071a interfaceC19071aM92461X12 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                c80 c80VarMo45546M3 = mo45546M3(interfaceC19071aM92461X10, interfaceC19071aM92461X11, interfaceC19071aM92461X12);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, c80VarMo45546M3);
                return true;
            case 12:
                InterfaceC19071a interfaceC19071aM92461X13 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                String string5 = parcel.readString();
                mg0 mg0VarM52283a10 = lg0.m52283a6(parcel.readStrongBinder());
                int i18 = parcel.readInt();
                C8983fw.m49470h(parcel);
                en0 en0VarMo45549W1 = mo45549W1(interfaceC19071aM92461X13, string5, mg0VarM52283a10, i18);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, en0VarMo45549W1);
                return true;
            case 13:
                InterfaceC19071a interfaceC19071aM92461X14 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzr zzrVar4 = (zzr) C8983fw.m49464b(parcel, zzr.CREATOR);
                String string6 = parcel.readString();
                mg0 mg0VarM52283a11 = lg0.m52283a6(parcel.readStrongBinder());
                int i19 = parcel.readInt();
                C8983fw.m49470h(parcel);
                InterfaceC19449u0 interfaceC19449u0Mo45555i5 = mo45555i5(interfaceC19071aM92461X14, zzrVar4, string6, mg0VarM52283a11, i19);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19449u0Mo45555i5);
                return true;
            case 14:
                InterfaceC19071a interfaceC19071aM92461X15 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                mg0 mg0VarM52283a12 = lg0.m52283a6(parcel.readStrongBinder());
                int i20 = parcel.readInt();
                C8983fw.m49470h(parcel);
                gp0 gp0VarMo45556m2 = mo45556m2(interfaceC19071aM92461X15, mg0VarM52283a12, i20);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, gp0VarMo45556m2);
                return true;
            case 15:
                InterfaceC19071a interfaceC19071aM92461X16 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                mg0 mg0VarM52283a13 = lg0.m52283a6(parcel.readStrongBinder());
                int i21 = parcel.readInt();
                C8983fw.m49470h(parcel);
                uj0 uj0VarMo45544I2 = mo45544I2(interfaceC19071aM92461X16, mg0VarM52283a13, i21);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, uj0VarMo45544I2);
                return true;
            case 16:
                InterfaceC19071a interfaceC19071aM92461X17 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                mg0 mg0VarM52283a14 = lg0.m52283a6(parcel.readStrongBinder());
                int i22 = parcel.readInt();
                hc0 hc0VarM49688a6 = gc0.m49688a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                jc0 jc0VarMo45550X2 = mo45550X2(interfaceC19071aM92461X17, mg0VarM52283a14, i22, hc0VarM49688a6);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, jc0VarMo45550X2);
                return true;
            case 17:
                InterfaceC19071a interfaceC19071aM92461X18 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                mg0 mg0VarM52283a15 = lg0.m52283a6(parcel.readStrongBinder());
                int i23 = parcel.readInt();
                C8983fw.m49470h(parcel);
                InterfaceC19433r2 interfaceC19433r2Mo45558r3 = mo45558r3(interfaceC19071aM92461X18, mg0VarM52283a15, i23);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19433r2Mo45558r3);
                return true;
            case 18:
                InterfaceC19071a interfaceC19071aM92461X19 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                mg0 mg0VarM52283a16 = lg0.m52283a6(parcel.readStrongBinder());
                int i24 = parcel.readInt();
                C8983fw.m49470h(parcel);
                InterfaceC19360f1 interfaceC19360f1Mo45547R5 = mo45547R5(interfaceC19071aM92461X19, mg0VarM52283a16, i24);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19360f1Mo45547R5);
                return true;
            default:
                return false;
        }
    }
}
