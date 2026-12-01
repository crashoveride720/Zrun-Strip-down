package p324f6;

import android.content.Context;
import p431k6.InterfaceC15243a;

/* JADX INFO: renamed from: f6.g */
/* JADX INFO: loaded from: classes.dex */
public class C13582g {

    /* JADX INFO: renamed from: e */
    public static C13582g f76072e;

    /* JADX INFO: renamed from: a */
    public C13576a f76073a;

    /* JADX INFO: renamed from: b */
    public C13577b f76074b;

    /* JADX INFO: renamed from: c */
    public C13580e f76075c;

    /* JADX INFO: renamed from: d */
    public C13581f f76076d;

    public C13582g(Context context, InterfaceC15243a interfaceC15243a) {
        Context applicationContext = context.getApplicationContext();
        this.f76073a = new C13576a(applicationContext, interfaceC15243a);
        this.f76074b = new C13577b(applicationContext, interfaceC15243a);
        this.f76075c = new C13580e(applicationContext, interfaceC15243a);
        this.f76076d = new C13581f(applicationContext, interfaceC15243a);
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C13582g m72688c(Context context, InterfaceC15243a interfaceC15243a) {
        try {
            if (f76072e == null) {
                f76072e = new C13582g(context, interfaceC15243a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f76072e;
    }

    /* JADX INFO: renamed from: a */
    public C13576a m72689a() {
        return this.f76073a;
    }

    /* JADX INFO: renamed from: b */
    public C13577b m72690b() {
        return this.f76074b;
    }

    /* JADX INFO: renamed from: d */
    public C13580e m72691d() {
        return this.f76075c;
    }

    /* JADX INFO: renamed from: e */
    public C13581f m72692e() {
        return this.f76076d;
    }
}
