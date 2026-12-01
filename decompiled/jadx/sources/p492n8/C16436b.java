package p492n8;

import android.net.Uri;

/* JADX INFO: renamed from: n8.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16436b {
    /* JADX INFO: renamed from: a */
    public static boolean m82692a(Uri uri) {
        return m82694c(uri) && uri.getPathSegments().contains("picker");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m82693b(Uri uri) {
        return m82694c(uri) && !m82697f(uri);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m82694c(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m82695d(Uri uri) {
        return m82694c(uri) && m82697f(uri);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m82696e(int i10, int i11) {
        return i10 != Integer.MIN_VALUE && i11 != Integer.MIN_VALUE && i10 <= 512 && i11 <= 384;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m82697f(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
