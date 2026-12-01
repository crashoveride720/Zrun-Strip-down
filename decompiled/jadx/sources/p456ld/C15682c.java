package p456ld;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.material.internal.ParcelableSparseArray;
import java.util.List;
import kg.AbstractC15407z;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: ld.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C15682c {
    /* JADX INFO: renamed from: a */
    public static void m80462a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) C15703m0.m80634j(C15682c.class.getClassLoader()));
        }
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC18790i> AbstractC15407z<T> m80463b(InterfaceC18790i.a<T> aVar, List<Bundle> list) {
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarM79731s.mo79454a(aVar.mo76066a((Bundle) C15678a.m80393e(list.get(i10))));
        }
        return aVarM79731s.m79747m();
    }

    /* JADX INFO: renamed from: c */
    public static <T extends InterfaceC18790i> List<T> m80464c(InterfaceC18790i.a<T> aVar, List<Bundle> list, List<T> list2) {
        return list == null ? list2 : m80463b(aVar, list);
    }

    /* JADX INFO: renamed from: d */
    public static <T extends InterfaceC18790i> SparseArray<T> m80465d(InterfaceC18790i.a<T> aVar, SparseArray<Bundle> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2;
        }
        ParcelableSparseArray parcelableSparseArray = (SparseArray<T>) new SparseArray(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            parcelableSparseArray.put(sparseArray.keyAt(i10), aVar.mo76066a(sparseArray.valueAt(i10)));
        }
        return parcelableSparseArray;
    }

    /* JADX INFO: renamed from: e */
    public static <T extends InterfaceC18790i> T m80466e(InterfaceC18790i.a<T> aVar, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (T) aVar.mo76066a(bundle);
    }

    /* JADX INFO: renamed from: f */
    public static <T extends InterfaceC18790i> T m80467f(InterfaceC18790i.a<T> aVar, Bundle bundle, T t10) {
        return bundle == null ? t10 : (T) aVar.mo76066a(bundle);
    }
}
