package com.baidu.navisdk.pronavi.p154ui.ugc;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.module.newguide.interfaces.InterfaceC5130a;
import com.baidu.navisdk.module.newguide.subviews.guides.C5182d;
import com.baidu.navisdk.p159ui.routeguide.model.C6940k;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGGuideFollowComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private InterfaceC5130a f29412s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGGuideFollowComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m31019K() {
        InterfaceC5130a interfaceC5130a = this.f29412s;
        if (interfaceC5130a != null) {
            interfaceC5130a.m23775a((Bundle) null);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m31021e(boolean z10) {
        InterfaceC5130a interfaceC5130a = this.f29412s;
        if (interfaceC5130a == null || !interfaceC5130a.mo23778f()) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "隐藏经典诱导面板随后信息");
        }
        InterfaceC5130a interfaceC5130a2 = this.f29412s;
        if (z10) {
            if (interfaceC5130a2 != null) {
                interfaceC5130a2.mo23771D();
            }
        } else if (interfaceC5130a2 != null) {
            interfaceC5130a2.m23772a();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                m31019K();
                return null;
            case 10002:
                m31021e(c4323a.m19134b("paramA"));
                return null;
            case 10003:
                m31020a((C6940k) c4323a.m19127a("paramA"));
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        super.mo27505b(i10, view);
        if (this.f29412s == null) {
            this.f29412s = new C5182d(((C5978b) this.f22320i).mo20781e(), view instanceof ViewGroup ? (ViewGroup) view : null, ((C5978b) this.f22320i).m26210z());
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        InterfaceC5130a interfaceC5130a = this.f29412s;
        if (interfaceC5130a != null) {
            interfaceC5130a.m23774a(z10);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGGuideFollowComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        InterfaceC5130a interfaceC5130a = this.f29412s;
        if (interfaceC5130a != null) {
            interfaceC5130a.m23773a(this.f34645j, this.f28203q);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        super.mo27503a(i10, view);
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        InterfaceC5130a interfaceC5130a = this.f29412s;
        if (interfaceC5130a != null) {
            interfaceC5130a.m23777b();
        }
        this.f29412s = null;
    }

    /* JADX INFO: renamed from: a */
    private final void m31020a(C6940k c6940k) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateFollowGuideData: " + c6940k);
        }
        InterfaceC5130a interfaceC5130a = this.f29412s;
        if (interfaceC5130a != null) {
            interfaceC5130a.mo23776a(c6940k);
        }
    }
}
