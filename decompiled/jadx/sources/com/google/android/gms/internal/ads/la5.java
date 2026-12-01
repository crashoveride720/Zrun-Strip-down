package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class la5 {

    /* JADX INFO: renamed from: a */
    public final ka5 f51912a;

    public la5(fc5 fc5Var, Object obj, fc5 fc5Var2, Object obj2) {
        this.f51912a = new ka5(fc5Var, "", fc5Var2, obj2);
    }

    /* JADX INFO: renamed from: a */
    public static la5 m52224a(fc5 fc5Var, Object obj, fc5 fc5Var2, Object obj2) {
        return new la5(fc5Var, "", fc5Var2, obj2);
    }

    /* JADX INFO: renamed from: b */
    public static void m52225b(o85 o85Var, ka5 ka5Var, Object obj, Object obj2) throws IOException {
        y85.m58165e(o85Var, ka5Var.f51275a, 1, obj);
        y85.m58165e(o85Var, ka5Var.f51277c, 2, obj2);
    }

    /* JADX INFO: renamed from: c */
    public static int m52226c(ka5 ka5Var, Object obj, Object obj2) {
        return y85.m58166f(ka5Var.f51275a, 1, obj) + y85.m58166f(ka5Var.f51277c, 2, obj2);
    }

    /* JADX INFO: renamed from: d */
    public final int m52227d(int i10, Object obj, Object obj2) {
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10 << 3) * 9;
        int iM52226c = m52226c(this.f51912a, obj, obj2);
        return ((352 - iNumberOfLeadingZeros) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iM52226c) * 9)) >>> 6) + iM52226c;
    }

    /* JADX INFO: renamed from: e */
    public final ka5 m52228e() {
        return this.f51912a;
    }
}
