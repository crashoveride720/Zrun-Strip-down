package p382i1;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: i1.r */
/* JADX INFO: loaded from: classes.dex */
public final class C14452r {

    /* JADX INFO: renamed from: c */
    public static final Object f79384c = new Object();

    /* JADX INFO: renamed from: d */
    public static Set<String> f79385d = new HashSet();

    /* JADX INFO: renamed from: e */
    public static final Object f79386e = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f79387a;

    /* JADX INFO: renamed from: b */
    public final NotificationManager f79388b;

    /* JADX INFO: renamed from: i1.r$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m75548a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    public C14452r(Context context) {
        this.f79387a = context;
        this.f79388b = (NotificationManager) context.getSystemService("notification");
    }

    /* JADX INFO: renamed from: b */
    public static C14452r m75546b(Context context) {
        return new C14452r(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m75547a() {
        return a.m75548a(this.f79388b);
    }
}
