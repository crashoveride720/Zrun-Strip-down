package p634t5;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.umeng.analytics.pro.C11807bt;
import p490n6.C16412h0;

/* JADX INFO: renamed from: t5.a */
/* JADX INFO: loaded from: classes.dex */
public class C18690a {
    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC18693d> T m90715a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).getVersionedParcel();
        }
        C16412h0.m82600a("Invalid parcel");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC18693d> T m90716b(Bundle bundle, String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(C18690a.class.getClassLoader());
            return (T) m90715a(bundle2.getParcelable(C11807bt.f67018aB));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m90717c(Bundle bundle, String str, InterfaceC18693d interfaceC18693d) {
        if (interfaceC18693d == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(C11807bt.f67018aB, m90718d(interfaceC18693d));
        bundle.putParcelable(str, bundle2);
    }

    /* JADX INFO: renamed from: d */
    public static Parcelable m90718d(InterfaceC18693d interfaceC18693d) {
        return new ParcelImpl(interfaceC18693d);
    }
}
