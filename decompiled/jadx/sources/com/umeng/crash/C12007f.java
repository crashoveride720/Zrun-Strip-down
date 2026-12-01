package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.umeng.crash.f */
/* JADX INFO: loaded from: classes5.dex */
final class C12007f {

    /* JADX INFO: renamed from: com.umeng.crash.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo65938a(String str, OutputStream outputStream) throws IOException;

        /* JADX INFO: renamed from: a */
        void mo65939a(String str, String str2);
    }

    /* JADX INFO: renamed from: com.umeng.crash.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        a f68603a;

        /* JADX INFO: renamed from: b */
        boolean f68604b;

        /* JADX INFO: renamed from: c */
        boolean f68605c;

        /* JADX INFO: renamed from: d */
        boolean f68606d;

        /* JADX INFO: renamed from: e */
        boolean f68607e;

        /* JADX INFO: renamed from: g */
        boolean f68609g;

        /* JADX INFO: renamed from: h */
        boolean f68610h;

        /* JADX INFO: renamed from: j */
        boolean f68612j;

        /* JADX INFO: renamed from: l */
        boolean f68614l;

        /* JADX INFO: renamed from: m */
        boolean f68615m;

        /* JADX INFO: renamed from: q */
        boolean f68619q;

        /* JADX INFO: renamed from: f */
        boolean f68608f = true;

        /* JADX INFO: renamed from: i */
        boolean f68611i = true;

        /* JADX INFO: renamed from: k */
        boolean f68613k = true;

        /* JADX INFO: renamed from: n */
        boolean f68616n = true;

        /* JADX INFO: renamed from: o */
        boolean f68617o = true;

        /* JADX INFO: renamed from: p */
        boolean f68618p = true;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized int m65950a(Context context, b bVar) {
        if (context == null) {
            return -1;
        }
        try {
            C12002a.m65940a().f68570a = bVar;
            if (bVar.f68604b || bVar.f68609g || bVar.f68614l) {
                if (context instanceof Application) {
                    ((Application) context).registerActivityLifecycleCallbacks(C12006e.m65948a());
                }
            }
            if (bVar.f68604b) {
                C12005d c12005dM65947a = C12005d.m65947a();
                c12005dM65947a.f68595a = bVar;
                c12005dM65947a.f68596b = Thread.getDefaultUncaughtExceptionHandler();
                try {
                    Thread.setDefaultUncaughtExceptionHandler(c12005dM65947a);
                } catch (Throwable th2) {
                    UCrash.m65937a().mo65952a("UCrash.Java", "setDefaultUncaughtExceptionHandler failed", th2);
                }
            }
            return (bVar.f68609g || bVar.f68614l) ? C12010i.m65956a().m65960a(bVar) : 0;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
