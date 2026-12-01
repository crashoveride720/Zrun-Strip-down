package com.baidu.navisdk.module.newguide.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5135c {

    /* JADX INFO: renamed from: a */
    private AbstractC5133a f24740a = null;

    /* JADX INFO: renamed from: m */
    private void m23875m() {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.mo23860b();
            this.f24740a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23879a(Activity activity, C5978b c5978b, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSettingPageMana", "showMenuMoreView: " + i10);
        }
        if (viewGroup == null) {
            enumC7268i.m38105a("Common: ", "showMenuMoreView mRootViewGroup is null");
            return;
        }
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37245b().m34522f();
        }
        if (this.f24740a == null) {
            this.f24740a = m23876a(c5978b);
        }
        this.f24740a.m23856a(EnumC4915u.SPECIFIC, true);
    }

    /* JADX INFO: renamed from: b */
    public void m23885b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSettingPageMana", "updateStyle: " + z10);
        }
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.mo23857a(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m23886c() {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.m23845V();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m23887d() {
        AbstractC5133a abstractC5133a = this.f24740a;
        return abstractC5133a != null && abstractC5133a.m23846W();
    }

    /* JADX INFO: renamed from: e */
    public boolean m23888e() {
        return m23887d();
    }

    /* JADX INFO: renamed from: f */
    public void m23889f() {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.m23847X();
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m23890g() {
        AbstractC5133a abstractC5133a = this.f24740a;
        return abstractC5133a != null && abstractC5133a.m23859a0();
    }

    /* JADX INFO: renamed from: h */
    public void m23891h() {
        m23875m();
    }

    /* JADX INFO: renamed from: i */
    public void m23892i() {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.mo23837G();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m23893j() {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.onResume();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m23894k() {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.mo23840Q();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m23895l() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSettingPageMana", "mNewSettingPage 17.2已删除，mRGToolboxView 16.10 货车、摩托车迁移删除");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23884b() {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.m23865e0();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23877a() {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.mo23869h();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23878a(int i10, int i11, Intent intent) {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.m23853a(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23880a(Context context, C5978b c5978b, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        if (this.f24740a == null) {
            this.f24740a = m23876a(c5978b);
        }
        this.f24740a.mo23955g();
    }

    /* JADX INFO: renamed from: a */
    public void m23882a(String str) {
        AbstractC5133a abstractC5133a;
        AbstractC5133a abstractC5133a2 = this.f24740a;
        if (abstractC5133a2 != null) {
            abstractC5133a2.m23863d0();
        }
        if (!"car_owner_plate_setting".equals(str) || (abstractC5133a = this.f24740a) == null) {
            return;
        }
        abstractC5133a.m23843T();
    }

    /* JADX INFO: renamed from: a */
    public void m23883a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSettingPageMana", "onNetworkStatueChange: " + z10);
        }
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a != null) {
            abstractC5133a.m23868g(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23881a(ViewGroup viewGroup, int i10) {
        AbstractC5133a abstractC5133a = this.f24740a;
        if (abstractC5133a == null || !abstractC5133a.mo23778f()) {
            return;
        }
        this.f24740a.mo23854a(viewGroup, i10);
    }

    /* JADX INFO: renamed from: a */
    public C5134b m23876a(C5978b c5978b) {
        C4330h c4330hM19126a = c5978b.m20786j().m19141e("RGNewBottomComponent").m19123a(5003).m19126a();
        if (c4330hM19126a == null) {
            return null;
        }
        return (C5134b) c4330hM19126a.m19161a("resultA", (Object) null);
    }
}
