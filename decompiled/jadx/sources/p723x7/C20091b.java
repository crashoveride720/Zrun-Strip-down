package p723x7;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: x7.b */
/* JADX INFO: loaded from: classes.dex */
public class C20091b {

    /* JADX INFO: renamed from: e */
    public static final a f99698e = new a(null);

    /* JADX INFO: renamed from: a */
    public boolean f99699a;

    /* JADX INFO: renamed from: b */
    public Locale f99700b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<InterfaceC20094e> f99701c;

    /* JADX INFO: renamed from: d */
    public final Activity f99702d;

    /* JADX INFO: renamed from: x7.b$b */
    public static final class b implements Runnable {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f99704b;

        public b(Context context) {
            this.f99704b = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C20091b.this.m95267f(this.f99704b);
            C20091b.this.m95265d();
        }
    }

    public C20091b(Activity activity) {
        activity.getClass();
        this.f99702d = activity;
        this.f99701c = new ArrayList<>();
    }

    /* JADX INFO: renamed from: c */
    public final void m95264c(InterfaceC20094e interfaceC20094e) {
        interfaceC20094e.getClass();
        this.f99701c.add(interfaceC20094e);
    }

    /* JADX INFO: renamed from: d */
    public final void m95265d() {
        if (this.f99699a) {
            m95275n();
            this.f99699a = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m95266e() {
        Intent intent = this.f99702d.getIntent();
        if (intent != null ? intent.getBooleanExtra("activity_locale_changed", false) : false) {
            this.f99699a = true;
            Intent intent2 = this.f99702d.getIntent();
            if (intent2 != null) {
                intent2.removeExtra("activity_locale_changed");
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m95267f(Context context) {
        Locale localeM95259c = C20090a.f99697a.m95259c(context, C20090a.m95255a(context));
        Locale locale = this.f99700b;
        if (locale == null) {
            C15526s.m79949m("currentLanguage");
        }
        if (m95271j(locale, localeM95259c)) {
            return;
        }
        this.f99699a = true;
        m95272k();
    }

    /* JADX INFO: renamed from: g */
    public final Context m95268g(Context context) {
        context.getClass();
        return C20093d.f99705a.m95285a(context);
    }

    /* JADX INFO: renamed from: h */
    public final Locale m95269h(Context context) {
        context.getClass();
        return C20090a.f99697a.m95259c(context, C20090a.m95255a(context));
    }

    /* JADX INFO: renamed from: i */
    public final Resources m95270i(Resources resources) {
        resources.getClass();
        Locale localeM95256b = C20090a.m95256b(this.f99702d);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            LocaleList localeList = new LocaleList(localeM95256b);
            LocaleList.setDefault(localeList);
            Configuration configuration = new Configuration();
            configuration.setLocale(localeM95256b);
            configuration.setLocales(localeList);
            configuration.setLayoutDirection(localeM95256b);
            Context contextCreateConfigurationContext = this.f99702d.createConfigurationContext(configuration);
            contextCreateConfigurationContext.getClass();
            Resources resources2 = contextCreateConfigurationContext.getResources();
            resources2.getClass();
            return resources2;
        }
        if (i10 > 28) {
            Configuration configuration2 = new Configuration();
            configuration2.locale = localeM95256b;
            configuration2.setLayoutDirection(localeM95256b);
            resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
            return resources;
        }
        LocaleList localeList2 = new LocaleList(localeM95256b);
        LocaleList.setDefault(localeList2);
        Configuration configuration3 = resources.getConfiguration();
        configuration3.setLocale(localeM95256b);
        configuration3.setLocales(localeList2);
        configuration3.setLayoutDirection(localeM95256b);
        return resources;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m95271j(Locale locale, Locale locale2) {
        return C15526s.m79938b(locale.toString(), locale2.toString());
    }

    /* JADX INFO: renamed from: k */
    public final void m95272k() {
        m95276o();
        if (this.f99702d.getIntent() == null) {
            this.f99702d.setIntent(new Intent());
        }
        this.f99702d.getIntent().putExtra("activity_locale_changed", true);
        this.f99702d.recreate();
    }

    /* JADX INFO: renamed from: l */
    public final void m95273l() {
        m95283v();
        m95266e();
    }

    /* JADX INFO: renamed from: m */
    public final void m95274m(Context context) {
        context.getClass();
        new Handler(Looper.getMainLooper()).post(new b(context));
    }

    /* JADX INFO: renamed from: n */
    public final void m95275n() {
        Iterator<InterfaceC20094e> it = this.f99701c.iterator();
        while (it.hasNext()) {
            it.next().onAfterLocaleChanged();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m95276o() {
        Iterator<InterfaceC20094e> it = this.f99701c.iterator();
        while (it.hasNext()) {
            it.next().onBeforeLocaleChanged();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m95277p(Context context, String str) {
        context.getClass();
        str.getClass();
        m95279r(context, new Locale(str));
    }

    /* JADX INFO: renamed from: q */
    public final void m95278q(Context context, String str, String str2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        m95279r(context, new Locale(str, str2));
    }

    /* JADX INFO: renamed from: r */
    public final void m95279r(Context context, Locale locale) {
        context.getClass();
        locale.getClass();
        if (m95271j(locale, C20090a.f99697a.m95259c(context, C20090a.m95255a(context)))) {
            return;
        }
        C20090a.m95258f(this.f99702d, locale);
        m95272k();
    }

    /* JADX INFO: renamed from: s */
    public final void m95280s(Context context, String str) {
        context.getClass();
        str.getClass();
        m95282u(context, new Locale(str));
    }

    /* JADX INFO: renamed from: t */
    public final void m95281t(Context context, String str, String str2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        m95282u(context, new Locale(str, str2));
    }

    /* JADX INFO: renamed from: u */
    public final void m95282u(Context context, Locale locale) {
        context.getClass();
        locale.getClass();
        if (m95271j(locale, C20090a.f99697a.m95259c(context, C20090a.m95255a(context)))) {
            return;
        }
        C20090a.m95258f(this.f99702d, locale);
    }

    /* JADX INFO: renamed from: v */
    public final void m95283v() {
        Locale localeM95256b = C20090a.m95256b(this.f99702d);
        if (localeM95256b != null) {
            this.f99700b = localeM95256b;
        } else {
            m95267f(this.f99702d);
        }
    }

    /* JADX INFO: renamed from: w */
    public final Configuration m95284w(Context context) {
        context.getClass();
        Locale localeM95259c = C20090a.f99697a.m95259c(context, C20090a.m95255a(context));
        Configuration configuration = new Configuration();
        LocaleList localeList = new LocaleList(localeM95259c);
        LocaleList.setDefault(localeList);
        configuration.setLocale(localeM95259c);
        configuration.setLocales(localeList);
        return configuration;
    }

    /* JADX INFO: renamed from: x7.b$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }
}
