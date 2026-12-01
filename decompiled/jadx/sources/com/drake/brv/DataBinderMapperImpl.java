package com.drake.brv;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.AbstractC0890e;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends AbstractC0890e {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f39981a = new SparseIntArray(0);

    /* JADX INFO: renamed from: com.drake.brv.DataBinderMapperImpl$a */
    public static class C8251a {

        /* JADX INFO: renamed from: a */
        public static final HashMap<String, Integer> f39982a = new HashMap<>(0);
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: a */
    public List<AbstractC0890e> mo4500a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: b */
    public AbstractC0901o mo4463b(InterfaceC0891f interfaceC0891f, View view, int i10) {
        if (f39981a.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        C3552j.m15396a("view must have a tag");
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: c */
    public AbstractC0901o mo4464c(InterfaceC0891f interfaceC0891f, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f39981a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        C3552j.m15396a("view must have a tag");
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: d */
    public int mo4465d(String str) {
        Integer num;
        if (str == null || (num = C8251a.f39982a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
