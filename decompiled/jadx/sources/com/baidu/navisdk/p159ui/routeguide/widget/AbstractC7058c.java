package com.baidu.navisdk.p159ui.routeguide.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7058c extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    private String f34370i;

    /* JADX INFO: renamed from: j */
    private boolean f34371j;

    /* JADX INFO: renamed from: k */
    protected View f34372k;

    /* JADX INFO: renamed from: l */
    protected ViewGroup f34373l;

    public AbstractC7058c(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f34370i = "BNBaseOrientationView";
        this.f34371j = false;
        this.f34372k = null;
        this.f34373l = null;
        this.f34370i = mo24507W();
    }

    /* JADX INFO: renamed from: R */
    public boolean m37694R() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public abstract ViewGroup.LayoutParams mo24503S();

    /* JADX INFO: renamed from: T */
    public abstract int mo24504T();

    /* JADX INFO: renamed from: U */
    public abstract int mo24505U();

    /* JADX INFO: renamed from: V */
    public abstract int mo24506V();

    /* JADX INFO: renamed from: W */
    public abstract String mo24507W();

    /* JADX INFO: renamed from: X */
    public abstract void mo35991X();

    /* JADX INFO: renamed from: Y */
    public final void m37695Y() {
        int iMo24505U;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34370i, "initView");
        }
        this.f34371j = true;
        if (1 == C6828x.m34987a().m35144A()) {
            this.f34379f = 1;
            iMo24505U = mo24506V();
        } else {
            this.f34379f = 2;
            iMo24505U = mo24505U();
        }
        boolean zM37694R = m37694R();
        Context context = this.f34374a;
        if (zM37694R) {
            this.f34372k = C7080b.m37782a(context, iMo24505U, (ViewGroup) null);
        } else {
            this.f34372k = JarUtils.inflate(context, iMo24505U, null);
        }
        if (this.f34372k == null && LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34370i, "initView -- mRootView == null!, mCurOrientation = " + this.f34379f);
        }
        mo24508Z();
        mo35991X();
        mo35992a0();
        if (m37694R()) {
            return;
        }
        mo23857a(C7080b.m37800b());
    }

    /* JADX INFO: renamed from: Z */
    public abstract void mo24508Z();

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        mo35993e(i10);
        super.mo23854a(viewGroup, i10);
        m37697e(true);
        if (mo24506V() != mo24505U()) {
            m37695Y();
        }
        if (mo23778f()) {
            m37696d(true);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f34372k.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f34372k);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public abstract void mo35992a0();

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        View view = this.f34372k;
        if (view != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.f34372k);
                }
            } catch (Exception unused) {
                LogUtil.m37974e(this.f34370i, "webview dispose exception");
            }
        }
        this.f34373l = null;
        this.f34372k = null;
        this.f34371j = false;
    }

    /* JADX INFO: renamed from: d */
    public void m37696d(boolean z10) {
        ViewGroup viewGroup = this.f34373l;
        if (viewGroup == null) {
            LogUtil.m37974e(this.f34370i, "addToContainner mRootViewContainer is null");
            return;
        }
        if (viewGroup.getChildCount() != 0 && !z10) {
            LogUtil.m37974e(this.f34370i, "addToContainner has done");
            return;
        }
        this.f34373l.removeAllViews();
        View view = this.f34372k;
        if (view == null) {
            LogUtil.m37974e(this.f34370i, "addToContainner mRootView is null");
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f34372k);
        }
        if (!mo23778f()) {
            this.f34373l.setVisibility(8);
            LogUtil.m37974e(this.f34370i, "addToContainer isVisibility false");
            return;
        }
        ViewGroup.LayoutParams layoutParamsMo24503S = mo24503S();
        if (layoutParamsMo24503S != null) {
            this.f34372k.setLayoutParams(layoutParamsMo24503S);
        }
        this.f34373l.addView(this.f34372k);
        this.f34373l.setVisibility(0);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo35993e(int i10);

    /* JADX INFO: renamed from: e */
    public void m37697e(boolean z10) {
        if (this.f34373l == null || z10) {
            if (this.f34375b == null) {
                this.f34375b = C6828x.m34987a().m35159F();
            }
            ViewGroup viewGroup = this.f34375b;
            if (viewGroup == null) {
                LogUtil.m37974e(this.f34370i, "initViewContainner error mRootViewGroup is null");
            } else {
                this.f34373l = (ViewGroup) viewGroup.findViewById(mo24504T());
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public final boolean mo23955g() {
        return mo23858a((Bundle) null);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        super.mo23858a(bundle);
        if (!this.f34371j || this.f34372k == null) {
            m37695Y();
        }
        m37697e(false);
        m37696d(false);
        ViewGroup viewGroup = this.f34373l;
        if (viewGroup == null) {
            return true;
        }
        viewGroup.setVisibility(0);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        ViewGroup viewGroup = this.f34373l;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }
}
