package androidx.databinding.library.baseAdapters;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.AbstractC0890e;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends AbstractC0890e {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f3910a = new SparseIntArray(0);

    /* JADX INFO: renamed from: androidx.databinding.library.baseAdapters.DataBinderMapperImpl$a */
    public static class C0898a {

        /* JADX INFO: renamed from: a */
        public static final HashMap<String, Integer> f3911a = new HashMap<>(0);
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: a */
    public List<AbstractC0890e> mo4500a() {
        return new ArrayList(0);
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: b */
    public AbstractC0901o mo4463b(InterfaceC0891f interfaceC0891f, View view, int i10) {
        if (f3910a.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        C3552j.m15396a("view must have a tag");
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: c */
    public AbstractC0901o mo4464c(InterfaceC0891f interfaceC0891f, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f3910a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        C3552j.m15396a("view must have a tag");
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: d */
    public int mo4465d(String str) {
        Integer num;
        if (str == null || (num = C0898a.f3911a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
