package com.baidu.navisdk.pronavi.p154ui.highway.component;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.pronavi.p154ui.highway.view.ViewOnClickListenerC6187a;
import com.baidu.navisdk.pronavi.p154ui.highway.view.ViewOnClickListenerC6188b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import kotlin.jvm.internal.C15526s;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHighwaySubscribeComponent extends RGUiModuleGroup<C5978b> {

    /* JADX INFO: renamed from: r */
    private ViewOnClickListenerC6188b f28812r;

    /* JADX INFO: renamed from: s */
    private ViewOnClickListenerC6187a f28813s;

    /* JADX INFO: renamed from: t */
    private boolean f28814t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.component.RGHighwaySubscribeComponent$a */
    public static final class C6185a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f28816b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6185a(String str) {
            super("");
            this.f28816b = str;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RGHighwaySubscribeComponent.this.m30201d(this.f28816b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.component.RGHighwaySubscribeComponent$b */
    public static final class C6186b extends AbstractRunnableC7425b {
        public C6186b() {
            super("");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RGHighwaySubscribeComponent.this.m30193J();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGHighwaySubscribeComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final boolean m30193J() {
        return this.f28814t ? m30195L() : m30194K();
    }

    /* JADX INFO: renamed from: K */
    private final boolean m30194K() {
        ViewOnClickListenerC6188b viewOnClickListenerC6188b;
        ViewOnClickListenerC6188b viewOnClickListenerC6188b2 = this.f28812r;
        if (viewOnClickListenerC6188b2 != null && viewOnClickListenerC6188b2.mo23778f() && (viewOnClickListenerC6188b = this.f28812r) != null) {
            viewOnClickListenerC6188b.mo23851a();
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    private final boolean m30195L() {
        ViewOnClickListenerC6187a viewOnClickListenerC6187a;
        ViewOnClickListenerC6187a viewOnClickListenerC6187a2 = this.f28813s;
        if (viewOnClickListenerC6187a2 != null && viewOnClickListenerC6187a2.mo23778f() && (viewOnClickListenerC6187a = this.f28813s) != null) {
            viewOnClickListenerC6187a.mo23851a();
        }
        return true;
    }

    /* JADX INFO: renamed from: M */
    private final boolean m30196M() {
        if (this.f28814t) {
            ViewOnClickListenerC6187a viewOnClickListenerC6187a = this.f28813s;
            if (viewOnClickListenerC6187a != null) {
                return viewOnClickListenerC6187a.mo23778f();
            }
            return false;
        }
        ViewOnClickListenerC6188b viewOnClickListenerC6188b = this.f28812r;
        if (viewOnClickListenerC6188b != null) {
            return viewOnClickListenerC6188b.mo23778f();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    private final boolean m30197N() {
        if (!C4820j.m21710e() || ((C5978b) m21129l()).m26178C() == 2 || ((C5978b) m21129l()).m26178C() == 3) {
            return false;
        }
        return C5032a.m23099b().m23105a("talos_switch_service_list", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    private final boolean m30198O() {
        ViewOnClickListenerC6188b viewOnClickListenerC6188b;
        if (this.f28812r == null) {
            this.f28812r = new ViewOnClickListenerC6188b((C5978b) m21129l(), ((C5978b) m21129l()).m29094P(), C5121a.m23683e().m23693c(), C6378a.f29433a.m31110k());
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        ViewOnClickListenerC6188b viewOnClickListenerC6188b2 = this.f28812r;
        if (viewOnClickListenerC6188b2 != null && !viewOnClickListenerC6188b2.mo23778f() && (viewOnClickListenerC6188b = this.f28812r) != null) {
            viewOnClickListenerC6188b.mo23955g();
        }
        ViewOnClickListenerC6188b viewOnClickListenerC6188b3 = this.f28812r;
        return viewOnClickListenerC6188b3 != null && viewOnClickListenerC6188b3.mo23778f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final boolean m30201d(String str) {
        return this.f28814t ? m30202e(str) : m30198O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private final boolean m30202e(String str) {
        if (this.f28813s == null) {
            C cM21129l = m21129l();
            cM21129l.getClass();
            this.f28813s = new ViewOnClickListenerC6187a((C5978b) cM21129l, this, ((C5978b) m21129l()).m29094P());
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        ViewOnClickListenerC6187a viewOnClickListenerC6187a = this.f28813s;
        if (viewOnClickListenerC6187a != null && !viewOnClickListenerC6187a.mo23778f()) {
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            ViewOnClickListenerC6187a viewOnClickListenerC6187a2 = this.f28813s;
            if (viewOnClickListenerC6187a2 != null) {
                viewOnClickListenerC6187a2.mo23858a(bundle);
            }
        }
        ViewOnClickListenerC6187a viewOnClickListenerC6187a3 = this.f28813s;
        return viewOnClickListenerC6187a3 != null && viewOnClickListenerC6187a3.mo23778f();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            String strM19140d = c4323a.m19140d("paramA");
            if (C15526s.m79938b(Looper.getMainLooper(), Looper.myLooper())) {
                return C4330h.m19157a().m19159a(Boolean.valueOf(m30201d(strM19140d)));
            }
            C7424a.m39137c(new C6185a(strM19140d));
            return C4330h.m19157a().m19159a(Boolean.TRUE);
        }
        if (iM19143f != 2) {
            return iM19143f != 3 ? super.mo19154a(c4323a) : C4330h.m19157a().m19159a(Boolean.valueOf(m30196M()));
        }
        if (C15526s.m79938b(Looper.getMainLooper(), Looper.myLooper())) {
            return C4330h.m19157a().m19159a(Boolean.valueOf(m30193J()));
        }
        C7424a.m39137c(new C6186b());
        return C4330h.m19157a().m19159a(Boolean.TRUE);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
        ViewOnClickListenerC6187a viewOnClickListenerC6187a = this.f28813s;
        if (viewOnClickListenerC6187a != null) {
            viewOnClickListenerC6187a.onPause();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        ViewOnClickListenerC6187a viewOnClickListenerC6187a = this.f28813s;
        if (viewOnClickListenerC6187a != null) {
            viewOnClickListenerC6187a.onResume();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGHighwaySubscribeComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: t */
    public boolean mo30203t() {
        if (!m30196M()) {
            return super.mo30203t();
        }
        m30193J();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup
    /* JADX INFO: renamed from: d */
    public void mo28947d(boolean z10) {
        super.mo28947d(z10);
        ViewOnClickListenerC6187a viewOnClickListenerC6187a = this.f28813s;
        if (viewOnClickListenerC6187a != null) {
            viewOnClickListenerC6187a.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f28814t = m30197N();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        ViewOnClickListenerC6187a viewOnClickListenerC6187a = this.f28813s;
        if (viewOnClickListenerC6187a != null) {
            viewOnClickListenerC6187a.m30220R();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        configuration.getClass();
        super.mo27504a(configuration);
        ViewOnClickListenerC6188b viewOnClickListenerC6188b = this.f28812r;
        if (viewOnClickListenerC6188b != null) {
            viewOnClickListenerC6188b.mo23854a(((C5978b) m21129l()).m29094P(), configuration.orientation);
        }
        ViewOnClickListenerC6187a viewOnClickListenerC6187a = this.f28813s;
        if (viewOnClickListenerC6187a != null) {
            viewOnClickListenerC6187a.mo23854a(((C5978b) m21129l()).m29094P(), configuration.orientation);
        }
    }
}
