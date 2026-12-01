package p724x8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import p355h.C14083a;
import p400j.C14704d;
import p402j1.C14715a;
import p426k1.C15182h;

/* JADX INFO: renamed from: x8.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C20100f {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f99711a = true;

    /* JADX INFO: renamed from: a */
    public static Drawable m95303a(Context context, int i10, Resources.Theme theme) {
        return m95305c(context, context, i10, theme);
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m95304b(Context context, Context context2, int i10) {
        return m95305c(context, context2, i10, null);
    }

    /* JADX INFO: renamed from: c */
    public static Drawable m95305c(Context context, Context context2, int i10, Resources.Theme theme) {
        try {
            if (f99711a) {
                return m95307e(context2, i10, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e10) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e10;
            }
            return C14715a.m76423d(context2, i10);
        } catch (NoClassDefFoundError unused2) {
            f99711a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m95306d(context2, i10, theme);
    }

    /* JADX INFO: renamed from: d */
    public static Drawable m95306d(Context context, int i10, Resources.Theme theme) {
        return C15182h.m78401f(context.getResources(), i10, theme);
    }

    /* JADX INFO: renamed from: e */
    public static Drawable m95307e(Context context, int i10, Resources.Theme theme) {
        if (theme != null) {
            C14704d c14704d = new C14704d(context, theme);
            c14704d.m76363a(theme.getResources().getConfiguration());
            context = c14704d;
        }
        return C14083a.m74069b(context, i10);
    }
}
