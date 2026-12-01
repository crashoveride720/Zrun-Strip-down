package p522ok;

import android.app.Application;
import android.content.Context;
import p410j9.C14804a;
import p584qk.C17715c;

/* JADX INFO: renamed from: ok.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16871a {

    /* JADX INFO: renamed from: c */
    public static C16871a f87302c;

    /* JADX INFO: renamed from: a */
    public Context f87303a;

    /* JADX INFO: renamed from: b */
    public C14804a f87304b;

    /* JADX INFO: renamed from: a */
    public static C16871a m84281a() {
        if (f87302c == null) {
            f87302c = new C16871a();
        }
        return f87302c;
    }

    /* JADX INFO: renamed from: b */
    public void m84282b(Application application, boolean z10) {
        this.f87303a = application.getApplicationContext();
        C17715c.m86376a(z10);
        C14804a c14804aM76725g = C14804a.m76725g();
        this.f87304b = c14804aM76725g;
        c14804aM76725g.m76736l(application);
        this.f87304b.m76728c(z10).m76743s(3, 5000L).m76744t(20).m76741q(10000L).m76742r(5000);
    }
}
