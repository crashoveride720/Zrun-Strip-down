package com.baidu.navisdk.pronavi.p154ui.park.component;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.fragment.app.FragmentActivity;
import com.baidu.mapframework.widget.MProgressDialog;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.park.bottom.C6326a;
import com.baidu.navisdk.pronavi.p154ui.park.bottom.InterfaceC6327b;
import com.baidu.navisdk.pronavi.p154ui.park.bottom.ViewOnClickListenerC6328c;
import com.baidu.navisdk.ugc.dialog.C6473g;
import com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSaveParkComponent extends RGUiComponent<C5978b> implements InterfaceC6327b, ViewOnClickListenerC6531c.e {

    /* JADX INFO: renamed from: s */
    private ViewOnClickListenerC6328c f29255s;

    /* JADX INFO: renamed from: t */
    private C5203a f29256t;

    /* JADX INFO: renamed from: u */
    private ViewOnClickListenerC6531c f29257u;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGSaveParkComponent$a */
    public static final class C6341a implements C6326a.a {
        public C6341a() {
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.bottom.C6326a.a
        /* JADX INFO: renamed from: a */
        public void mo30806a(int i10, String str, Throwable th2) {
            C6326a.a.C21527a.m30807a(this, i10, str, th2);
            MProgressDialog.dismiss();
            TipTool.toast("保存失败，请稍后再试");
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.bottom.C6326a.a
        public void onStart() {
            MProgressDialog.show((FragmentActivity) ((C5978b) ((Func) RGSaveParkComponent.this).f22320i).mo20781e(), (String) null, "加载中", (DialogInterface.OnCancelListener) null);
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.bottom.C6326a.a
        public void onSuccess() {
            MProgressDialog.dismiss();
            RGSaveParkComponent.this.m30866L();
            C6805f.f32242a.m34437b(RGSaveParkComponent.this.f29256t);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGSaveParkComponent$b */
    public static final class C6342b extends C6920u.l {
        public C6342b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().m39087a("38.0.21.1476", null, null, null);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGSaveParkComponent.this.m30872K();
            C7411b.m39083r().m39087a("38.0.21.1475", null, null, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSaveParkComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final void m30866L() {
        C6823s.m34780f0().m34916f(141);
    }

    /* JADX INFO: renamed from: M */
    private final boolean m30867M() {
        CharSequence charSequence = DateFormat.format("yyyy-MM-dd HH:mm", System.currentTimeMillis());
        if (charSequence == null) {
            C3582i.m15514a("null cannot be cast to non-null type kotlin.String");
            return false;
        }
        String str = (String) charSequence;
        C5203a c5203a = this.f29256t;
        if (c5203a != null) {
            c5203a.m24621b(str);
        }
        C5203a c5203a2 = this.f29256t;
        return c5203a2 != null && c5203a2.m24633n();
    }

    /* JADX INFO: renamed from: N */
    private final void m30868N() {
        boolean zM37582a = C7050b.m37582a("savePark", false);
        C5574q c5574q = (C5574q) ((C5978b) this.f22320i).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27142a(true);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showSaveParkPanel : exitHDNavi: " + zM37582a);
        }
        if (!C6823s.m34780f0().m34878b(141)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showSaveParkPanel allowOperableNotificationShow false");
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("车停在");
        C5203a c5203a = this.f29256t;
        c5203a.getClass();
        sb2.append(c5203a.m24622c());
        sb2.append("附近");
        C6920u c6920uM36277a = C6828x.m34987a().m35285f(141).m36277a(sb2.toString());
        C5203a c5203a2 = this.f29256t;
        c5203a2.getClass();
        c6920uM36277a.m36282b((CharSequence) c5203a2.m24632m()).m36287c("确认").m36283b("取消").m36276a(new C6342b()).mo23955g();
    }

    /* JADX INFO: renamed from: K */
    public void m30872K() {
        InterfaceC6327b.a.m30808a(this);
        C6326a.f29227a.m30805a(this.f29256t, new C6341a());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        boolean z10;
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                if (TextUtils.isEmpty(C4666b.m21059g())) {
                    return null;
                }
                Object objM19127a = c4323a.m19127a("paramA");
                if (objM19127a == null) {
                    C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.module.park.BNRouteSaveParkData");
                    return null;
                }
                this.f29256t = (C5203a) objM19127a;
                if (m30867M()) {
                    m30868N();
                    return null;
                }
                TipTool.toast("当前未获取到车位数据，请稍后再试");
                return null;
            case 10002:
                m30866L();
                return null;
            case 10003:
                C4330h c4330hM19157a = C4330h.m19157a();
                ViewOnClickListenerC6328c viewOnClickListenerC6328c = this.f29255s;
                if (viewOnClickListenerC6328c != null) {
                    z10 = viewOnClickListenerC6328c.mo23778f();
                }
                return c4330hM19157a.m19159a(Boolean.valueOf(z10));
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c.e
    /* JADX INFO: renamed from: b */
    public void mo30874b(String str) {
        C5203a c5203a = this.f29256t;
        if (c5203a == null) {
            return;
        }
        c5203a.m24619a("");
        C5203a c5203a2 = this.f29256t;
        c5203a2.getClass();
        c5203a2.m24618a((Bitmap) null);
        ViewOnClickListenerC6328c viewOnClickListenerC6328c = this.f29255s;
        if (viewOnClickListenerC6328c == null) {
            return;
        }
        C5203a c5203a3 = this.f29256t;
        c5203a3.getClass();
        viewOnClickListenerC6328c.m30809a(c5203a3);
        throw null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        ViewOnClickListenerC6531c viewOnClickListenerC6531c = this.f29257u;
        if (viewOnClickListenerC6531c != null) {
            viewOnClickListenerC6531c.m32556c();
            this.f29257u = null;
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSaveParkComponent";
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: x */
    public void mo28928x() {
        super.mo28928x();
        ViewOnClickListenerC6328c viewOnClickListenerC6328c = this.f29255s;
        if (viewOnClickListenerC6328c == null) {
            return;
        }
        viewOnClickListenerC6328c.mo23869h();
        throw null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        configuration.getClass();
        super.mo27504a(configuration);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo30873a(int i10, int i11, Intent intent) {
        super.mo30873a(i10, i11, intent);
        if (C6473g.m31595e().m31604a(i10)) {
            C6473g.m31595e().m31597a(i10, i11, intent);
        }
    }
}
