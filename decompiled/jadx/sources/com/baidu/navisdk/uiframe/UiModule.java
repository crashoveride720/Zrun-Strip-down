package com.baidu.navisdk.uiframe;

import android.content.Intent;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.InterfaceC1018b1;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UiModule<C extends C7246a> extends Func<C> implements InterfaceC1018b1 {

    /* JADX INFO: renamed from: j */
    protected ViewGroup f34645j;

    /* JADX INFO: renamed from: k */
    protected View f34646k;

    /* JADX INFO: renamed from: l */
    ViewGroup f34647l;

    /* JADX INFO: renamed from: m */
    View f34648m;

    /* JADX INFO: renamed from: n */
    protected volatile boolean f34649n;

    /* JADX INFO: renamed from: o */
    protected int f34650o;

    /* JADX INFO: renamed from: p */
    private C1015a1 f34651p;

    public UiModule(C c10) {
        super(c10);
    }

    /* JADX INFO: renamed from: a */
    public void mo30873a(int i10, int i11, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onActivityResult: " + i10 + SystemInfoUtil.COMMA + i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m37916b(View view, ViewGroup viewGroup) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, this.f22318g + "::Lifecycle: preloadFunc");
        }
        if (this.f34649n) {
            return;
        }
        synchronized (this.f22312b) {
            try {
                if (!this.f34649n) {
                    if (LogUtil.LOGGABLE) {
                        mo21127b("onPreload");
                    }
                    m37915a(view, viewGroup);
                    this.f34649n = true;
                    if (LogUtil.LOGGABLE) {
                        mo21126a("onPreload");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public int mo29051c(int i10) {
        return -1;
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.framework.func.BaseFunc
    public final void create() {
        if (!this.f34649n) {
            m37916b(this.f34646k, this.f34645j);
        }
        super.create();
        mo27552r();
    }

    /* JADX INFO: renamed from: d */
    public ViewGroup.LayoutParams mo30438d(int i10) {
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.framework.func.BaseFunc
    public final void destroy() {
        super.destroy();
        C1015a1 c1015a1 = this.f34651p;
        if (c1015a1 != null) {
            c1015a1.m5248a();
        }
        this.f34649n = false;
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
    }

    @Override // androidx.lifecycle.InterfaceC1018b1
    public C1015a1 getViewModelStore() {
        if (this.f34651p == null) {
            this.f34651p = new C1015a1();
        }
        return this.f34651p;
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
    }

    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return Func.C4671a.f22321a;
    }

    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public ViewGroup m37917p() {
        return this.f34645j;
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public final void pause() {
        super.pause();
    }

    /* JADX INFO: renamed from: q */
    public View m37918q() {
        return this.f34646k;
    }

    /* JADX INFO: renamed from: r */
    public void mo27552r() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public final void resume() {
        super.resume();
    }

    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[0];
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public final void start() {
        super.start();
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public final void stop() {
        super.stop();
    }

    /* JADX INFO: renamed from: t */
    public boolean mo30203t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    public void mo37919u() {
        EnumC7268i enumC7268i = EnumC7268i.NAV_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onPostUiInit!");
        }
    }

    /* JADX INFO: renamed from: v */
    public String[] mo28889v() {
        return new String[0];
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
    }

    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
    }

    /* JADX INFO: renamed from: a */
    public void m37915a(View view, ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        return super.mo19154a(c4323a);
    }

    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        return null;
    }
}
