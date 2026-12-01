package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6845a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7051c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.j */
/* JADX INFO: loaded from: classes3.dex */
public class C6847j {

    /* JADX INFO: renamed from: a */
    private final C6837b f32524a;

    /* JADX INFO: renamed from: b */
    private final RGHMHeatStrategy f32525b;

    /* JADX INFO: renamed from: c */
    private final C6839d f32526c;

    /* JADX INFO: renamed from: d */
    private final RGHMStatistics f32527d;

    /* JADX INFO: renamed from: e */
    private int f32528e = -1;

    /* JADX INFO: renamed from: f */
    private final C6844i f32529f;

    /* JADX INFO: renamed from: g */
    private final boolean f32530g;

    /* JADX INFO: renamed from: h */
    private boolean f32531h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC6845a f32532i;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.j$a */
    public class a implements InterfaceC6845a {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6845a
        /* JADX INFO: renamed from: a */
        public void mo35091a(int i10) throws Throwable {
            C6847j.this.m35092a(i10);
        }
    }

    public C6847j(C5978b c5978b) {
        a aVar = new a();
        this.f32532i = aVar;
        C6837b c6837b = new C6837b();
        this.f32524a = c6837b;
        this.f32529f = new C6844i(this, c5978b);
        this.f32525b = new RGHMHeatStrategy(c6837b.m35030b(), aVar);
        this.f32526c = new C6839d(c6837b.m35031c(), aVar);
        this.f32527d = new RGHMStatistics(C4665a.m20958c().m20959a(), c6837b.m35031c());
        this.f32530g = c6837b.m35029a();
        C4751a.m21395a().m21398a(C6843h.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35092a(int i10) throws Throwable {
        EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHeatMonitor", "moveToState(), destState = " + i10);
        }
        if (this.f32528e == i10) {
            return;
        }
        C7411b.m39083r().m39087a("3.18.1", "" + i10, null, "" + this.f32528e);
        C4751a.m21395a().m21408c(new C6843h(this.f32528e, i10));
        int i11 = this.f32528e;
        if (i11 > i10) {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                this.f32529f.mo35090a(this.f32524a.m35031c().m35062c().get(Integer.valueOf(i12)));
                m35094b(i12);
            }
            return;
        }
        while (true) {
            i11++;
            if (i11 > i10) {
                return;
            }
            this.f32529f.mo35090a(this.f32524a.m35031c().m35062c().get(Integer.valueOf(i11)));
            m35094b(i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35096b() {
        if (!this.f32530g) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGHeatMonitor", "start() initFail");
                return;
            }
            return;
        }
        if (!this.f32531h) {
            this.f32531h = true;
            this.f32525b.m35001a(C4665a.m20958c().m20959a());
            this.f32527d.m35022a();
        } else {
            EnumC7268i enumC7268i2 = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("RGHeatMonitor", "start() isRunning");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m35097c() {
        if (!this.f32530g) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGHeatMonitor", "stop() initFail");
                return;
            }
            return;
        }
        if (!this.f32531h) {
            EnumC7268i enumC7268i2 = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("RGHeatMonitor", "stop() !isRunning");
                return;
            }
            return;
        }
        this.f32531h = false;
        this.f32525b.m35002b(C4665a.m20958c().m20959a());
        this.f32526c.m35048b();
        this.f32527d.m35024b();
        this.f32529f.mo35089a();
    }

    /* JADX INFO: renamed from: b */
    private void m35094b(int i10) throws Throwable {
        EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
        if (enumC7268i.m38120d()) {
            C7051c.m37644d(i10);
            enumC7268i.m38122e("RGHeatMonitor", "stateChanged(), destState = " + i10);
        }
        this.f32528e = i10;
        this.f32527d.m35023a(i10);
        C6839d c6839d = this.f32526c;
        if (i10 == 2) {
            c6839d.m35047a();
        } else {
            c6839d.m35048b();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m35095a() {
        return this.f32528e;
    }
}
