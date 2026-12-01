package com.baidu.navisdk.pronavi.p154ui.bubble;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.bubble.C6649a;
import com.baidu.navisdk.p159ui.bubble.C6650b;
import com.baidu.navisdk.p159ui.bubble.InterfaceC6653e;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public class RGBubbleBaseComponent<C extends C5978b> extends RGUiComponent<C> {

    /* JADX INFO: renamed from: s */
    protected C6649a f28213s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bubble.RGBubbleBaseComponent$a */
    public class C5982a implements InterfaceC6653e {
        public C5982a(RGBubbleBaseComponent rGBubbleBaseComponent) {
        }

        @Override // com.baidu.navisdk.p159ui.bubble.InterfaceC6653e
        /* JADX INFO: renamed from: a */
        public boolean mo26219a() {
            return true;
        }

        @Override // com.baidu.navisdk.p159ui.bubble.InterfaceC6653e
        /* JADX INFO: renamed from: b */
        public void mo26220b(C6650b c6650b) {
        }

        @Override // com.baidu.navisdk.p159ui.bubble.InterfaceC6653e
        /* JADX INFO: renamed from: a */
        public void mo26218a(C6650b c6650b) {
        }
    }

    public RGBubbleBaseComponent(C c10) {
        super(c10);
    }

    /* JADX INFO: renamed from: M */
    private View m29123M() {
        C4330h c4330hM19126a = ((C5978b) this.f22320i).m20786j().m19141e("RGBucketGroupComponent").m19123a(1019).m19126a();
        if (c4330hM19126a == null) {
            return null;
        }
        return (View) c4330hM19126a.m19161a("resultA", (Object) null);
    }

    /* JADX INFO: renamed from: K */
    public C6650b m29124K() {
        C6650b c6650b = new C6650b();
        c6650b.m33456d(1);
        c6650b.m33452b(3);
        c6650b.m33454c(160);
        c6650b.m33450a("护航模式开启中");
        c6650b.m33447a(m29123M());
        c6650b.m33446a(5000);
        C6650b.a aVar = new C6650b.a(c6650b);
        aVar.m33463a(0);
        c6650b.m33448a(aVar);
        c6650b.m33449a(new C5982a(this));
        return c6650b;
    }

    /* JADX INFO: renamed from: L */
    public void m29125L() {
        if (this.f34646k == null) {
            ViewGroup viewGroupM35159F = C6828x.m34987a().m35159F();
            try {
                this.f34646k = ((ViewStub) viewGroupM35159F.findViewById(C4662R.id.nsdk_layout_rg_bubble_container_stub)).inflate();
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c(this.f22318g, "onContentViewCreate: " + e10);
                }
            }
            if (this.f34646k == null) {
                this.f34646k = viewGroupM35159F.findViewById(C4662R.id.bnav_rg_bubble_container);
            }
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 3001) {
            m29126f(c4323a.m19122a("paramA", -1));
            return null;
        }
        if (iM19143f != 3002) {
            return super.mo19154a(c4323a);
        }
        mo26217g(c4323a.m19122a("paramA", -1));
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return null;
        }
        enumC7268i.m38122e(this.f22318g, "onContentViewCreate: ");
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onEnter: " + str + SystemInfoUtil.COMMA + str2 + ", " + bundle);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
    }

    /* JADX INFO: renamed from: f */
    public void m29126f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideBubbleNew: " + i10);
        }
        C6649a c6649a = this.f28213s;
        if (c6649a == null) {
            return;
        }
        if (i10 == -1 || c6649a.m33438a(i10)) {
            this.f28213s.m33437a();
            this.f28213s = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo26217g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showBubble: " + i10);
        }
        C6649a c6649a = this.f28213s;
        if (c6649a == null || !c6649a.m33438a(i10)) {
            m29125L();
            C6649a.a aVar = new C6649a.a(((C5978b) this.f22320i).mo20774a(), (FrameLayout) this.f34646k);
            if (i10 != 1) {
                aVar = null;
            } else {
                aVar.m33440a(m29124K());
            }
            if (aVar != null) {
                this.f28213s = aVar.m33442b();
            }
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        m29126f(-1);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGBubbleComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"onCreate"};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
    }
}
