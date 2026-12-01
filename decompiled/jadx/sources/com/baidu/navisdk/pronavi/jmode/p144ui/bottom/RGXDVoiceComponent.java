package com.baidu.navisdk.pronavi.jmode.p144ui.bottom;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5684c;
import com.baidu.navisdk.pronavi.jmode.asr.view.C5689a;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.jmode.panel.C5702d;
import com.baidu.navisdk.pronavi.jmode.panel.InterfaceC5700b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGXDVoiceComponent extends RGUiStateModuleGroup<C5978b> implements InterfaceC4673a0 {

    /* JADX INFO: renamed from: r */
    private C5689a f27575r;

    /* JADX INFO: renamed from: s */
    private InterfaceC5700b f27576s;

    /* JADX INFO: renamed from: t */
    private final Object f27577t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC20227i f27578u;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.bottom.RGXDVoiceComponent$a */
    @SuppressLint({"ViewConstructor"})
    public static final class C5721a extends View {

        /* JADX INFO: renamed from: a */
        private final C5978b f27579a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC20227i f27580b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC20227i f27581c;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.bottom.RGXDVoiceComponent$a$a */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f27582a;

            static {
                int[] iArr = new int[EnumC5684c.values().length];
                iArr[EnumC5684c.HOLDING.ordinal()] = 1;
                iArr[EnumC5684c.SHOW_NOTIFICATION.ordinal()] = 2;
                iArr[EnumC5684c.IN_ASR.ordinal()] = 3;
                f27582a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.bottom.RGXDVoiceComponent$a$b */
        public static final class b extends AbstractC15528u implements InterfaceC16556a<Rect> {
            public b() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // no.InterfaceC16556a
            public final Rect invoke() {
                Rect rect = new Rect();
                rect.left = 0;
                rect.right = C5721a.this.getUiContext().m29096R();
                int iM29095Q = C5721a.this.getUiContext().m29095Q();
                rect.bottom = iM29095Q;
                rect.top = iM29095Q - C7080b.m37804d(C4662R.dimen.navi_dimens_156dp);
                return rect;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.bottom.RGXDVoiceComponent$a$c */
        public static final class c extends AbstractC15528u implements InterfaceC16556a<Rect> {
            public c() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // no.InterfaceC16556a
            public final Rect invoke() {
                Rect rect = new Rect();
                rect.left = 0;
                rect.right = C5721a.this.getUiContext().m29096R();
                int iM29095Q = C5721a.this.getUiContext().m29095Q();
                rect.bottom = iM29095Q;
                rect.top = iM29095Q - C7080b.m37804d(C4662R.dimen.navi_dimens_198dp);
                return rect;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5721a(C5978b c5978b) {
            super(c5978b.mo20774a());
            c5978b.getClass();
            this.f27579a = c5978b;
            EnumC20229k enumC20229k = EnumC20229k.NONE;
            this.f27580b = C20228j.m95604b(enumC20229k, new b());
            this.f27581c = C20228j.m95604b(enumC20229k, new c());
        }

        private final Rect getAsrRect() {
            return (Rect) this.f27580b.getValue();
        }

        private final Rect getNotificationRect() {
            return (Rect) this.f27581c.getValue();
        }

        @Override // android.view.View
        public boolean getGlobalVisibleRect(Rect rect, Point point) {
            Rect rect2;
            C1014a0<Boolean> c1014a0M27854e;
            AbstractC1063x<EnumC5684c> abstractC1063xM27855f;
            boolean zM79938b = false;
            if (rect == null) {
                return false;
            }
            C5701c c5701c = (C5701c) this.f27579a.mo25969c(C5701c.class);
            EnumC5684c value = (c5701c == null || (abstractC1063xM27855f = c5701c.m27855f()) == null) ? null : abstractC1063xM27855f.getValue();
            int i10 = value == null ? -1 : a.f27582a[value.ordinal()];
            if (i10 == 1) {
                rect2 = new Rect();
            } else if (i10 == 2) {
                rect2 = getNotificationRect();
            } else if (i10 != 3) {
                rect2 = new Rect();
            } else {
                C5701c c5701c2 = (C5701c) this.f27579a.mo25969c(C5701c.class);
                if (c5701c2 != null && (c1014a0M27854e = c5701c2.m27854e()) != null) {
                    zM79938b = C15526s.m79938b(c1014a0M27854e.getValue(), Boolean.TRUE);
                }
                rect2 = zM79938b ? getNotificationRect() : getAsrRect();
            }
            rect.set(rect2);
            return true;
        }

        public final C5978b getUiContext() {
            return this.f27579a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.bottom.RGXDVoiceComponent$b */
    public static final class C5722b extends AbstractC15528u implements InterfaceC16556a<C5721a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f27585a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5722b(C5978b c5978b) {
            super(0);
            this.f27585a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5721a invoke() {
            return new C5721a(this.f27585a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGXDVoiceComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f27577t = new Object();
        this.f27578u = C20228j.m95604b(EnumC20229k.NONE, new C5722b(c5978b));
    }

    /* JADX INFO: renamed from: G */
    private final C5721a m27917G() {
        return (C5721a) this.f27578u.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    private final void m27918H() {
        if (this.f27576s == null) {
            synchronized (this.f27577t) {
                if (this.f27576s == null) {
                    Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
                    activityMo20781e.getClass();
                    C cM21129l = m21129l();
                    cM21129l.getClass();
                    C5702d c5702d = new C5702d(this, activityMo20781e, (C5978b) cM21129l);
                    c5702d.m27890a(((C5978b) m21129l()).m26182G());
                    this.f27576s = c5702d;
                    C20221e0 c20221e0 = C20221e0.f100007a;
                }
            }
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        InterfaceC5700b interfaceC5700b;
        C5701c c5701c;
        AbstractC1063x<EnumC5684c> abstractC1063xM27855f;
        c4323a.getClass();
        m27918H();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1111) {
            InterfaceC5700b interfaceC5700b2 = this.f27576s;
            if (interfaceC5700b2 != null) {
                ((C5702d) interfaceC5700b2).m27895f();
            }
            return null;
        }
        if (iM19143f == 1112) {
            View.OnClickListener onClickListener = (View.OnClickListener) c4323a.m19127a("close_click_listener");
            InterfaceC5700b interfaceC5700b3 = this.f27576s;
            if (interfaceC5700b3 != null) {
                ((C5702d) interfaceC5700b3).m27889a(onClickListener);
            }
            return null;
        }
        if (iM19143f == 2222) {
            InterfaceC5700b interfaceC5700b4 = this.f27576s;
            return interfaceC5700b4 != null ? C4330h.m19157a().m19164b("resultA", ((C5702d) interfaceC5700b4).m27894e()) : C4330h.m19157a().m19164b("resultA", null);
        }
        if (iM19143f != 3333) {
            if (iM19143f != 4444) {
                return super.mo19154a(c4323a);
            }
            InterfaceC5700b interfaceC5700b5 = this.f27576s;
            return interfaceC5700b5 != null ? C4330h.m19157a().m19164b("resultA", ((C5702d) interfaceC5700b5).m27893d()) : C4330h.m19157a().m19164b("resultA", null);
        }
        C5978b c5978b = (C5978b) this.f22320i;
        if (((c5978b == null || (c5701c = (C5701c) c5978b.mo25969c(C5701c.class)) == null || (abstractC1063xM27855f = c5701c.m27855f()) == null) ? null : abstractC1063xM27855f.getValue()) == EnumC5684c.ONLY_ACTION && (interfaceC5700b = this.f27576s) != null) {
            ((C5702d) interfaceC5700b).m27896g();
        }
        return null;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onContentViewCreate ");
        }
        m27918H();
        InterfaceC5700b interfaceC5700b = this.f27576s;
        if (interfaceC5700b == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.jmode.panel.RGJPanelView");
            return null;
        }
        ((C5702d) interfaceC5700b).m27888a(i10);
        InterfaceC5700b interfaceC5700b2 = this.f27576s;
        interfaceC5700b2.getClass();
        return interfaceC5700b2.mo27834c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        RGXDVoiceComponent rGXDVoiceComponent;
        super.mo19426d();
        InterfaceC5700b interfaceC5700b = this.f27576s;
        if (interfaceC5700b == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.jmode.panel.RGJPanelView");
            return;
        }
        ((C5702d) interfaceC5700b).m27888a(this.f34650o);
        InterfaceC5700b interfaceC5700b2 = this.f27576s;
        if (interfaceC5700b2 == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.jmode.panel.RGJPanelView");
            return;
        }
        ((C5702d) interfaceC5700b2).m27892c(this.f34650o);
        if (this.f27575r == null) {
            Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
            activityMo20781e.getClass();
            rGXDVoiceComponent = this;
            rGXDVoiceComponent.f27575r = new C5689a(rGXDVoiceComponent, activityMo20781e, (C5978b) m21129l(), null, 0, 24, null);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            C5689a c5689a = rGXDVoiceComponent.f27575r;
            c5689a.getClass();
            c5689a.setLayoutParams(layoutParams);
            C20221e0 c20221e0 = C20221e0.f100007a;
        } else {
            rGXDVoiceComponent = this;
        }
        ((RelativeLayout) rGXDVoiceComponent.f34646k.findViewById(C4662R.id.bnav_rg_voice_panel_layout)).addView(rGXDVoiceComponent.f27575r);
        C5689a c5689a2 = rGXDVoiceComponent.f27575r;
        c5689a2.getClass();
        c5689a2.setVisibility(0);
    }

    @Override // com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        InterfaceC5700b interfaceC5700b = this.f27576s;
        if (interfaceC5700b != null) {
            interfaceC5700b.mo27833b();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
        InterfaceC5700b interfaceC5700b = this.f27576s;
        if (interfaceC5700b != null) {
            interfaceC5700b.onPause();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        InterfaceC5700b interfaceC5700b = this.f27576s;
        if (interfaceC5700b != null) {
            interfaceC5700b.onResume();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        return new View[]{m27917G()};
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGXDVoiceComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_xd_view;
    }

    @Override // com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        InterfaceC5700b interfaceC5700b = this.f27576s;
        if (interfaceC5700b != null) {
            ((C5702d) interfaceC5700b).m27888a(configuration != null ? configuration.orientation : 1);
        } else {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.jmode.panel.RGJPanelView");
        }
    }
}
