package com.artillery.wechat.helper;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.artillery.wechat.WeChatService;
import com.artillery.wechat.diagnostics.C2759m;
import com.artillery.wechat.exts.AbstractC2763b;
import com.artillery.wechat.helper.C2790l0;
import com.artillery.wechat.model.ErrorCode;
import com.artillery.wechat.model.ProxyResult;
import com.blankj.utilcode.util.C8196h;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.artillery.wechat.helper.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2790l0 {

    /* JADX INFO: renamed from: e */
    public static final a f13408e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC20227i f13409f = C20228j.m95604b(EnumC20229k.NONE, new InterfaceC16556a() { // from class: i8.y
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2790l0.m12311d();
        }
    });

    /* JADX INFO: renamed from: a */
    public volatile boolean f13410a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f13411b;

    /* JADX INFO: renamed from: c */
    public WeChatService f13412c;

    /* JADX INFO: renamed from: d */
    public ServiceConnection f13413d;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.l0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f13414a = new b();

        /* JADX INFO: renamed from: b */
        public static final C2790l0 f13415b = new C2790l0(null);

        /* JADX INFO: renamed from: a */
        public final C2790l0 m12321a() {
            return f13415b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.l0$c */
    public static final class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (!(iBinder instanceof WeChatService.BinderC2729b)) {
                AbstractC2763b.m11968a("service is not WeChatServiceLifecycle.LocalBinder, binder fail", null, 1, null);
                return;
            }
            C2790l0.this.f13412c = ((WeChatService.BinderC2729b) iBinder).m11753a();
            C2790l0.this.f13410a = true;
            C2790l0.this.f13411b = false;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C2790l0.this.f13410a = false;
            C2790l0.this.f13411b = false;
            C2790l0.this.f13412c = null;
        }
    }

    public C2790l0() {
        this.f13413d = new c();
    }

    /* JADX INFO: renamed from: d */
    public static final C2790l0 m12311d() {
        return b.f13414a.m12321a();
    }

    /* JADX INFO: renamed from: a */
    public final void m12312a(ProxyResult proxyResult, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l3, InterfaceC16556a interfaceC16556a2) {
        Integer numValueOf = Integer.valueOf(ErrorCode.ERROR_CODE_QR_FAIL_9104);
        proxyResult.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16556a.getClass();
        interfaceC16567l3.getClass();
        interfaceC16556a2.getClass();
        WeChatService weChatService = this.f13412c;
        if (weChatService != null) {
            weChatService.queryQRService(proxyResult, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2);
        } else {
            C2759m.f13121a.m11955a("login", C2773d.f13165r.m12168a().m12156i(), "service_ready", numValueOf, "微信服务尚未绑定");
            interfaceC16567l3.invoke(numValueOf);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m12314b() {
        if (!this.f13410a && !this.f13411b) {
            this.f13411b = true;
            try {
                if (!C8196h.m43469a().bindService(new Intent(C8196h.m43469a(), (Class<?>) WeChatService.class), this.f13413d, 1)) {
                    this.f13411b = false;
                }
            } catch (Exception e10) {
                this.f13411b = false;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12315c() {
        WeChatService weChatService = this.f13412c;
        return weChatService != null && weChatService.hasAccountSession$WeChat_release();
    }

    /* JADX INFO: renamed from: e */
    public final void m12316e() {
        WeChatService weChatService = this.f13412c;
        if (weChatService != null) {
            weChatService.pauseAccountSession();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12317f() {
        try {
            try {
                WeChatService weChatService = this.f13412c;
                if (weChatService != null) {
                    weChatService.stopAll();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } finally {
            m12318g();
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m12318g() {
        try {
            if (this.f13410a || this.f13411b) {
                C8196h.m43469a().unbindService(this.f13413d);
            }
            this.f13410a = false;
            this.f13411b = false;
            this.f13412c = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.l0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2790l0 m12319a() {
            return m12320b();
        }

        /* JADX INFO: renamed from: b */
        public final C2790l0 m12320b() {
            return (C2790l0) C2790l0.f13409f.getValue();
        }

        public a() {
        }
    }

    public /* synthetic */ C2790l0(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m12313a(String str) {
        str.getClass();
        WeChatService weChatService = this.f13412c;
        if (weChatService != null) {
            weChatService.resumeAccountSession(str);
        }
    }
}
