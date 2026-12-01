package p781zd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: zd.o0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC21189o0 extends BinderC8945ew implements InterfaceC21192p0 {
    public AbstractBinderC21189o0() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            String string = parcel.readString();
            String string2 = parcel.readString();
            C8983fw.m49470h(parcel);
            boolean zZze = zze(interfaceC19071aM92461X, string, string2);
            parcel2.writeNoException();
            parcel2.writeInt(zZze ? 1 : 0);
        } else if (i10 == 2) {
            InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            zzf(interfaceC19071aM92461X2);
            parcel2.writeNoException();
        } else {
            if (i10 != 3) {
                return false;
            }
            InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            zza zzaVar = (zza) C8983fw.m49464b(parcel, zza.CREATOR);
            C8983fw.m49470h(parcel);
            boolean zZzg = zzg(interfaceC19071aM92461X3, zzaVar);
            parcel2.writeNoException();
            parcel2.writeInt(zZzg ? 1 : 0);
        }
        return true;
    }
}
