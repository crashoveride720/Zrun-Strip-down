package com.baidu.navisdk.pronavi.p139hd.hdnavi;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4722b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.heatmonitor.C6843h;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.hdnavi.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5630a implements InterfaceC4721a, C4751a.a {

    /* JADX INFO: renamed from: a */
    private InterfaceC4722b f27283a;

    /* JADX INFO: renamed from: b */
    private boolean f27284b;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.hdnavi.a$b */
    public static final class b extends C6920u.l {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            InterfaceC4722b interfaceC4722b = C5630a.this.f27283a;
            if (interfaceC4722b != null) {
                interfaceC4722b.mo21262b();
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m27470a() {
        m27474d();
        C6823s.m34780f0().m34916f(135);
    }

    /* JADX INFO: renamed from: b */
    public final void m27472b() {
        if (this.f27284b) {
            return;
        }
        C4751a.m21395a().m21405b(this, C6843h.class, new Class[0]);
        this.f27284b = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m27473c() {
        if (C6823s.m34780f0().m34932n(135)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHDHotAlertView", "showQuitAlert is showing");
                return;
            }
            return;
        }
        InterfaceC4722b interfaceC4722b = this.f27283a;
        if (interfaceC4722b != null && !interfaceC4722b.mo21263c()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGHDHotAlertView", "showQuitAlert canShow false");
                return;
            }
            return;
        }
        if (!C6823s.m34780f0().m34878b(135)) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGHDHotAlertView", "showQuitAlert false");
                return;
            }
            return;
        }
        C6828x.m34987a().m35285f(135).m36311o(100).m36290e(10000).m36288d(C7080b.m37806f(C4662R.drawable.bnav_rg_hd_overheat_icon)).m36277a("您的手机发热严重，建议您退出车道级导航").m36287c("退出车道级").m36283b(C7080b.m37807g(C4662R.string.nsdk_string_negative)).m36303k(2).m36276a(new b()).mo23955g();
        InterfaceC4722b interfaceC4722b2 = this.f27283a;
        if (interfaceC4722b2 != null) {
            interfaceC4722b2.mo21261a();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m27474d() {
        this.f27284b = false;
        C4751a.m21395a().m21399a((C4751a.a) this);
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        if ((obj instanceof C6843h) && ((C6843h) obj).m35086a() == 3) {
            m27473c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.hdnavi.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27471a(InterfaceC4722b interfaceC4722b) {
        interfaceC4722b.getClass();
        this.f27283a = interfaceC4722b;
    }
}
