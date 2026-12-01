package p723x7;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import java.util.Locale;
import p687vo.C19606c0;

/* JADX INFO: renamed from: x7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C20093d {

    /* JADX INFO: renamed from: a */
    public static final C20093d f99705a = new C20093d();

    /* JADX INFO: renamed from: a */
    public final Context m95285a(Context context) {
        context.getClass();
        Resources resources = context.getResources();
        resources.getClass();
        Configuration configuration = resources.getConfiguration();
        configuration.getClass();
        Locale localeM95286b = m95286b(configuration);
        Locale localeM95259c = C20090a.f99697a.m95259c(context, C20090a.m95255a(context));
        if (!m95287c(localeM95286b, localeM95259c)) {
            return context;
        }
        C20092c c20092c = new C20092c(context);
        LocaleList localeList = new LocaleList(localeM95259c);
        LocaleList.setDefault(localeList);
        Configuration configuration2 = new Configuration();
        configuration2.setLocale(localeM95259c);
        configuration2.setLocales(localeList);
        Context contextCreateConfigurationContext = c20092c.createConfigurationContext(configuration2);
        contextCreateConfigurationContext.getClass();
        return contextCreateConfigurationContext;
    }

    /* JADX INFO: renamed from: b */
    public final Locale m95286b(Configuration configuration) {
        configuration.getClass();
        Locale locale = configuration.getLocales().get(0);
        locale.getClass();
        return locale;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m95287c(Locale locale, Locale locale2) {
        return !C19606c0.m93815H(locale.toString(), locale2.toString(), true);
    }
}
