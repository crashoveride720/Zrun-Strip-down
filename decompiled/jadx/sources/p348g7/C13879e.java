package p348g7;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.LifecycleOwner;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p355h.C14083a;
import p402j1.C14715a;
import p426k1.C15182h;

/* JADX INFO: renamed from: g7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13879e {
    /* JADX INFO: renamed from: a */
    public static final double m73624a(Context context) {
        try {
            Object objM76427h = C14715a.m76427h(context, ActivityManager.class);
            objM76427h.getClass();
            return ((ActivityManager) objM76427h).isLowRamDevice() ? 0.15d : 0.2d;
        } catch (Exception unused) {
            return 0.2d;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Context m73625b(Context context) {
        return context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c */
    public static final Drawable m73626c(Context context, int i10) {
        Drawable drawableM74069b = C14083a.m74069b(context, i10);
        if (drawableM74069b != null) {
            return drawableM74069b;
        }
        C13877d.m73623a("Invalid resource ID: ", i10);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final Drawable m73627d(Resources resources, int i10, Resources.Theme theme) {
        Drawable drawableM78401f = C15182h.m78401f(resources, i10, theme);
        if (drawableM78401f != null) {
            return drawableM78401f;
        }
        C13877d.m73623a("Invalid resource ID: ", i10);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC1035j m73628e(Context context) {
        Object baseContext = context;
        while (!(baseContext instanceof LifecycleOwner)) {
            if (!(baseContext instanceof ContextWrapper)) {
                return null;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        return ((LifecycleOwner) baseContext).getLifecycle();
    }

    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: f */
    public static final Drawable m73629f(Context context, Resources resources, int i10) throws XmlPullParserException, IOException {
        XmlResourceParser xml = resources.getXml(i10);
        int next = xml.next();
        while (next != 2 && next != 1) {
            next = xml.next();
        }
        if (next == 2) {
            return m73627d(resources, i10, context.getTheme());
        }
        throw new XmlPullParserException("No start tag found.");
    }

    /* JADX INFO: renamed from: g */
    public static final long m73630g(Context context) {
        int largeMemoryClass;
        try {
            Object objM76427h = C14715a.m76427h(context, ActivityManager.class);
            objM76427h.getClass();
            ActivityManager activityManager = (ActivityManager) objM76427h;
            largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
        } catch (Exception unused) {
            largeMemoryClass = 256;
        }
        return ((long) largeMemoryClass) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }
}
