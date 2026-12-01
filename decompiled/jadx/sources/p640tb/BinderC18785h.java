package p640tb;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import kg.AbstractC15407z;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: tb.h */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC18785h extends Binder {

    /* JADX INFO: renamed from: a */
    public static final int f95378a;

    static {
        f95378a = C15703m0.f83822a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC15407z<Bundle> m91150a(IBinder iBinder) {
        int i10;
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        int i11 = 0;
        int i12 = 1;
        while (i12 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i11);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i10 = parcelObtain2.readInt();
                        if (i10 == 1) {
                            aVarM79731s.mo79454a((Bundle) C15678a.m80393e(parcelObtain2.readBundle()));
                            i11++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i12 = i10;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        }
        return aVarM79731s.m79747m();
    }
}
