package com.zijun.baidu;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.AbstractC0890e;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.baidu.p055ar.C2968b0;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import lk.C15750b;
import lk.C15752d;

/* JADX INFO: loaded from: classes5.dex */
public class DataBinderMapperImpl extends AbstractC0890e {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f69393a;

    /* JADX INFO: renamed from: com.zijun.baidu.DataBinderMapperImpl$a */
    public static class C12172a {

        /* JADX INFO: renamed from: a */
        public static final HashMap<String, Integer> f69394a;

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            f69394a = map;
            map.put("layout/activity_navigation_0", Integer.valueOf(R$layout.activity_navigation));
            map.put("layout/item_poi_0", Integer.valueOf(R$layout.item_poi));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        f69393a = sparseIntArray;
        sparseIntArray.put(R$layout.activity_navigation, 1);
        sparseIntArray.put(R$layout.item_poi, 2);
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: a */
    public List<AbstractC0890e> mo4500a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.drake.brv.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: b */
    public AbstractC0901o mo4463b(InterfaceC0891f interfaceC0891f, View view, int i10) {
        int i11 = f69393a.get(i10);
        if (i11 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            C3552j.m15396a("view must have a tag");
            return null;
        }
        if (i11 == 1) {
            if ("layout/activity_navigation_0".equals(tag)) {
                return new C15750b(interfaceC0891f, view);
            }
            C2968b0.m13077a("The tag for activity_navigation is invalid. Received: ", tag);
            return null;
        }
        if (i11 != 2) {
            return null;
        }
        if ("layout/item_poi_0".equals(tag)) {
            return new C15752d(interfaceC0891f, view);
        }
        C2968b0.m13077a("The tag for item_poi is invalid. Received: ", tag);
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: c */
    public AbstractC0901o mo4464c(InterfaceC0891f interfaceC0891f, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f69393a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        C3552j.m15396a("view must have a tag");
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: d */
    public int mo4465d(String str) {
        Integer num;
        if (str == null || (num = C12172a.f69394a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
