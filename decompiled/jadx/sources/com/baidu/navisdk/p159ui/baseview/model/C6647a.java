package com.baidu.navisdk.p159ui.baseview.model;

import android.view.ViewGroup;
import com.baidu.navisdk.p159ui.baseview.interfaces.InterfaceC6646a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.baseview.model.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6647a {

    /* JADX INFO: renamed from: a */
    private ViewGroup f31400a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f31401b;

    /* JADX INFO: renamed from: c */
    private boolean f31402c = true;

    /* JADX INFO: renamed from: d */
    private InterfaceC6646a.b f31403d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6646a.e f31404e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6646a.d f31405f;

    /* JADX INFO: renamed from: g */
    private InterfaceC6646a.c f31406g;

    /* JADX INFO: renamed from: h */
    private InterfaceC6646a.a f31407h;

    /* JADX INFO: renamed from: a */
    public ViewGroup m33398a() {
        return this.f31401b;
    }

    /* JADX INFO: renamed from: b */
    public void m33402b(ViewGroup viewGroup) {
        this.f31400a = viewGroup;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC6646a.c m33403c() {
        return this.f31406g;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC6646a.d m33404d() {
        return this.f31405f;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC6646a.b m33405e() {
        return this.f31403d;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC6646a.e m33406f() {
        return this.f31404e;
    }

    /* JADX INFO: renamed from: g */
    public ViewGroup m33407g() {
        return this.f31400a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m33408h() {
        return this.f31402c;
    }

    public String toString() {
        return "BaseParams{mRootView=" + this.f31400a + ", mContainerView=" + this.f31401b + ", isUseInnerAnimation=" + this.f31402c + ", mOnOutClickListener=" + this.f31403d + ", mOnShowListener=" + this.f31404e + ", mOnHideListener=" + this.f31405f + ", mOnDismissListener=" + this.f31406g + ", mOnCancelListener=" + this.f31407h + '}';
    }

    /* JADX INFO: renamed from: a */
    public void m33399a(ViewGroup viewGroup) {
        this.f31401b = viewGroup;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC6646a.a m33401b() {
        return this.f31407h;
    }

    /* JADX INFO: renamed from: a */
    public void m33400a(InterfaceC6646a.b bVar) {
        this.f31403d = bVar;
    }
}
