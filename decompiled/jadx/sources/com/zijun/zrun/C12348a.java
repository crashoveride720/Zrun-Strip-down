package com.zijun.zrun;

import android.app.Application;
import android.content.Context;
import com.umeng.commonsdk.UMConfigure;
import com.zijun.zrun.C12348a;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.zijun.zrun.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12348a {

    /* JADX INFO: renamed from: b */
    public static final a f69610b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20227i<C12348a> f69611c = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: al.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C12348a.m66904a();
        }
    });

    /* JADX INFO: renamed from: a */
    public boolean f69612a;

    /* JADX INFO: renamed from: a */
    public static C12348a m66904a() {
        return new C12348a();
    }

    /* JADX INFO: renamed from: c */
    public final void m66906c(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            m66907d(application);
        }
        UMConfigure.init(context, "68d9f71b8560e34872bc0ce8", "Umeng", 1, "");
    }

    /* JADX INFO: renamed from: d */
    public final void m66907d(Application application) {
        application.getClass();
        if (this.f69612a) {
            return;
        }
        this.f69612a = true;
        UMConfigure.preInit(application, "68d9f71b8560e34872bc0ce8", "");
    }

    /* JADX INFO: renamed from: com.zijun.zrun.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C12348a m66908a() {
            return (C12348a) C12348a.f69611c.getValue();
        }

        public a() {
        }
    }
}
