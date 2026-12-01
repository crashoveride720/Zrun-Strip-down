package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6845a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6839d {

    /* JADX INFO: renamed from: a */
    private final C6841f f32469a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6845a f32470b;

    /* JADX INFO: renamed from: c */
    private final ChoreographerFrameCallbackC6838c f32471c;

    /* JADX INFO: renamed from: d */
    private final List<Integer> f32472d;

    /* JADX INFO: renamed from: e */
    private long f32473e;

    /* JADX INFO: renamed from: f */
    private final ChoreographerFrameCallbackC6838c.a f32474f;

    /* JADX INFO: renamed from: g */
    private boolean f32475g;

    /* JADX INFO: renamed from: h */
    private AbstractC7421f f32476h;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.d$a */
    public class a implements ChoreographerFrameCallbackC6838c.a {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.ChoreographerFrameCallbackC6838c.a
        /* JADX INFO: renamed from: a */
        public void mo35035a(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHMFPSControl", "onFPS(), fps = " + i10);
            }
            C6839d.this.f32472d.add(Integer.valueOf(i10));
            if (System.currentTimeMillis() - C6839d.this.f32473e >= C6839d.this.f32469a.m35059a().m35068a() * 1000) {
                C6839d.this.m35042c();
                C6839d.this.m35043d();
                C6839d c6839d = C6839d.this;
                c6839d.m35038a(c6839d.f32469a.m35059a().m35069b() * 1000);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.d$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C6839d.this.f32473e = System.currentTimeMillis();
            C6839d.this.f32471c.m35032a();
            return null;
        }
    }

    public C6839d(C6841f c6841f, InterfaceC6845a interfaceC6845a) {
        ChoreographerFrameCallbackC6838c choreographerFrameCallbackC6838c = new ChoreographerFrameCallbackC6838c();
        this.f32471c = choreographerFrameCallbackC6838c;
        this.f32472d = new ArrayList();
        a aVar = new a();
        this.f32474f = aVar;
        this.f32475g = false;
        this.f32476h = new b("RGHMFPSControl", null);
        this.f32469a = c6841f;
        this.f32470b = interfaceC6845a;
        choreographerFrameCallbackC6838c.m35033a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m35042c() {
        if (this.f32472d.size() == 0) {
            return;
        }
        Iterator<Integer> it = this.f32472d.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        if (iIntValue / this.f32472d.size() < this.f32469a.m35059a().m35070c()) {
            this.f32470b.mo35091a(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m35043d() {
        this.f32471c.m35034b();
        this.f32472d.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m35047a() {
        if (this.f32475g) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("RGHMFPSControl", "start()");
        }
        m35038a(0);
        this.f32475g = true;
    }

    /* JADX INFO: renamed from: b */
    public void m35048b() {
        if (this.f32475g) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGHMFPSControl", "stop()");
            }
            m35043d();
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32476h, false);
            this.f32475g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35038a(int i10) {
        C7418c.m39119a().mo39124a(this.f32476h, new C7420e(2, 0), i10);
    }
}
