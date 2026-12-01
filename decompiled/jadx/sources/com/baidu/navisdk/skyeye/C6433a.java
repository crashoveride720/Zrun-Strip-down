package com.baidu.navisdk.skyeye;

import android.app.Activity;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.widget.BNUserKeyLogDialog;
import com.baidu.navisdk.skyeye.log.C6445c;
import com.baidu.navisdk.skyeye.view.C6447a;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: renamed from: com.baidu.navisdk.skyeye.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6433a {

    /* JADX INFO: renamed from: j */
    private static volatile C6433a f29701j;

    /* JADX INFO: renamed from: a */
    private C6435c f29702a;

    /* JADX INFO: renamed from: c */
    private final C6445c f29704c;

    /* JADX INFO: renamed from: d */
    private BNUserKeyLogDialog f29705d;

    /* JADX INFO: renamed from: b */
    private C6447a f29703b = null;

    /* JADX INFO: renamed from: e */
    private boolean f29706e = false;

    /* JADX INFO: renamed from: f */
    private boolean f29707f = false;

    /* JADX INFO: renamed from: g */
    private boolean f29708g = false;

    /* JADX INFO: renamed from: h */
    private final AbstractC7421f f29709h = new c("execute-mNavInitMonitor", null);

    /* JADX INFO: renamed from: i */
    private final AbstractC7421f f29710i = new d("execute-mNavRoutePlanMonitor", null);

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.a$a */
    public class a extends AbstractRunnableC7425b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6433a.this.m31361a(C5044f.m23195c().f24119c.f24286d0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.a$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C6433a.this.f29702a.f29720d) {
                EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractCallableC7422g.TAG, "uploadLog isUploading return:");
                }
                return null;
            }
            try {
                C6433a.this.f29702a.m31401a(C6433a.this.f29704c.m31434b());
                C7411b.m39083r().mo21702a("7.2.3", C6433a.this.f29702a.f29721e + "");
            } catch (Exception e10) {
                C6433a.this.f29702a.f29720d = false;
                EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38115c("uploadLogFile err :" + e10);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.a$c */
    public class c extends AbstractC7421f<String, String> {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            EnumC7268i.EYE_SPY.m38104a("mNavInitMonitor run");
            C6433a.this.m31369a(4, 255, "导航初始化1分钟超时");
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) C6433a.this.f29709h, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.a$d */
    public class d extends AbstractC7421f<String, String> {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            EnumC7268i.ROUTE_PLAN.m38104a("mNavRoutePlanMonitor run");
            C6433a.this.m31369a(16, 255, "算路时间超过1分钟");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.a$e */
    public class e extends AbstractRunnableC7425b {
        public e(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            EnumC7268i.ROUTE_PLAN.m38104a("mIntelliDriveMonitor run");
            C6433a.this.m31369a(256, 255, "驾车页智能出行卡片loading超过10秒!");
        }
    }

    private C6433a() {
        this.f29702a = null;
        new e("BNUserKeyLogController::mIntelliDriveMonitor");
        this.f29702a = new C6435c();
        this.f29704c = new C6445c(C4665a.m20958c().m20959a());
    }

    /* JADX INFO: renamed from: m */
    public static C6433a m31364m() {
        if (f29701j == null) {
            synchronized (C6433a.class) {
                try {
                    if (f29701j == null) {
                        f29701j = new C6433a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f29701j;
    }

    /* JADX INFO: renamed from: n */
    private void m31365n() {
        C7289s0.m38274b().m38276a(3001, null);
    }

    /* JADX INFO: renamed from: a */
    public boolean m31369a(int i10, int i11, String str) {
        EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
        enumC7268i.m38104a("uploadLog uploadSource:" + i10 + " logType:" + i11);
        if (this.f29702a.f29720d) {
            enumC7268i.m38105a("BNUserKeyLogController", "uploadLog isUploading return:");
            return false;
        }
        C6435c c6435c = this.f29702a;
        c6435c.f29721e = i10;
        c6435c.f29722f = i11;
        c6435c.f29723g = str;
        C7418c.m39119a().mo39126c(new b("CarNavi-UserKeyLog", null), new C7420e(201, 0));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m31371b(boolean z10) {
        EnumC7268i.EYE_SPY.m38104a("endInitMonitor :" + z10);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f29709h, false);
        if (z10) {
            return;
        }
        m31369a(8, 255, "导航初始化失败");
    }

    /* JADX INFO: renamed from: c */
    public void m31372c() {
        EnumC7268i.ROUTE_PLAN.m38104a("endRoutePlanMonitor :");
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f29710i, false);
    }

    /* JADX INFO: renamed from: d */
    public C6435c m31373d() {
        return this.f29702a;
    }

    /* JADX INFO: renamed from: e */
    public void m31374e() {
        this.f29706e = false;
        C6447a c6447a = this.f29703b;
        if (c6447a != null) {
            c6447a.m31446a();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m31375f() {
        this.f29704c.m31432a();
    }

    /* JADX INFO: renamed from: g */
    public void m31376g() {
        this.f29705d = null;
    }

    /* JADX INFO: renamed from: h */
    public void m31377h() {
        BNUserKeyLogDialog bNUserKeyLogDialog = this.f29705d;
        if (bNUserKeyLogDialog == null || !bNUserKeyLogDialog.isShowing()) {
            m31366a();
            m31364m().f29702a.f29724h = null;
            m31364m().f29702a.f29719c = false;
            m31379j();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m31378i() {
        this.f29706e = true;
        if (!this.f29707f) {
            EnumC7268i.EYE_SPY.m38122e("BNUserKeyLogController", "showButton return isCloudEnd not");
            return;
        }
        if (!this.f29702a.m31406e()) {
            EnumC7268i.EYE_SPY.m38122e("BNUserKeyLogController", "showButton return isInTestPlaner false");
            return;
        }
        if (C4666b.m21057f("android.settings.action.MANAGE_OVERLAY_PERMISSION")) {
            if (this.f29703b == null) {
                this.f29703b = new C6447a();
            }
            this.f29703b.m31448c();
        } else if (this.f29708g) {
            EnumC7268i.EYE_SPY.m38122e("BNUserKeyLogController", "showButton return hasRequestPermission");
        } else {
            this.f29708g = true;
            m31365n();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m31379j() {
        Activity activityM20961b = C4665a.m20958c().m20961b();
        if (activityM20961b == null) {
            EnumC7268i.EYE_SPY.m38122e("BNUserKeyLogController", "showUserKeyLogDialog-> activity == null");
            return;
        }
        if (this.f29705d == null) {
            this.f29705d = new BNUserKeyLogDialog(activityM20961b);
        }
        if (this.f29705d.isShowing() || activityM20961b.isFinishing()) {
            return;
        }
        this.f29705d.show();
    }

    /* JADX INFO: renamed from: k */
    public void m31380k() {
        EnumC7268i.EYE_SPY.m38105a("BNUserKeyLogController", "startInitMonitor");
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f29709h, false);
        C7418c.m39119a().mo39124a(this.f29709h, new C7420e(2, 0), 60000L);
    }

    /* JADX INFO: renamed from: l */
    public void m31381l() {
        EnumC7268i.ROUTE_PLAN.m38104a("startRoutePlanMonitor");
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f29710i, false);
        C7418c.m39119a().mo39124a(this.f29710i, new C7420e(2, 0), 7000L);
    }

    /* JADX INFO: renamed from: b */
    public void m31370b() {
        this.f29707f = true;
        this.f29702a.m31405d();
        if (this.f29706e) {
            m31378i();
        }
        C7424a.m39131a((AbstractRunnableC7425b) new a("onCloudOrPushCallBack"), 10001);
    }

    /* JADX INFO: renamed from: a */
    public void m31367a(EnumC7268i enumC7268i, String str) {
        C7411b.m39083r().mo21702a("7.2.2", enumC7268i.name());
        enumC7268i.m38118d(str);
        this.f29704c.m31435b(enumC7268i.name());
    }

    /* JADX INFO: renamed from: a */
    public void m31368a(boolean z10) {
        C6435c c6435c = this.f29702a;
        if (z10) {
            c6435c.m31400a();
            m31378i();
        } else {
            c6435c.m31407f();
            m31374e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31366a() {
        this.f29702a.m31403b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31361a(String str) {
        this.f29704c.m31433a(str);
    }
}
