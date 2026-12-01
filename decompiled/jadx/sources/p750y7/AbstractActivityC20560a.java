package p750y7;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.ActivityC0509d;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p723x7.C20091b;
import p723x7.InterfaceC20094e;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: y7.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC20560a extends ActivityC0509d implements InterfaceC20094e {
    private final InterfaceC20227i localizationDelegate$delegate;

    /* JADX INFO: renamed from: y7.a$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20091b> {
        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C20091b invoke() {
            return new C20091b(AbstractActivityC20560a.this);
        }
    }

    public AbstractActivityC20560a() {
        this.localizationDelegate$delegate = C20228j.m95603a(new a());
    }

    private final C20091b getLocalizationDelegate() {
        return (C20091b) this.localizationDelegate$delegate.getValue();
    }

    @Override // androidx.appcompat.app.ActivityC0509d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        context.getClass();
        applyOverrideConfiguration(getLocalizationDelegate().m95284w(context));
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        C20091b localizationDelegate = getLocalizationDelegate();
        Context applicationContext = super.getApplicationContext();
        applicationContext.getClass();
        return localizationDelegate.m95268g(applicationContext);
    }

    @Override // android.content.ContextWrapper
    public Context getBaseContext() {
        C20091b localizationDelegate = getLocalizationDelegate();
        Context baseContext = super.getBaseContext();
        baseContext.getClass();
        return localizationDelegate.m95268g(baseContext);
    }

    public final Locale getCurrentLanguage() {
        return getLocalizationDelegate().m95269h(this);
    }

    @Override // androidx.appcompat.app.ActivityC0509d, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        C20091b localizationDelegate = getLocalizationDelegate();
        Resources resources = super.getResources();
        resources.getClass();
        return localizationDelegate.m95270i(resources);
    }

    @Override // p723x7.InterfaceC20094e
    public void onAfterLocaleChanged() {
    }

    @Override // p723x7.InterfaceC20094e
    public void onBeforeLocaleChanged() {
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        getLocalizationDelegate().m95264c(this);
        getLocalizationDelegate().m95273l();
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getLocalizationDelegate().m95274m(this);
    }

    public final void setLanguage(String str, String str2) {
        str.getClass();
        str2.getClass();
        getLocalizationDelegate().m95278q(this, str, str2);
    }

    public final void setLanguageWithoutNotification(String str, String str2) {
        str.getClass();
        str2.getClass();
        getLocalizationDelegate().m95281t(this, str, str2);
    }

    public final void setLanguage(String str) {
        str.getClass();
        getLocalizationDelegate().m95277p(this, str);
    }

    public final void setLanguageWithoutNotification(String str) {
        str.getClass();
        getLocalizationDelegate().m95280s(this, str);
    }

    public AbstractActivityC20560a(int i10) {
        super(i10);
        this.localizationDelegate$delegate = C20228j.m95603a(new a());
    }

    public final void setLanguage(Locale locale) {
        locale.getClass();
        getLocalizationDelegate().m95279r(this, locale);
    }

    public final void setLanguageWithoutNotification(Locale locale) {
        locale.getClass();
        getLocalizationDelegate().m95282u(this, locale);
    }
}
