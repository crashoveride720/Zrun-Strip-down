package pe;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: renamed from: pe.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C17457c {
    /* JADX INFO: renamed from: a */
    public static <T extends SafeParcelable> byte[] m85404a(T t10) {
        Parcel parcelObtain = Parcel.obtain();
        t10.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
