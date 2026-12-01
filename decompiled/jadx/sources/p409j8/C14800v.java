package p409j8;

import android.content.res.Resources;
import com.blankj.utilcode.util.C8196h;
import java.util.IllegalFormatException;

/* JADX INFO: renamed from: j8.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C14800v {
    /* JADX INFO: renamed from: a */
    public static String m76698a(String str, Object... objArr) {
        if (str != null && objArr != null && objArr.length > 0) {
            try {
                return String.format(str, objArr);
            } catch (IllegalFormatException e10) {
                e10.printStackTrace();
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static String m76699b(int i10) {
        return m76700c(i10, null);
    }

    /* JADX INFO: renamed from: c */
    public static String m76700c(int i10, Object... objArr) {
        try {
            return m76698a(C8196h.m43469a().getString(i10), objArr);
        } catch (Resources.NotFoundException e10) {
            e10.printStackTrace();
            return String.valueOf(i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76701d(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isWhitespace(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }
}
