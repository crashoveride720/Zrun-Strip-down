package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zj5 {

    /* JADX INFO: renamed from: a */
    public final Map f61118a;

    /* JADX INFO: renamed from: b */
    public aj5 f61119b;

    public /* synthetic */ zj5(ml5 ml5Var, int i10, byte[] bArr) {
        Objects.requireNonNull(ml5Var);
        this.f61118a = new HashMap();
        this.f61119b = aj5.f42804b;
    }

    /* JADX INFO: renamed from: b */
    public static final aj5 m58717b(aj5 aj5Var, List list) {
        zi5 zi5Var = new zi5(aj5Var, null);
        HashSet hashSet = new HashSet(list);
        for (String str : aj5Var.m46292a()) {
            if (!hashSet.contains(str)) {
                zi5Var.m58715f(str);
            }
        }
        return zi5Var.m58716g();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m58718a(aj5 aj5Var) {
        for (Map.Entry entry : new HashMap(this.f61118a).entrySet()) {
            bj5 bj5Var = (bj5) entry.getKey();
            List list = (List) entry.getValue();
            if (!m58717b(aj5Var, list).equals(m58717b(this.f61119b, list))) {
                bj5Var.m47012k();
            }
        }
        this.f61119b = aj5Var;
    }
}
