package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c40 {
    /* JADX INFO: renamed from: a */
    public static List m47589a() {
        ArrayList arrayList = new ArrayList();
        m47591c(arrayList, n50.m53279d("gad:dynamite_module:experiment_id", ""));
        m47591c(arrayList, b60.f44291a);
        m47591c(arrayList, b60.f44292b);
        m47591c(arrayList, b60.f44293c);
        m47591c(arrayList, b60.f44294d);
        m47591c(arrayList, b60.f44295e);
        m47591c(arrayList, b60.f44311u);
        m47591c(arrayList, b60.f44296f);
        m47591c(arrayList, b60.f44303m);
        m47591c(arrayList, b60.f44304n);
        m47591c(arrayList, b60.f44305o);
        m47591c(arrayList, b60.f44306p);
        m47591c(arrayList, b60.f44307q);
        m47591c(arrayList, b60.f44308r);
        m47591c(arrayList, b60.f44309s);
        m47591c(arrayList, b60.f44310t);
        m47591c(arrayList, b60.f44297g);
        m47591c(arrayList, b60.f44298h);
        m47591c(arrayList, b60.f44299i);
        m47591c(arrayList, b60.f44300j);
        m47591c(arrayList, b60.f44301k);
        m47591c(arrayList, b60.f44302l);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static List m47590b() {
        ArrayList arrayList = new ArrayList();
        m47591c(arrayList, r60.f55379a);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static void m47591c(List list, n50 n50Var) {
        String str = (String) n50Var.m53280e();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        list.add(str);
    }
}
