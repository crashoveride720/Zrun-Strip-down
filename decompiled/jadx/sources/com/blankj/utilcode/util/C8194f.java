package com.blankj.utilcode.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import p382i1.C14448n;

/* JADX INFO: renamed from: com.blankj.utilcode.util.f */
/* JADX INFO: loaded from: classes3.dex */
public class C8194f {

    /* JADX INFO: renamed from: com.blankj.utilcode.util.f$a */
    public static class a {

        /* JADX INFO: renamed from: b */
        public static final a f39691b = new a(C8196h.m43469a().getPackageName(), C8196h.m43469a().getPackageName(), 3);

        /* JADX INFO: renamed from: a */
        public NotificationChannel f39692a;

        public a(String str, CharSequence charSequence, int i10) {
            this.f39692a = new NotificationChannel(str, charSequence, i10);
        }

        /* JADX INFO: renamed from: b */
        public NotificationChannel m43457b() {
            return this.f39692a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Notification m43455a(a aVar, C8196h.b<C14448n.e> bVar) {
        ((NotificationManager) C8196h.m43469a().getSystemService("notification")).createNotificationChannel(aVar.m43457b());
        C14448n.e eVar = new C14448n.e(C8196h.m43469a());
        eVar.m75457g(aVar.f39692a.getId());
        if (bVar != null) {
            bVar.accept(eVar);
        }
        return eVar.m75453b();
    }
}
