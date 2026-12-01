package p755yc;

import android.os.Bundle;
import android.os.Parcel;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import kg.AbstractC15407z;
import p456ld.C15678a;
import p456ld.C15682c;

/* JADX INFO: renamed from: yc.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C20610c {
    /* JADX INFO: renamed from: a */
    public AbstractC15407z<C20609b> m97179a(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return C15682c.m80463b(C20609b.f101389s, (ArrayList) C15678a.m80393e(bundle.getParcelableArrayList(C11807bt.f67028aL)));
    }
}
