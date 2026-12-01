package fj;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import com.baidu.p057b.C3582i;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: renamed from: fj.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C13727e {

    /* JADX INFO: renamed from: a */
    public final Uri f76573a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f76574b;

    /* JADX INFO: renamed from: c */
    public final Integer f76575c;

    /* JADX INFO: renamed from: d */
    public boolean f76576d;

    /* JADX INFO: renamed from: e */
    public int f76577e;

    /* JADX INFO: renamed from: f */
    public int f76578f;

    /* JADX INFO: renamed from: g */
    public Rect f76579g;

    /* JADX INFO: renamed from: h */
    public boolean f76580h;

    public C13727e(Uri uri) {
        String string = uri.toString();
        if (string.startsWith("file:///") && !new File(string.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(string, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.f76574b = null;
        this.f76573a = uri;
        this.f76575c = null;
        this.f76576d = true;
    }

    /* JADX INFO: renamed from: a */
    public static C13727e m73108a(String str) {
        if (str != null) {
            return m73112o("file:///android_asset/".concat(str));
        }
        C3582i.m15514a("Asset name must not be null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C13727e m73109b(Bitmap bitmap) {
        if (bitmap != null) {
            return new C13727e(bitmap, false);
        }
        C3582i.m15514a("Bitmap must not be null");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static C13727e m73110k(int i10) {
        return new C13727e(i10);
    }

    /* JADX INFO: renamed from: n */
    public static C13727e m73111n(Uri uri) {
        if (uri != null) {
            return new C13727e(uri);
        }
        C3582i.m15514a("Uri must not be null");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static C13727e m73112o(String str) {
        if (str == null) {
            C3582i.m15514a("Uri must not be null");
            return null;
        }
        if (!str.contains("://")) {
            if (str.startsWith(WatchConstant.FAT_FS_ROOT)) {
                str = str.substring(1);
            }
            str = "file:///".concat(str);
        }
        return new C13727e(Uri.parse(str));
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m73113c() {
        return this.f76574b;
    }

    /* JADX INFO: renamed from: d */
    public final Integer m73114d() {
        return this.f76575c;
    }

    /* JADX INFO: renamed from: e */
    public final int m73115e() {
        return this.f76578f;
    }

    /* JADX INFO: renamed from: f */
    public final Rect m73116f() {
        return this.f76579g;
    }

    /* JADX INFO: renamed from: g */
    public final int m73117g() {
        return this.f76577e;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m73118h() {
        return this.f76576d;
    }

    /* JADX INFO: renamed from: i */
    public final Uri m73119i() {
        return this.f76573a;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m73120j() {
        return this.f76580h;
    }

    /* JADX INFO: renamed from: l */
    public C13727e m73121l(boolean z10) {
        this.f76576d = z10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C13727e m73122m() {
        return m73121l(true);
    }

    public C13727e(Bitmap bitmap, boolean z10) {
        this.f76574b = bitmap;
        this.f76573a = null;
        this.f76575c = null;
        this.f76576d = false;
        this.f76577e = bitmap.getWidth();
        this.f76578f = bitmap.getHeight();
        this.f76580h = z10;
    }

    public C13727e(int i10) {
        this.f76574b = null;
        this.f76573a = null;
        this.f76575c = Integer.valueOf(i10);
        this.f76576d = true;
    }
}
