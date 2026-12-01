package com.baidu.navisdk.pronavi.p154ui.enlarge;

import android.content.res.Configuration;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class RGEnlargeRoadMapComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private int f28650s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.enlarge.RGEnlargeRoadMapComponent$a */
    public static final class C6140a extends C6920u.l {
        public C6140a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            BNCommSettingManager.getInstance().setPrefRealEnlargementNavi(false);
            RGEnlargeRoadMapComponent.this.m29947N();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGEnlargeRoadMapComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    private final void m29945L() {
        C5474o c5474o = (C5474o) ((C5978b) m21129l()).m25968b(C5474o.class);
        if (c5474o != null) {
            c5474o.m26559c().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.enlarge.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGEnlargeRoadMapComponent.m29949a(this.f28652a, (C5474o.b) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m29946M() {
        C6828x.m34987a().m35285f(148).m36311o(100).m36287c(C7080b.m37807g(C4662R.string.nsdk_notification_confirm)).m36283b(C7080b.m37807g(C4662R.string.nsdk_notification_cancle)).m36276a(new C6140a()).m36277a(C7080b.m37807g(C4662R.string.nsdk_close_enlarge_view_content)).m36303k(2).m36290e(20000).mo23955g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final void m29947N() {
        C6828x.m34987a().m35278e(131).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_success)).m35925k(100).m35916c(JarUtils.getResources().getString(C4662R.string.nsdk_open_enlarge_view_path_tips)).m35921g(5000).mo23955g();
    }

    /* JADX INFO: renamed from: f */
    private final void m29950f(int i10) {
        if (i10 == 1 && m29952K()) {
            C6851a.m35113X1().m35305j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public final boolean m29952K() {
        C5474o c5474o = (C5474o) ((C5978b) m21129l()).m25968b(C5474o.class);
        return c5474o != null && c5474o.m26565i();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() != 10001) {
            return super.mo19154a(c4323a);
        }
        int i10 = this.f28650s + 1;
        this.f28650s = i10;
        if (i10 <= 1) {
            return null;
        }
        m29946M();
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m29945L();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGEnlargeRoadMapComponent";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        m29950f(configuration != null ? configuration.orientation : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29949a(RGEnlargeRoadMapComponent rGEnlargeRoadMapComponent, C5474o.b bVar) {
        rGEnlargeRoadMapComponent.getClass();
        rGEnlargeRoadMapComponent.m29950f(rGEnlargeRoadMapComponent.f28203q);
    }
}
