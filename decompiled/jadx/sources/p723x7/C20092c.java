package p723x7;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: x7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C20092c extends ContextWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20092c(Context context) {
        super(context);
        context.getClass();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Locale localeM95259c = C20090a.f99697a.m95259c(this, C20090a.m95255a(this));
        Configuration configuration = new Configuration();
        configuration.setLocales(new LocaleList(localeM95259c));
        Context contextCreateConfigurationContext = createConfigurationContext(configuration);
        contextCreateConfigurationContext.getClass();
        Resources resources = contextCreateConfigurationContext.getResources();
        resources.getClass();
        return resources;
    }
}
