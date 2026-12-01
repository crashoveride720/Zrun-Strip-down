package p409j8;

import android.text.TextUtils;
import com.blankj.utilcode.util.C8196h;
import com.blankj.utilcode.util.C8198j;
import java.io.File;
import org.bouncycastle.math.C17283a;

/* JADX INFO: renamed from: j8.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C14792n {

    /* JADX INFO: renamed from: a */
    public static final char f80537a = File.separatorChar;

    /* JADX INFO: renamed from: a */
    public static String m76665a(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: b */
    public static String m76666b() {
        return !C8198j.m43535y() ? "" : m76665a(C8196h.m43469a().getExternalCacheDir());
    }

    /* JADX INFO: renamed from: c */
    public static String m76667c() {
        File externalCacheDir;
        return (C8198j.m43535y() && (externalCacheDir = C8196h.m43469a().getExternalCacheDir()) != null) ? m76665a(externalCacheDir.getParentFile()) : "";
    }

    /* JADX INFO: renamed from: d */
    public static String m76668d() {
        return m76665a(C8196h.m43469a().getCacheDir());
    }

    /* JADX INFO: renamed from: e */
    public static String m76669e() {
        return m76665a(C8196h.m43469a().getFilesDir());
    }

    /* JADX INFO: renamed from: f */
    public static String m76670f(String str) {
        char[] charArray = str.toCharArray();
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < charArray.length; i12++) {
            if (charArray[i12] != f80537a) {
                if (i10 == -1) {
                    i10 = i12;
                }
                i11 = i12;
            }
        }
        if (i10 >= 0 && i11 >= i10) {
            return str.substring(i10, i11 + 1);
        }
        C17283a.m84787a("segment of <", str, "> is illegal");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static String m76671g(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if (str == null) {
            str = "";
        }
        int length = str.length();
        String strM76670f = m76670f(str2);
        if (length == 0) {
            return f80537a + strM76670f;
        }
        char cCharAt = str.charAt(length - 1);
        char c10 = f80537a;
        if (cCharAt == c10) {
            return str + strM76670f;
        }
        return str + c10 + strM76670f;
    }
}
