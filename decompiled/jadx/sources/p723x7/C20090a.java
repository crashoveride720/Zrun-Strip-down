package p723x7;

import android.content.Context;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.util.List;
import java.util.Locale;
import p687vo.C19614g0;

/* JADX INFO: renamed from: x7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C20090a {

    /* JADX INFO: renamed from: a */
    public static final C20090a f99697a = new C20090a();

    /* JADX WARN: Code duplicated, block: B:16:0x0069 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static final Locale m95255a(Context context) {
        Locale locale;
        Locale locale2;
        context.getClass();
        String strM95257e = m95257e(f99697a, context, "key_default_language", null, 4, null);
        if (strM95257e != null) {
            List listM93879P0 = C19614g0.m93879P0(strM95257e, new String[]{JNISearchConst.LAYER_ID_DIVIDER}, false, 0, 6, null);
            int size = listM93879P0.size();
            if (size == 1) {
                locale = new Locale((String) listM93879P0.get(0));
            } else if (size != 2) {
                if (size != 3) {
                    locale2 = Locale.ENGLISH;
                } else {
                    locale = new Locale((String) listM93879P0.get(0), (String) listM93879P0.get(1), (String) listM93879P0.get(2));
                }
                if (locale2 != null) {
                    return locale2;
                }
            } else {
                locale = new Locale((String) listM93879P0.get(0), (String) listM93879P0.get(1));
            }
            locale2 = locale;
            if (locale2 != null) {
                return locale2;
            }
        }
        Locale locale3 = Locale.ENGLISH;
        locale3.getClass();
        return locale3;
    }

    /* JADX INFO: renamed from: b */
    public static final Locale m95256b(Context context) {
        Locale locale;
        context.getClass();
        String strM95257e = m95257e(f99697a, context, "key_language", null, 4, null);
        if (strM95257e != null) {
            List listM93879P0 = C19614g0.m93879P0(strM95257e, new String[]{JNISearchConst.LAYER_ID_DIVIDER}, false, 0, 6, null);
            int size = listM93879P0.size();
            if (size == 1) {
                locale = new Locale((String) listM93879P0.get(0));
            } else if (size != 2) {
                locale = size != 3 ? null : new Locale((String) listM93879P0.get(0), (String) listM93879P0.get(1), (String) listM93879P0.get(2));
            } else {
                locale = new Locale((String) listM93879P0.get(0), (String) listM93879P0.get(1));
            }
            if (locale != null) {
                return locale;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ String m95257e(C20090a c20090a, Context context, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return c20090a.m95260d(context, str, str2);
    }

    /* JADX INFO: renamed from: f */
    public static final void m95258f(Context context, Locale locale) {
        context.getClass();
        locale.getClass();
        Locale.setDefault(locale);
        C20090a c20090a = f99697a;
        String string = locale.toString();
        string.getClass();
        c20090a.m95261g(context, "key_language", string);
    }

    /* JADX INFO: renamed from: c */
    public final Locale m95259c(Context context, Locale locale) {
        context.getClass();
        locale.getClass();
        Locale localeM95256b = m95256b(context);
        if (localeM95256b != null) {
            return localeM95256b;
        }
        m95258f(context, locale);
        return locale;
    }

    /* JADX INFO: renamed from: d */
    public final String m95260d(Context context, String str, String str2) {
        return context.getSharedPreferences("pref_language", 0).getString(str, str2);
    }

    /* JADX INFO: renamed from: g */
    public final void m95261g(Context context, String str, String str2) {
        context.getSharedPreferences("pref_language", 0).edit().putString(str, str2).apply();
    }
}
