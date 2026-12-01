package p038c0;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: renamed from: c0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2071e {

    /* JADX INFO: renamed from: c0.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Context m8851a(Context context, String str) {
            return context.createAttributionContext(str);
        }

        /* JADX INFO: renamed from: b */
        public static String m8852b(Context context) {
            return context.getAttributionTag();
        }
    }

    /* JADX INFO: renamed from: c0.e$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Context m8853a(Context context, int i10) {
            return context.createDeviceContext(i10);
        }

        /* JADX INFO: renamed from: b */
        public static int m8854b(Context context) {
            return context.getDeviceId();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m8849a(Context context) {
        int iM8854b;
        Context applicationContext = context.getApplicationContext();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34 && (iM8854b = b.m8854b(context)) != b.m8854b(applicationContext)) {
            applicationContext = b.m8853a(applicationContext, iM8854b);
        }
        if (i10 >= 30) {
            String strM8852b = a.m8852b(context);
            if (!Objects.equals(strM8852b, a.m8852b(applicationContext))) {
                return a.m8851a(applicationContext, strM8852b);
            }
        }
        return applicationContext;
    }

    /* JADX INFO: renamed from: b */
    public static Application m8850b(Context context) {
        for (Context contextM8849a = m8849a(context); contextM8849a instanceof ContextWrapper; contextM8849a = ((ContextWrapper) contextM8849a).getBaseContext()) {
            if (contextM8849a instanceof Application) {
                return (Application) contextM8849a;
            }
        }
        return null;
    }
}
