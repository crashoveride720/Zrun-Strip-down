package com.baidu.navisdk.pronavi.logic.service.guidepanel;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.pronavi.constant.C5236a;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.p163ar.model.C6737a;
import com.baidu.navisdk.pronavi.data.guide.C5447b;
import com.baidu.navisdk.pronavi.data.guide.C5448c;
import com.baidu.navisdk.pronavi.data.guide.EnumC5446a;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.model.C5478s;
import com.baidu.navisdk.pronavi.data.model.C5482w;
import com.baidu.navisdk.pronavi.logic.base.AbstractC5759b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGRouteGuideService<C extends C5758a> extends RGBaseLogicService<C> implements InterfaceC5818a {

    /* JADX INFO: renamed from: q */
    private final C5478s f27848q;

    /* JADX INFO: renamed from: r */
    private InterfaceC4704l f27849r;

    /* JADX INFO: renamed from: s */
    private int f27850s;

    /* JADX INFO: renamed from: t */
    private boolean f27851t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC20227i f27852u;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.guidepanel.RGRouteGuideService$a */
    public static final class C5817a extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGRouteGuideService<C> f27853a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.guidepanel.RGRouteGuideService$a$a */
        public static final class a extends AbstractC5759b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGRouteGuideService<C> f27854a;

            public a(RGRouteGuideService<C> rGRouteGuideService) {
                this.f27854a = rGRouteGuideService;
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: b */
            public void mo20180b(Message message) {
                super.mo20180b(message);
                C5478s c5478s = ((RGRouteGuideService) this.f27854a).f27848q;
                c5478s.m26629d(false, false);
                c5478s.m26622b(false, false);
                c5478s.m26626c(false, false);
                c5478s.m26621b(false);
                c5478s.m26614a(true);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: e */
            public void mo20183e(Message message) {
                super.mo20183e(message);
                ((RGRouteGuideService) this.f27854a).f27848q.m26632e(true, false);
                ((RGRouteGuideService) this.f27854a).f27848q.m26629d(false, false);
                ((RGRouteGuideService) this.f27854a).f27848q.m26617a(EnumC5446a.HIDE_GUIDE);
                ((RGRouteGuideService) this.f27854a).f27848q.m26637i();
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: f */
            public void mo20184f(Message message) {
                super.mo20184f(message);
                this.f27854a.m28367a(message, true);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: g */
            public void mo20185g(Message message) {
                super.mo20185g(message);
                C5478s.m26604c(((RGRouteGuideService) this.f27854a).f27848q, false, false, 2, null);
                this.f27854a.m28367a(message, false);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: h */
            public void mo20186h(Message message) {
                super.mo20186h(message);
                this.f27854a.m28367a(message, false);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: i */
            public void mo20187i(Message message) {
                super.mo20187i(message);
                boolean z10 = (message == null || message.arg2 != 5 || message.arg1 == 11) ? false : true;
                if (message == null || message.arg1 != 6) {
                    this.f27854a.m28376d(z10);
                }
            }

            @Override // com.baidu.navisdk.pronavi.logic.base.AbstractC5759b
            /* JADX INFO: renamed from: j */
            public void mo28086j(Message message) {
                super.mo28086j(message);
                C5478s.m26604c(((RGRouteGuideService) this.f27854a).f27848q, true, false, 2, null);
            }

            @Override // com.baidu.navisdk.pronavi.logic.base.AbstractC5759b
            /* JADX INFO: renamed from: k */
            public void mo28087k(Message message) {
                super.mo28087k(message);
                C5478s.m26604c(((RGRouteGuideService) this.f27854a).f27848q, true, false, 2, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5817a(RGRouteGuideService<C> rGRouteGuideService) {
            super(0);
            this.f27853a = rGRouteGuideService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(this.f27853a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGRouteGuideService(C c10) {
        super(c10);
        c10.getClass();
        this.f27848q = (C5478s) ((C5758a) this.f22320i).m25951b(C5478s.class);
        this.f27852u = C20228j.m95603a(new C5817a(this));
    }

    /* JADX INFO: renamed from: A */
    private final boolean m28363A() {
        return ((C6737a) ((C5758a) this.f22320i).m25951b(C6737a.class)).m33894b();
    }

    /* JADX INFO: renamed from: B */
    private final void m28364B() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateNextRoadFromFuzzyIfNeed: ");
        }
        C5448c c5448cM26623c = this.f27848q.m26623c();
        String strM26328h = c5448cM26623c.m26313f().m26328h();
        int iM26329i = c5448cM26623c.m26313f().m26329i();
        if (TextUtils.isEmpty(strM26328h) && iM26329i <= 0 && c5448cM26623c.m26314g()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "next guide info empty, and update top panel by gfgi");
            }
            Bundle bundle = new Bundle();
            JNIGuidanceControl.getInstance().getFirstRouteGuideInfo(bundle);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRouteGuideM", "bundle: " + bundle);
            }
            if (bundle.getInt("resid", 0) > 0) {
                this.f27848q.m26631e(bundle);
                InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
                if (interfaceC4704lM21161k != null) {
                    interfaceC4704lM21161k.mo20009j(c5448cM26623c.m26313f().m26332l());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m28374b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateFirstGuideData: " + bundle);
        }
        if (bundle != null) {
            boolean z10 = false;
            int i10 = bundle.getInt("resid", 0);
            this.f27848q.m26625c(bundle);
            if (this.f27848q.m26623c().m26314g() && i10 > 0) {
                z10 = true;
            }
            m28376d(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m28375c(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateNormalGuideData: " + bundle);
        }
        this.f27848q.m26634f(bundle);
        if (bundle != null) {
            C5448c c5448cM26623c = this.f27848q.m26623c();
            if (this.f27849r == null) {
                c5448cM26623c = null;
            }
            if (c5448cM26623c != null) {
                String strM26328h = c5448cM26623c.m26313f().m26328h();
                int iM26329i = c5448cM26623c.m26313f().m26329i();
                String strM26325e = c5448cM26623c.m26313f().m26325e();
                InterfaceC4704l interfaceC4704l = this.f27849r;
                if (interfaceC4704l != null) {
                    interfaceC4704l.mo19977a(strM26328h, iM26329i, strM26325e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final EnumC5850a m28378y() {
        EnumC5850a enumC5850aM26572c;
        C5474o.b value = ((C5474o) ((C5758a) this.f22320i).m25951b(C5474o.class)).m26559c().getValue();
        return (value == null || (enumC5850aM26572c = value.m26572c()) == null) ? EnumC5850a.D2 : enumC5850aM26572c;
    }

    /* JADX INFO: renamed from: z */
    private final AbstractC5759b m28379z() {
        return (AbstractC5759b) this.f27852u.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        switch (c4323a.m19143f()) {
            case 600001:
                this.f27848q.m26621b(false);
                this.f27848q.m26614a(true);
                return null;
            case 600002:
            case 600003:
            case 600004:
            case 600005:
            case 600007:
            case 600011:
            case 600013:
            case 600014:
            default:
                return null;
            case 600006:
            case 600010:
            case 600012:
                if (this.f27848q.m26617a(EnumC5446a.HIDE_GUIDE)) {
                    this.f27848q.m26637i();
                }
                return null;
            case 600008:
                this.f27848q.m26610a(c4323a.m19135c("paramA"));
                return null;
            case 600009:
                this.f27848q.m26617a(EnumC5446a.HIDE_GUIDE);
                this.f27848q.m26615a(true, false);
                this.f27848q.m26637i();
                return null;
            case 600015:
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "updateFirstGuideData: isFirstDataOk");
                }
                m28374b((Bundle) c4323a.m19127a("paramA"));
                return null;
            case 600016:
                this.f27848q.m26618b();
                return null;
            case 600017:
                this.f27848q.m26623c().m26313f().m26319a(false);
                C5478s.m26602a(this.f27848q, false, false, 2, null);
                return null;
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        this.f27851t = C5032a.m23099b().m23105a("is_close_3d_guide_panel", false);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onCreate: " + this.f27851t);
        }
        if (((C5758a) this.f22320i).m28084r() && BNSettingManager.getBoolean(SettingParams.Key.MOCK_NAVI_SUPPORT_HD_NAVI, false)) {
            this.f27851t = true;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "onCreate isMockNavi support hd navi");
            }
        }
        C5478s c5478s = this.f27848q;
        int[] iArr = C5236a.f25543a;
        iArr.getClass();
        c5478s.m26616a(iArr);
        this.f27849r = C4678c.m21147p().m21161k();
        super.mo19426d();
        final C5482w c5482w = (C5482w) ((C5758a) this.f22320i).m25951b(C5482w.class);
        c5482w.m26663d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.guidepanel.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGRouteGuideService.m28370a(this.f27855a, c5482w, (C5482w.a) obj);
            }
        });
        ((C5474o) ((C5758a) this.f22320i).m25951b(C5474o.class)).m26559c().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.guidepanel.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGRouteGuideService.m28369a(this.f27857a, (C5474o.b) obj);
            }
        });
        ((C6737a) ((C5758a) this.f22320i).m25951b(C6737a.class)).m33895c().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.guidepanel.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGRouteGuideService.m28371a(this.f27858a, (Boolean) obj);
            }
        });
        this.f27848q.m26637i();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f27848q.m26636h();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGRouteGuideService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4100, 4146, 4147, 4148, 4409, 4406, 4410, 4407, 4411, 4408, 4432, 4108};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: u */
    public AbstractC5759b mo28069u() {
        return m28379z();
    }

    @Override // com.baidu.navisdk.pronavi.logic.service.guidepanel.InterfaceC5818a
    /* JADX INFO: renamed from: b */
    public void mo28381b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onChangeOrientation: " + this.f27850s + " -> " + i10);
        }
        if (this.f27850s != i10) {
            this.f27850s = i10;
            if (m28071x()) {
                m28373a(m28378y(), false, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28370a(RGRouteGuideService rGRouteGuideService, C5482w c5482w, C5482w.a aVar) {
        rGRouteGuideService.getClass();
        c5482w.getClass();
        rGRouteGuideService.f27848q.m26612a(aVar.m26665a(), c5482w.m26664e().m26674c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28369a(RGRouteGuideService rGRouteGuideService, C5474o.b bVar) {
        rGRouteGuideService.getClass();
        rGRouteGuideService.m28373a(bVar.m26572c(), rGRouteGuideService.m28363A(), rGRouteGuideService.m28071x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28371a(RGRouteGuideService rGRouteGuideService, Boolean bool) {
        rGRouteGuideService.getClass();
        EnumC5850a enumC5850aM28378y = rGRouteGuideService.m28378y();
        bool.getClass();
        rGRouteGuideService.m28373a(enumC5850aM28378y, bool.booleanValue(), rGRouteGuideService.m28071x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28367a(Message message, boolean z10) {
        Integer numValueOf = message != null ? Integer.valueOf(message.arg2) : null;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a(this.f22318g, "onStartYawing naviSight=" + numValueOf + "，isFake" + z10);
        }
        C5478s.m26603b(this.f27848q, z10, false, 2, null);
        C5478s.m26605d(this.f27848q, true, false, 2, null);
        this.f27848q.m26619b(0);
        if ((numValueOf != null && numValueOf.intValue() == 7) || C6813d.m34556K().m34634m()) {
            return;
        }
        this.f27848q.m26614a(false);
        this.f27848q.m26621b(false);
        if (z10) {
            return;
        }
        this.f27848q.m26637i();
    }

    /* JADX INFO: renamed from: a */
    private final void m28373a(EnumC5850a enumC5850a, boolean z10, boolean z11) {
        int i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateGuidePanelMode mapState: " + enumC5850a + ", isArNavi: " + z10 + ", curOrientation:" + this.f27850s + ", isICar:" + z11);
        }
        if (z10) {
            i10 = 3;
        } else {
            i10 = (!this.f27851t && !(z11 && this.f27850s == 2) && (enumC5850a == EnumC5850a.D3 || enumC5850a == EnumC5850a.SPLIT)) ? 2 : 1;
        }
        this.f27848q.m26624c(i10);
    }

    /* JADX INFO: renamed from: a */
    private final void m28366a(Bundle bundle) {
        this.f27848q.m26613a(bundle);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 == 4100) {
            m28375c(m28066c(message));
            return;
        }
        if (i10 == 4108) {
            m28366a(m28066c(message));
            return;
        }
        if (i10 != 4432) {
            switch (i10) {
                case 4146:
                case 4147:
                    this.f27848q.m26611a(i10, m28066c(message));
                    break;
                case 4148:
                    this.f27848q.m26611a(i10, (Bundle) null);
                    break;
                default:
                    switch (i10) {
                        case 4406:
                        case 4407:
                            this.f27848q.m26628d(m28066c(message));
                            break;
                        case 4408:
                            this.f27848q.m26628d(null);
                            break;
                        case 4409:
                        case 4410:
                            this.f27848q.m26620b(m28066c(message));
                            break;
                        case 4411:
                            this.f27848q.m26620b((Bundle) null);
                            break;
                    }
                    break;
            }
            return;
        }
        this.f27848q.m26619b(0);
        this.f27848q.m26621b(false);
        this.f27848q.m26614a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m28376d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleNaviSightChange: " + z10);
        }
        C5448c c5448cM26623c = this.f27848q.m26623c();
        if (z10) {
            C5447b c5447bM26311d = c5448cM26623c.m26311d();
            String strM36432f = C6929b0.m36405D().m36432f();
            strM36432f.getClass();
            c5447bM26311d.m26296a(strM36432f);
            c5448cM26623c.m26306a(EnumC5446a.FUZZY);
        } else {
            c5448cM26623c.m26311d().m26296a("");
            EnumC5446a enumC5446a = EnumC5446a.FUZZY;
            c5448cM26623c.m26308b(enumC5446a);
            if (c5448cM26623c.m26310c(enumC5446a)) {
                m28364B();
            }
        }
        this.f27848q.m26637i();
    }
}
