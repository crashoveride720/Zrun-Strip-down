package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import com.umeng.analytics.pro.C11759a0;
import org.bouncycastle.util.C17356a;
import p490n6.C16412h0;
import p515od.C16755h;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class g64 {
    /* JADX INFO: renamed from: a */
    public static void m49630a(boolean z10) {
        if (z10) {
            return;
        }
        C18246q0.m88765a();
    }

    /* JADX INFO: renamed from: b */
    public static void m49631b(boolean z10, Object obj) {
        if (z10) {
            return;
        }
        C16412h0.m82600a((String) obj);
    }

    /* JADX INFO: renamed from: c */
    public static void m49632c(boolean z10, String str, char c10) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(y64.m58148d(str, Character.valueOf(c10)));
    }

    /* JADX INFO: renamed from: d */
    public static void m49633d(boolean z10, String str, int i10) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(y64.m58148d(str, Integer.valueOf(i10)));
    }

    /* JADX INFO: renamed from: e */
    public static void m49634e(boolean z10, String str, long j10) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(y64.m58148d(str, Long.valueOf(j10)));
    }

    /* JADX INFO: renamed from: f */
    public static void m49635f(boolean z10, String str, Object obj) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(y64.m58148d(str, obj));
    }

    /* JADX INFO: renamed from: g */
    public static void m49636g(boolean z10, String str, int i10, int i11) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(y64.m58148d(str, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    /* JADX INFO: renamed from: h */
    public static void m49637h(boolean z10) {
        if (z10) {
            return;
        }
        C11759a0.m64510a();
    }

    /* JADX INFO: renamed from: i */
    public static void m49638i(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object m49639j(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        C3582i.m15514a((String) obj2);
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static Object m49640k(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        C3582i.m15514a(y64.m58148d(str, obj2));
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static int m49641l(int i10, int i11, String str) {
        String strM58148d;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strM58148d = y64.m58148d("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                C16755h.m83887a(String.valueOf(i11).length() + 15, "negative size: ", i11);
                return 0;
            }
            strM58148d = y64.m58148d("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strM58148d);
    }

    /* JADX INFO: renamed from: m */
    public static int m49642m(int i10, int i11, String str) {
        if (i10 >= 0 && i10 <= i11) {
            return i10;
        }
        C17356a.m84810a(m49644o(i10, i11, "index"));
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public static void m49643n(int i10, int i11, int i12) {
        String strM49644o;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM49644o = m49644o(i10, i12, "start index");
            } else {
                strM49644o = (i11 < 0 || i11 > i12) ? m49644o(i11, i12, "end index") : y64.m58148d("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM49644o);
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m49644o(int i10, int i11, String str) {
        if (i10 < 0) {
            return y64.m58148d("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return y64.m58148d("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        C16755h.m83887a(String.valueOf(i11).length() + 15, "negative size: ", i11);
        return null;
    }
}
