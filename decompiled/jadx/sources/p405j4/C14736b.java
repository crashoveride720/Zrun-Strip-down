package p405j4;

import android.os.Bundle;
import android.os.Parcel;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import p416jg.InterfaceC14884g;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18612h;

/* JADX INFO: renamed from: j4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C14736b {
    /* JADX INFO: renamed from: a */
    public C14739e m76460a(long j10, byte[] bArr, int i10, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i10, i11);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new C14739e(C18612h.m90056a(new InterfaceC14884g() { // from class: j4.a
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return C18339a.m89001b((Bundle) obj);
            }
        }, (ArrayList) C18598a.m90016e(bundle.getParcelableArrayList(C11807bt.f67028aL))), j10, bundle.getLong("d"));
    }
}
