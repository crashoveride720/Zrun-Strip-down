package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.h */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6874h {

    /* JADX INFO: renamed from: a */
    public int f32821a;

    /* JADX INFO: renamed from: b */
    protected Context f32822b;

    /* JADX INFO: renamed from: a */
    public void mo35431a(boolean z10) {
    }

    /* JADX INFO: renamed from: d */
    public abstract RelativeLayout.LayoutParams mo35432d();

    /* JADX INFO: renamed from: e */
    public abstract View mo35433e();

    /* JADX INFO: renamed from: f */
    public boolean mo35652f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void mo35508g() {
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo35434h();

    /* JADX INFO: renamed from: i */
    public void m35653i() {
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo35435j();

    /* JADX INFO: renamed from: k */
    public abstract void mo35436k();

    public String toString() {
        return "RGMMBaseCardView{mType=" + this.f32821a + ", getView = " + mo35433e() + '}';
    }
}
