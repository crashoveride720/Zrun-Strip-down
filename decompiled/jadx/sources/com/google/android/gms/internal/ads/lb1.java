package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.Spanned;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class lb1 {

    /* JADX INFO: renamed from: a */
    public static final String f51921a;

    /* JADX INFO: renamed from: b */
    public static final String f51922b;

    /* JADX INFO: renamed from: c */
    public static final String f51923c;

    /* JADX INFO: renamed from: d */
    public static final String f51924d;

    /* JADX INFO: renamed from: e */
    public static final String f51925e;

    static {
        String str = m93.f52494a;
        f51921a = Integer.toString(0, 36);
        f51922b = Integer.toString(1, 36);
        f51923c = Integer.toString(2, 36);
        f51924d = Integer.toString(3, 36);
        f51925e = Integer.toString(4, 36);
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m52233a(Spanned spanned) {
        ArrayList arrayList = new ArrayList();
        for (nd1 nd1Var : (nd1[]) spanned.getSpans(0, spanned.length(), nd1.class)) {
            arrayList.add(m52234b(spanned, nd1Var, 1, nd1Var.m53393a()));
        }
        for (pf1 pf1Var : (pf1[]) spanned.getSpans(0, spanned.length(), pf1.class)) {
            arrayList.add(m52234b(spanned, pf1Var, 2, pf1Var.m54249a()));
        }
        for (mc1 mc1Var : (mc1[]) spanned.getSpans(0, spanned.length(), mc1.class)) {
            arrayList.add(m52234b(spanned, mc1Var, 3, null));
        }
        for (qg1 qg1Var : (qg1[]) spanned.getSpans(0, spanned.length(), qg1.class)) {
            arrayList.add(m52234b(spanned, qg1Var, 4, qg1Var.m54693a()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m52234b(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f51921a, spanned.getSpanStart(obj));
        bundle2.putInt(f51922b, spanned.getSpanEnd(obj));
        bundle2.putInt(f51923c, spanned.getSpanFlags(obj));
        bundle2.putInt(f51924d, i10);
        if (bundle != null) {
            bundle2.putBundle(f51925e, bundle);
        }
        return bundle2;
    }
}
