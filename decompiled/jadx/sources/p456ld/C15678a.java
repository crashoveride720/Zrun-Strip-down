package p456ld;

import android.text.TextUtils;
import com.umeng.analytics.pro.C11759a0;
import p614rp.C18246q0;

/* JADX INFO: renamed from: ld.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C15678a {
    /* JADX INFO: renamed from: a */
    public static void m80389a(boolean z10) {
        if (z10) {
            return;
        }
        C18246q0.m88765a();
    }

    /* JADX INFO: renamed from: b */
    public static void m80390b(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m80391c(int i10, int i11, int i12) {
        if (i10 < i11 || i10 >= i12) {
            throw new IndexOutOfBoundsException();
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static String m80392d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static <T> T m80393e(T t10) {
        t10.getClass();
        return t10;
    }

    /* JADX INFO: renamed from: f */
    public static void m80394f(boolean z10) {
        if (z10) {
            return;
        }
        C11759a0.m64510a();
    }

    /* JADX INFO: renamed from: g */
    public static void m80395g(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: h */
    public static <T> T m80396h(T t10) {
        if (t10 != null) {
            return t10;
        }
        C11759a0.m64510a();
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static <T> T m80397i(T t10, Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }
}
