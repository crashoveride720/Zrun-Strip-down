package p405j4;

import android.os.Bundle;
import android.os.Parcel;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.List;
import p416jg.InterfaceC14884g;
import p618s2.C18339a;
import p631t2.C18612h;

/* JADX INFO: renamed from: j4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C14738d {
    /* JADX INFO: renamed from: a */
    public byte[] m76461a(List<C18339a> list, long j10) {
        ArrayList<Bundle> arrayListM90057b = C18612h.m90057b(list, new InterfaceC14884g() { // from class: j4.c
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return ((C18339a) obj).m89004d();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(C11807bt.f67028aL, arrayListM90057b);
        bundle.putLong("d", j10);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
