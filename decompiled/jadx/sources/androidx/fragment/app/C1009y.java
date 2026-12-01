package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.fragment.app.y */
/* JADX INFO: loaded from: classes.dex */
public class C1009y {

    /* JADX INFO: renamed from: a */
    public final AbstractC0960a0<?> f4426a;

    public C1009y(AbstractC0960a0<?> abstractC0960a0) {
        this.f4426a = abstractC0960a0;
    }

    /* JADX INFO: renamed from: b */
    public static C1009y m5174b(AbstractC0960a0<?> abstractC0960a0) {
        return new C1009y((AbstractC0960a0) C18595i.m90008h(abstractC0960a0, "callbacks == null"));
    }

    /* JADX INFO: renamed from: a */
    public void m5175a(Fragment fragment) {
        FragmentManager fragmentManagerM4951g = this.f4426a.m4951g();
        AbstractC0960a0<?> abstractC0960a0 = this.f4426a;
        fragmentManagerM4951g.m4869n(abstractC0960a0, abstractC0960a0, fragment);
    }

    /* JADX INFO: renamed from: c */
    public void m5176c() {
        this.f4426a.m4951g().m4903z();
    }

    /* JADX INFO: renamed from: d */
    public boolean m5177d(MenuItem menuItem) {
        return this.f4426a.m4951g().m4794C(menuItem);
    }

    /* JADX INFO: renamed from: e */
    public void m5178e() {
        this.f4426a.m4951g().m4796D();
    }

    /* JADX INFO: renamed from: f */
    public void m5179f() {
        this.f4426a.m4951g().m4800F();
    }

    /* JADX INFO: renamed from: g */
    public void m5180g() {
        this.f4426a.m4951g().m4816O();
    }

    /* JADX INFO: renamed from: h */
    public void m5181h() {
        this.f4426a.m4951g().m4824S();
    }

    /* JADX INFO: renamed from: i */
    public void m5182i() {
        this.f4426a.m4951g().m4826T();
    }

    /* JADX INFO: renamed from: j */
    public void m5183j() {
        this.f4426a.m4951g().m4830V();
    }

    /* JADX INFO: renamed from: k */
    public boolean m5184k() {
        return this.f4426a.m4951g().m4844c0(true);
    }

    /* JADX INFO: renamed from: l */
    public FragmentManager m5185l() {
        return this.f4426a.m4951g();
    }

    /* JADX INFO: renamed from: m */
    public void m5186m() {
        this.f4426a.m4951g().m4835X0();
    }

    /* JADX INFO: renamed from: n */
    public View m5187n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f4426a.m4951g().m4904z0().onCreateView(view, str, context, attributeSet);
    }
}
