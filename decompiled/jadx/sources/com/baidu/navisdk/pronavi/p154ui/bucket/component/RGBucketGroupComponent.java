package com.baidu.navisdk.pronavi.p154ui.bucket.component;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.logic.ugc.C5882b;
import com.baidu.navisdk.pronavi.logic.ugc.InterfaceC5881a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.pronavi.p154ui.bucket.RGLandGuideBelowBucketComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.RGLeftBucketComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.RGRightBucketComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6017c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed.C6027a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed.C6028b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public class RGBucketGroupComponent extends RGUiModuleGroup<C5978b> {

    /* JADX INFO: renamed from: r */
    private RGLeftBucketComponent f28250r;

    /* JADX INFO: renamed from: s */
    private RGRightBucketComponent f28251s;

    /* JADX INFO: renamed from: t */
    private RGLandGuideBelowBucketComponent f28252t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC20227i f28253u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC20227i f28254v;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.component.RGBucketGroupComponent$a */
    public static final class C5998a extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.component.RGBucketGroupComponent$a$a */
        public static final class a implements InterfaceC5881a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGBucketGroupComponent f28256a;

            public a(RGBucketGroupComponent rGBucketGroupComponent) {
                this.f28256a = rGBucketGroupComponent;
            }

            @Override // com.baidu.navisdk.pronavi.logic.ugc.InterfaceC5881a
            /* JADX INFO: renamed from: a */
            public void mo28608a(int i10, String str, int i11) {
                str.getClass();
                this.f28256a.m29235a(i10, str, i11);
            }
        }

        public C5998a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(RGBucketGroupComponent.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.component.RGBucketGroupComponent$b */
    public static final class C5999b extends AbstractC15528u implements InterfaceC16556a<C5882b> {

        /* JADX INFO: renamed from: a */
        public static final C5999b f28257a = new C5999b();

        public C5999b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5882b invoke() {
            return new C5882b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGBucketGroupComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28253u = C20228j.m95604b(EnumC20229k.NONE, C5999b.f28257a);
        this.f28254v = C20228j.m95603a(new C5998a());
    }

    /* JADX INFO: renamed from: K */
    private final InterfaceC5881a m29230K() {
        return (InterfaceC5881a) this.f28254v.getValue();
    }

    /* JADX INFO: renamed from: L */
    private final C5882b m29231L() {
        return (C5882b) this.f28253u.getValue();
    }

    /* JADX INFO: renamed from: M */
    private final boolean m29232M() {
        return ((C6017c) m29241a(40, C6017c.class)) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    private final void m29233N() {
        C6085b c6085b;
        if (!m29232M() || (c6085b = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class)) == null) {
            return;
        }
        c6085b.m29659k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    private final void m29234O() {
        C6092b c6092b;
        if (!m29232M() || (c6092b = (C6092b) ((C5978b) m21129l()).mo25969c(C6092b.class)) == null) {
            return;
        }
        c6092b.m29745n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private final C4330h m29237b(C4323a c4323a) {
        C6085b c6085b;
        if (!m29232M()) {
            return null;
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1001) {
            C6085b c6085b2 = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class);
            if (c6085b2 != null) {
                c6085b2.m29647c(0);
            }
        } else if (iM19143f == 1002) {
            C6085b c6085b3 = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class);
            if (c6085b3 != null) {
                c6085b3.m29650d(0);
            }
        } else if (iM19143f == 1005) {
            m29233N();
            m29234O();
        } else if (iM19143f == 1017) {
            m29238c(c4323a);
        } else if (iM19143f == 2003) {
            C6085b c6085b4 = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class);
            if (c6085b4 != null) {
                c6085b4.m29655f(c4323a.m19134b("paramA"));
            }
        } else if (iM19143f == 2018 && (c6085b = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class)) != null) {
            c6085b.m29661m();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private final void m29239e(boolean z10) {
        C6092b c6092b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshFuzzyGuideView:" + z10 + ",last:" + C6828x.m34987a().m35366y0());
        }
        if (z10 || C6828x.m34987a().m35366y0()) {
            RGRightBucketComponent rGRightBucketComponent = this.f28251s;
            if (rGRightBucketComponent != null) {
                rGRightBucketComponent.m29228e(z10);
            }
            if (!m29232M() || (c6092b = (C6092b) ((C5978b) m21129l()).mo25969c(C6092b.class)) == null) {
                return;
            }
            c6092b.m29745n();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup
    /* JADX INFO: renamed from: H */
    public void mo29088H() {
        super.mo29088H();
        m29234O();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup
    /* JADX INFO: renamed from: I */
    public void mo29089I() {
        super.mo29089I();
        C6017c c6017c = (C6017c) m29241a(40, C6017c.class);
        if (c6017c != null) {
            c6017c.m29341b(false);
        }
    }

    /* JADX INFO: renamed from: J */
    public void m29240J() {
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        RGLandGuideBelowBucketComponent rGLandGuideBelowBucketComponent;
        c4323a.getClass();
        C4330h c4330hM29237b = m29237b(c4323a);
        if (c4330hM29237b != null) {
            return c4330hM29237b;
        }
        C4330h c4330hMo19154a = (this.f34650o != 2 || (rGLandGuideBelowBucketComponent = this.f28252t) == null) ? null : rGLandGuideBelowBucketComponent.mo19154a(c4323a);
        RGLeftBucketComponent rGLeftBucketComponent = this.f28250r;
        C4330h c4330hMo19154a2 = rGLeftBucketComponent != null ? rGLeftBucketComponent.mo19154a(c4323a) : null;
        RGRightBucketComponent rGRightBucketComponent = this.f28251s;
        C4330h c4330hMo19154a3 = rGRightBucketComponent != null ? rGRightBucketComponent.mo19154a(c4323a) : null;
        if (c4330hMo19154a == null) {
            return c4330hMo19154a2 == null ? c4330hMo19154a3 : c4330hMo19154a2;
        }
        return c4330hMo19154a;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup
    /* JADX INFO: renamed from: c */
    public void mo28943c(String str, String str2, Bundle bundle) {
        boolean z10;
        super.mo28943c(str, str2, bundle);
        String string = null;
        if (bundle != null) {
            z10 = bundle.getBoolean(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE);
            string = bundle.getString(RGFSMTable.FsmParamsKey.RUN_EVENT, null);
        } else {
            z10 = false;
        }
        if (z10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "onEnter: isOrientationChange");
                return;
            }
            return;
        }
        if (TextUtils.equals(str, str2) && C15526s.m79938b(RGFSMTable.FsmState.BrowseMap, str) && !C15526s.m79938b(RGFSMTable.FsmEvent.VOICE_STATE_EXIT, string)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "onEnter: org == dest(" + str + ")," + string);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(this.f22318g, "onEnter: " + str + " -> " + str2 + ", " + string);
        }
        RGLeftBucketComponent rGLeftBucketComponent = this.f28250r;
        if (rGLeftBucketComponent != null) {
            rGLeftBucketComponent.mo29137R();
        }
        RGRightBucketComponent rGRightBucketComponent = this.f28251s;
        if (rGRightBucketComponent != null) {
            rGRightBucketComponent.mo29137R();
        }
        RGLandGuideBelowBucketComponent rGLandGuideBelowBucketComponent = this.f28252t;
        if (rGLandGuideBelowBucketComponent != null) {
            rGLandGuideBelowBucketComponent.mo29137R();
        }
        C6017c c6017c = (C6017c) m29241a(40, C6017c.class);
        if (c6017c != null) {
            c6017c.mo29254a(str2, str);
        }
        m29234O();
        m29233N();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f28250r = (RGLeftBucketComponent) m37921c("RGLeftBucketComponent");
        this.f28251s = (RGRightBucketComponent) m37921c("RGRightBucketComponent");
        this.f28252t = (RGLandGuideBelowBucketComponent) m37921c("RGLandGuideBelowBucketComponent");
        m29231L().m28617b();
        m29231L().m28616a(m29230K());
        m29240J();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGBucketGroupComponent";
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m29241a(int i10, Class<T> cls) {
        RGLandGuideBelowBucketComponent rGLandGuideBelowBucketComponent;
        cls.getClass();
        T t10 = (this.f34650o != 2 || (rGLandGuideBelowBucketComponent = this.f28252t) == null) ? null : (T) rGLandGuideBelowBucketComponent.m29139a(i10, cls);
        if (t10 == null) {
            RGLeftBucketComponent rGLeftBucketComponent = this.f28250r;
            t10 = rGLeftBucketComponent != null ? (T) rGLeftBucketComponent.m29139a(i10, cls) : null;
        }
        if (t10 != null) {
            return t10;
        }
        RGRightBucketComponent rGRightBucketComponent = this.f28251s;
        if (rGRightBucketComponent != null) {
            return (T) rGRightBucketComponent.m29139a(i10, cls);
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup
    /* JADX INFO: renamed from: d */
    public void mo29090d(Message message) {
        message.getClass();
        super.mo29090d(message);
        if (message.arg2 == 5) {
            m29239e(message.arg1 != 11);
        } else {
            m29239e(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m29235a(int i10, String str, int i11) {
        if (m29232M()) {
            C6085b c6085b = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class);
            if (c6085b != null) {
                c6085b.m29639a(i10, str, i11);
            }
            C6092b c6092b = (C6092b) ((C5978b) m21129l()).mo25969c(C6092b.class);
            if (c6092b != null) {
                c6092b.m29724a(i10, str, i11);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C6085b c6085b = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class);
        if (c6085b != null) {
            c6085b.mo27491b(this.f34650o);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m29231L().m28615a();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        return view;
    }

    /* JADX INFO: renamed from: c */
    private final void m29238c(C4323a c4323a) {
        int iM19135c = c4323a.m19135c("paramA");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshBtnVisible: " + C7050b.m37580a(iM19135c));
        }
        if (iM19135c == 22) {
            m29234O();
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup
    /* JADX INFO: renamed from: c */
    public void mo28944c(boolean z10) {
        super.mo28944c(z10);
        C6056a c6056a = (C6056a) m29241a(2, C6056a.class);
        if (c6056a != null) {
            c6056a.m29514b(z10);
        }
        C6028b c6028b = (C6028b) m29241a(3, C6028b.class);
        if (c6028b != null) {
            c6028b.m29413b(z10);
        }
        C6027a c6027a = (C6027a) m29241a(48, C6027a.class);
        if (c6027a != null) {
            c6027a.m29393b(z10);
        }
    }
}
