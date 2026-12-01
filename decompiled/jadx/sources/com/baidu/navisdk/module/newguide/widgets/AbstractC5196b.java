package com.baidu.navisdk.module.newguide.widgets;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.widgets.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5196b extends AbstractC7059d implements LifecycleOwner, InterfaceC1018b1 {

    /* JADX INFO: renamed from: i */
    protected C1051r f25330i;

    /* JADX INFO: renamed from: j */
    protected C1015a1 f25331j;

    /* JADX INFO: renamed from: k */
    private C1068z0 f25332k;

    public AbstractC5196b(Context context, ViewGroup viewGroup) {
        super(context, viewGroup);
        m24586S();
    }

    /* JADX INFO: renamed from: S */
    private void m24586S() {
        if (this.f25330i == null) {
            this.f25330i = new C1051r(this);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24587a(AbstractC1035j.a aVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCustomLifecycleOrientationBaseView", "dispatch --> event:" + aVar);
        }
        C1051r c1051r = this.f25330i;
        if (c1051r != null) {
            c1051r.m5337i(aVar);
        }
    }

    /* JADX INFO: renamed from: R */
    public C1068z0 m24588R() {
        if (this.f25332k == null) {
            this.f25332k = new C1068z0(getViewModelStore(), new C1068z0.d());
        }
        return this.f25332k;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        this.f25332k = null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: d */
    public void mo24555d(Bundle bundle) {
        m24587a(AbstractC1035j.a.ON_PAUSE);
        super.mo24555d(bundle);
        m24587a(AbstractC1035j.a.ON_STOP);
        m24587a(AbstractC1035j.a.ON_DESTROY);
        C1015a1 c1015a1 = this.f25331j;
        if (c1015a1 != null) {
            c1015a1.m5248a();
            this.f25331j = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        return mo23858a((Bundle) null);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f25330i;
    }

    @Override // androidx.lifecycle.InterfaceC1018b1
    public C1015a1 getViewModelStore() {
        if (this.f25331j == null) {
            this.f25331j = new C1015a1();
        }
        return this.f25331j;
    }

    public AbstractC5196b(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        m24586S();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        mo24555d((Bundle) null);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        m24587a(AbstractC1035j.a.ON_CREATE);
        m24587a(AbstractC1035j.a.ON_START);
        super.mo23858a(bundle);
        m24587a(AbstractC1035j.a.ON_RESUME);
        return true;
    }
}
