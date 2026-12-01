package com.baidu.platform.comapi.walknavi.p199k;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p199k.p202f.InterfaceC7765a;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c;
import com.baidu.platform.comapi.wnplatform.p220m.C7831a;
import com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import com.zijun.voicelib.llm.LlmConfig;
import java.math.BigDecimal;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7758a extends AbstractC7847b {

    /* JADX INFO: renamed from: a */
    private Activity f37556a;

    /* JADX INFO: renamed from: b */
    private View f37557b;

    /* JADX INFO: renamed from: e */
    private float f37560e;

    /* JADX INFO: renamed from: g */
    private double f37562g;

    /* JADX INFO: renamed from: c */
    private InterfaceC7765a f37558c = null;

    /* JADX INFO: renamed from: d */
    private boolean f37559d = true;

    /* JADX INFO: renamed from: f */
    private int f37561f = -1;

    public C7758a(Activity activity) {
        this.f37557b = null;
        this.f37556a = activity;
        this.f37557b = C7865a.m42372a(activity, C3594R.layout.wsdk_light_nav_ui_layout, null);
        C7699b.m41013m().m41093e(100);
        m41533t();
    }

    /* JADX INFO: renamed from: s */
    private void m41532s() {
        C7699b.m41013m().m41014A().m42132a(this);
        C7699b.m41013m().m41123y().m42077a((InterfaceC7811a) this);
        C7699b.m41013m().m41123y().m42079a((InterfaceC7813c) this);
        C7699b.m41013m().m41114p().m42001a(this);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: a */
    public void mo40256a(Message message) {
        C7831a.m42177a().m42180a("FootNaviPG.reRoute");
        if (this.f37559d) {
            return;
        }
        C7699b.m41013m().m41110k().run("[查看全览]按钮点击");
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: b */
    public void mo40264b(Message message) {
        C7831a.m42177a().m42180a("FootNaviPG.farAway");
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: c */
    public void mo40265c() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: c */
    public void mo40266c(int i10) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: d */
    public void mo16557d(Bundle bundle) {
        double dDoubleValue = 0.0d;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        try {
            this.f37560e = bundle.getFloat("curSpeed");
            float f11 = bundle.getInt("AddDist") / 1000.0f;
            this.f37561f = bundle.getInt("AddDist");
            dDoubleValue = BigDecimal.valueOf(f11).setScale(1, 4).doubleValue();
            f10 = bundle.getInt("RouteDist") / 1000.0f;
            float f12 = bundle.getFloat("calorie");
            C7799a.m42017b("walk cal:" + f12 + "or:" + bundle.getFloat("calorie"));
            BigDecimal.valueOf((double) f12).setScale(1, 4).doubleValue();
        } catch (Exception e10) {
            C7799a.m42017b("exception" + e10.getMessage());
        }
        this.f37562g = dDoubleValue / ((double) f10);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: e */
    public void mo40271e() {
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I;
        InterfaceC7765a interfaceC7765a = this.f37558c;
        if (interfaceC7765a != null) {
            interfaceC7765a.mo41077b();
        }
        View view = this.f37557b;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                int i10 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (i10 >= viewGroup.getChildCount()) {
                        break;
                    }
                    viewGroup.removeView(viewGroup.getChildAt(i10));
                    i10++;
                }
            }
            this.f37557b = null;
        }
        Activity activity = this.f37556a;
        if (activity != null && !activity.isFinishing() && ((walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I()) == null || !walkNaviDisplayOptionM41022I.isIsRunInFragment())) {
            this.f37556a.finish();
        }
        C7699b.m41013m().m41074a0();
        this.f37556a = null;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: f */
    public int mo40273f() {
        return 0;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: g */
    public int mo40274g() {
        return 0;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: h */
    public View mo40275h() {
        return this.f37557b;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: i */
    public float mo40276i() {
        return this.f37560e;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: j */
    public int mo40277j() {
        return 0;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: k */
    public int mo40278k() {
        return 0;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: l */
    public Handler mo40279l() {
        return null;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: m */
    public int mo40280m() {
        return 0;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: n */
    public void mo40281n() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: o */
    public void mo40282o() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    public void onFinalEnd(Message message) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    public void onIndoorEnd(Message message) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    public void onNaviLocationUpdate() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    public void onRoutePlanStart() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    public void onRoutePlanSuccess() {
        C7699b.m41013m().m41116r().m41931b();
        C7699b.m41013m().m41116r().m41979y();
        C7699b.m41013m().m41031S();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: p */
    public void mo40283p() {
        this.f37559d = true;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: q */
    public void mo40284q() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: r */
    public void mo40285r() {
        this.f37559d = false;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        m41532s();
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m41534u();
        this.f37556a = null;
    }

    /* JADX INFO: renamed from: t */
    public void m41533t() {
        if (WorkModeConfig.m41893b().m41903g()) {
            C7699b.m41013m().m41117s().m42441e().showScaleControl(false);
            C7699b.m41013m().m41117s().m42441e().showZoomControls(false);
            C7699b.m41013m().m41117s().m42441e().getMap().getUiSettings().setAllGesturesEnabled(true);
            C7699b.m41013m().m41117s().m42441e().getMap().getUiSettings().setOverlookingGesturesEnabled(false);
            mo40255a(this.f37556a, C7699b.m41013m().m41117s().m42441e(), 0, 0, 0, 0);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m41534u() {
        C7699b.m41013m().m41014A().m42138b(this);
        C7699b.m41013m().m41123y().m42080b((InterfaceC7811a) this);
        C7699b.m41013m().m41123y().m42082b((InterfaceC7813c) this);
        C7699b.m41013m().m41114p().m42005b(this);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: c */
    public void mo16556c(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: f */
    public void mo16559f(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: c */
    public void mo40267c(Message message) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a
    /* JADX INFO: renamed from: b */
    public void mo40263b(int i10) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: b */
    public void mo16555b(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: b */
    public void mo40262b() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    /* JADX INFO: renamed from: a */
    public void mo16550a(int i10) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: a */
    public void mo16553a(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40259a(String str) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40260a(boolean z10) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: a */
    public void mo16554a(byte[] bArr) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    /* JADX INFO: renamed from: a */
    public void mo16549a() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40258a(InterfaceC7765a interfaceC7765a) {
        this.f37558c = interfaceC7765a;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: e */
    public void mo40272e(Message message) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: e */
    public void mo16558e(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a
    /* JADX INFO: renamed from: d */
    public void mo40269d(Message message) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: d */
    public void mo40268d(int i10) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: d */
    public boolean mo40270d() {
        return this.f37557b == null || this.f37556a == null;
    }
}
