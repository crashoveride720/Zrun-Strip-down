package p661ui;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import dj.C13124j;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: renamed from: ui.b */
/* JADX INFO: loaded from: classes2.dex */
public class C19086b {
    /* JADX INFO: renamed from: a */
    public static void m92506a(Context context, Locale locale) {
        m92507b(context, locale, false);
    }

    /* JADX INFO: renamed from: b */
    public static void m92507b(Context context, Locale locale, boolean z10) {
        if (z10) {
            C13124j.m70558d().m70560f("KEY_LOCALE", "VALUE_FOLLOW_SYSTEM");
        } else {
            String language = locale.getLanguage();
            String country = locale.getCountry();
            C13124j.m70558d().m70560f("KEY_LOCALE", language + "$" + country);
        }
        m92511f(context, locale);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m92508c(CharSequence charSequence, CharSequence charSequence2) {
        int length;
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || (length = charSequence.length()) != charSequence2.length()) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static void m92509d(Context context, int i10) {
        WeakReference weakReference = new WeakReference(context);
        if (i10 >= 0) {
            m92506a((Context) weakReference.get(), C19085a.m92505a(i10));
        } else {
            m92510e((Context) weakReference.get());
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m92510e(Context context) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration.setLocale(configuration.locale);
        context.createConfigurationContext(configuration);
        resources.updateConfiguration(configuration, displayMetrics);
    }

    /* JADX INFO: renamed from: f */
    public static void m92511f(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        Locale locale2 = configuration.locale;
        if (m92508c(locale2.getLanguage(), locale.getLanguage()) && m92508c(locale2.getCountry(), locale.getCountry())) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration.setLocale(locale);
        context.createConfigurationContext(configuration);
        resources.updateConfiguration(configuration, displayMetrics);
    }
}
