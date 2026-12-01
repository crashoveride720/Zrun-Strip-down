package com.baidu.navisdk.yellowbannerui.view.params;

import com.baidu.navisdk.p159ui.baseview.model.C6647a;
import com.baidu.navisdk.yellowbannerui.config.C7473f;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.view.params.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7486a extends C6647a {

    /* JADX INFO: renamed from: i */
    private int f35853i;

    /* JADX INFO: renamed from: j */
    private boolean f35854j;

    /* JADX INFO: renamed from: k */
    private C7495d f35855k;

    /* JADX INFO: renamed from: l */
    private C7473f.b f35856l = new C7473f.a();

    /* JADX INFO: renamed from: m */
    private boolean f35857m;

    /* JADX INFO: renamed from: a */
    public void m39491a(C7495d c7495d) {
        this.f35855k = c7495d;
    }

    /* JADX INFO: renamed from: b */
    public void m39494b(boolean z10) {
        this.f35857m = z10;
    }

    /* JADX INFO: renamed from: c */
    public void m39495c(boolean z10) {
        this.f35854j = z10;
    }

    /* JADX INFO: renamed from: i */
    public int m39496i() {
        return this.f35853i;
    }

    /* JADX INFO: renamed from: j */
    public C7495d m39497j() {
        return this.f35855k;
    }

    /* JADX INFO: renamed from: k */
    public C7473f.b m39498k() {
        return this.f35856l;
    }

    /* JADX INFO: renamed from: l */
    public boolean m39499l() {
        return this.f35857m;
    }

    /* JADX INFO: renamed from: m */
    public boolean m39500m() {
        return this.f35854j;
    }

    @Override // com.baidu.navisdk.p159ui.baseview.model.C6647a
    public String toString() {
        return super.toString() + "\nRouteCarYBannerParams{routeCarYBannerModel=" + this.f35855k + "isShowArrowBg=" + this.f35857m + '}';
    }

    /* JADX INFO: renamed from: a */
    public void m39492a(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    public void m39493b(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public void m39490a(int i10) {
        this.f35853i = i10;
    }
}
