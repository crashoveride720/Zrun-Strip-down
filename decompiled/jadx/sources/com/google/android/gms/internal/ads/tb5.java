package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class tb5 {

    /* JADX INFO: renamed from: a */
    public static volatile int f56938a = 100;

    /* JADX INFO: renamed from: a */
    public abstract void mo56084a(Object obj, int i10, long j10);

    /* JADX INFO: renamed from: b */
    public abstract void mo56085b(Object obj, int i10, int i11);

    /* JADX INFO: renamed from: c */
    public abstract void mo56086c(Object obj, int i10, long j10);

    /* JADX INFO: renamed from: d */
    public abstract void mo56087d(Object obj, int i10, c85 c85Var);

    /* JADX INFO: renamed from: e */
    public abstract void mo56088e(Object obj, int i10, Object obj2);

    /* JADX INFO: renamed from: f */
    public abstract Object mo56089f();

    /* JADX INFO: renamed from: g */
    public abstract Object mo56090g(Object obj);

    /* JADX INFO: renamed from: h */
    public final boolean m56091h(Object obj, j85 j85Var, int i10) throws IOException {
        int iM51138A = j85Var.m51138A();
        int i11 = iM51138A >>> 3;
        int i12 = iM51138A & 7;
        if (i12 == 0) {
            mo56084a(obj, i11, j85Var.m51143F());
            return true;
        }
        if (i12 == 1) {
            mo56086c(obj, i11, j85Var.m51145H());
            return true;
        }
        if (i12 == 2) {
            mo56087d(obj, i11, j85Var.m51152O());
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                if (i10 != 0) {
                    return false;
                }
                q75.m54621a("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i12 == 5) {
                mo56085b(obj, i11, j85Var.m51146I());
                return true;
            }
            d85.m48117a();
            return false;
        }
        Object objMo56089f = mo56089f();
        int i13 = i11 << 3;
        int i14 = i10 + 1;
        if (i14 >= f56938a) {
            q75.m54621a("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (j85Var.m51184z() != Integer.MAX_VALUE && m56091h(objMo56089f, j85Var, i14)) {
        }
        if ((i13 | 4) == j85Var.m51138A()) {
            mo56088e(obj, i11, mo56090g(objMo56089f));
            return true;
        }
        q75.m54621a("Protocol message end-group tag did not match expected tag.");
        return false;
    }
}
