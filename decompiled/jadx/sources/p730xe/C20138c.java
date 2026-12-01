package p730xe;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: xe.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C20138c {

    /* JADX INFO: renamed from: a */
    public static final ClassLoader f99754a = C20138c.class.getClassLoader();

    /* JADX INFO: renamed from: a */
    public static <T extends Parcelable> T m95340a(Parcel parcel, Parcelable.Creator<T> creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m95341b(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static void m95342c(Parcel parcel, IInterface iInterface) {
        parcel.writeStrongBinder(iInterface);
    }
}
