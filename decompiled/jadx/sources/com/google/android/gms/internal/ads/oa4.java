package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class oa4 {
    /* JADX INFO: renamed from: a */
    public static ArrayList m53776a(Iterator it) {
        ArrayList arrayList = new ArrayList();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m53777b(int i10) {
        g84.m49658b(i10, "initialArraySize");
        return new ArrayList(i10);
    }

    /* JADX INFO: renamed from: c */
    public static List m53778c(List list, x54 x54Var) {
        return list instanceof RandomAccess ? new ja4(list, x54Var) : new na4(list, x54Var);
    }
}
