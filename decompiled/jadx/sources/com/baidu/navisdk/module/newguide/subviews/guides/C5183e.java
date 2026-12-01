package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.newguide.abs.AbstractC5122a;
import com.baidu.navisdk.module.newguide.controllers.C5128b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6952w;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5183e extends AbstractC5122a {

    /* JADX INFO: renamed from: j */
    private C5181c f25220j;

    /* JADX INFO: renamed from: k */
    private C5189k f25221k;

    /* JADX INFO: renamed from: l */
    boolean f25222l;

    /* JADX INFO: renamed from: m */
    private C5181c.d f25223m;

    /* JADX INFO: renamed from: n */
    private TTSPlayerControl.InterfaceC4617f f25224n;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.e$a */
    public class a extends TTSPlayerControl.C4618g {
        public a(C5183e c5183e) {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGExitMainRoadGuideCont", "onTTSPlayStateListener,onPlayStart,rgRepeatBroadcastModel:" + C5128b.f24690i + ",,speechId:" + str);
            }
            C6952w c6952w = C5128b.f24690i;
            if (c6952w == null || !c6952w.m36839a().equalsIgnoreCase(str)) {
                return;
            }
            C5128b.f24690i.m36840a(false);
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGExitMainRoadGuideCont", "onTTSPlayStateListener,onPlayEnd,rgRepeatBroadcastModel:" + C5128b.f24690i + ",,speechId:" + str);
            }
            C6952w c6952w = C5128b.f24690i;
            if (c6952w == null || !c6952w.m36839a().equalsIgnoreCase(str)) {
                return;
            }
            C5128b.f24690i.m36840a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.e$b */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("initPanelTouchListener", "gestureDetector,onDoubleTap,rgRepeatBroadcastModel:" + C5128b.f24690i);
            }
            if (C5128b.f24690i == null) {
                C5128b.f24690i = new C6952w(C5183e.this.m24457a0(), true);
            }
            if (C5128b.f24690i.m36841b()) {
                C5188j.m24523a(C5128b.f24690i);
            }
            return super.onDoubleTap(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.e$c */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ GestureDetector f25226a;

        public c(C5183e c5183e, GestureDetector gestureDetector) {
            this.f25226a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            GestureDetector gestureDetector = this.f25226a;
            if (gestureDetector == null) {
                return true;
            }
            gestureDetector.onTouchEvent(motionEvent);
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k == null) {
                return true;
            }
            interfaceC4704lM21161k.mo20028s();
            return true;
        }
    }

    public C5183e(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25222l = false;
        this.f25224n = new a(this);
        m24459d0();
    }

    /* JADX INFO: renamed from: Y */
    private void m24454Y() {
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.mo23851a();
            this.f25221k.mo23860b();
            this.f25221k = null;
        }
    }

    /* JADX INFO: renamed from: Z */
    private AbstractC7056a m24455Z() {
        return C7050b.m37611s() ? this.f25220j : this.f25221k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public String m24457a0() {
        return "repeat_broadcast";
    }

    /* JADX INFO: renamed from: b0 */
    private void m24458b0() {
        m24463h0();
        m24462g0();
        TTSPlayerControl.addTTSPlayStateListener(this.f25224n);
        GestureDetector gestureDetector = new GestureDetector(this.f34375b.getContext(), new b());
        if (m24455Z() != null && m24455Z().mo24425R() != null) {
            m24455Z().mo24425R().setOnTouchListener(new c(this, gestureDetector));
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGExitMainRoadGuideCont", "getxxxView() is null!!!");
        }
    }

    /* JADX INFO: renamed from: d0 */
    private void m24459d0() {
        if (this.f34375b == null) {
            return;
        }
        if (!C7050b.m37611s()) {
            this.f25221k = new C5189k(this.f34374a, this.f34375b, this.f34376c);
            C6828x.m34987a().m35323m0();
            return;
        }
        m24454Y();
        C6828x.m34987a().m35167H1();
        C5181c c5181c = new C5181c(C6784b.m34169g0().m34245v(), this.f34374a, this.f34375b, this.f34376c);
        this.f25220j = c5181c;
        C5181c.d dVar = this.f25223m;
        if (dVar != null) {
            c5181c.m24430a(dVar);
        }
    }

    /* JADX INFO: renamed from: e0 */
    private C5181c m24460e0() {
        if (this.f25220j == null) {
            C5181c c5181c = new C5181c(C6784b.m34169g0().m34245v(), this.f34374a, this.f34375b, this.f34376c);
            this.f25220j = c5181c;
            c5181c.m24430a(this.f25223m);
        }
        return this.f25220j;
    }

    /* JADX INFO: renamed from: f0 */
    private C5189k m24461f0() {
        if (this.f25221k == null) {
            this.f25221k = new C5189k(this.f34374a, this.f34375b, this.f34376c);
        }
        return this.f25221k;
    }

    /* JADX INFO: renamed from: g0 */
    private void m24462g0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGExitMainRoadGuideCont", "register,onTTSPlayStateListener:" + this.f25224n);
        }
        TTSPlayerControl.addTTSPlayStateListener(this.f25224n);
    }

    /* JADX INFO: renamed from: h0 */
    private void m24463h0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGExitMainRoadGuideCont", "unRegister,onTTSPlayStateListener:" + this.f25224n);
        }
        TTSPlayerControl.removeTTSPlayStateListener(this.f25224n);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: R */
    public int mo23700R() {
        AbstractC7056a abstractC7056aM24455Z = m24455Z();
        if (abstractC7056aM24455Z != null) {
            return abstractC7056aM24455Z.mo24426S();
        }
        return C7050b.m37611s() ? C5121a.m23683e().m23694d() : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_height);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: S */
    public boolean mo23701S() {
        return this.f24676i;
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: T */
    public void mo23702T() {
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.m24550Y();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: U */
    public void mo23703U() {
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.m24551Z();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: V */
    public void mo23704V() {
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.m24553a0();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: W */
    public void mo23705W() {
        AbstractC7056a abstractC7056aM24455Z;
        if (this.f25222l || (abstractC7056aM24455Z = m24455Z()) == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGExitMainRoadGuideCont", abstractC7056aM24455Z.getClass().getSimpleName().concat(" - showSuitableView"));
        }
        abstractC7056aM24455Z.mo24428U();
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: X */
    public void mo23706X() {
        AbstractC7056a abstractC7056aM24455Z = m24455Z();
        if (abstractC7056aM24455Z != null) {
            abstractC7056aM24455Z.mo24429V();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        C6952w c6952w;
        C5181c c5181c = this.f25220j;
        if (c5181c != null) {
            c5181c.mo23851a();
        }
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.mo23851a();
        }
        if (mo23778f() && (c6952w = C5128b.f24690i) != null) {
            c6952w.m36840a(true);
        }
        super.mo23851a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
        AbstractC7056a abstractC7056aM24455Z;
        if ((RouteGuideFSM.getInstance().getCurrentEvent() == null || !RouteGuideFSM.getInstance().getCurrentEvent().equals(RGFSMTable.FsmEvent.MSG_YAWING_START)) && (abstractC7056aM24455Z = m24455Z()) != null) {
            abstractC7056aM24455Z.mo24431b(bundle);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: e */
    public void mo23708e(int i10) {
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.m24557e(i10);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: f */
    public void mo23709f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGExitMainRoadGuideCont", "随后-setSimpleModeNextTurnVisible - visibility = " + i10);
        }
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.m24558f(i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f25222l || C6828x.m34987a().m35366y0() || C6828x.m34987a().m35184N0()) {
            return false;
        }
        if (C7050b.m37611s()) {
            m24454Y();
            C6828x.m34987a().m35167H1();
            m24460e0().mo23955g();
        } else {
            C6828x.m34987a().m35323m0();
            C5181c c5181c = this.f25220j;
            if (c5181c != null) {
                c5181c.mo23851a();
            }
            m24461f0().mo23955g();
        }
        m24458b0();
        return super.mo23955g();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        return m24455Z().mo24433v();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        C5181c c5181c = this.f25220j;
        if (c5181c != null) {
            c5181c.mo23860b();
            this.f25220j = null;
        }
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.mo23860b();
            this.f25221k = null;
        }
        m24459d0();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.module.newguide.interfaces.InterfaceC5130a
    /* JADX INFO: renamed from: f */
    public boolean mo23778f() {
        AbstractC7056a abstractC7056aM24455Z = m24455Z();
        if (abstractC7056aM24455Z != null) {
            return abstractC7056aM24455Z.mo23778f();
        }
        return false;
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: b */
    public void mo23707b(Drawable drawable) {
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.m24552a(drawable);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        m24463h0();
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.mo23860b();
        }
        C5181c c5181c = this.f25220j;
        if (c5181c != null) {
            c5181c.mo23860b();
        }
        this.f25220j = null;
        this.f25221k = null;
        this.f24676i = false;
        this.f25223m = null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        C5181c c5181c = this.f25220j;
        if (c5181c != null) {
            c5181c.mo23857a(z10);
        }
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            c5189k.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5122a
    /* JADX INFO: renamed from: g */
    public void mo23710g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGExitMainRoadGuideCont", "setSimpleModeNextTurnVisibleWithAnim: " + i10);
        }
        C5189k c5189k = this.f25221k;
        if (c5189k != null) {
            if (i10 == 0) {
                c5189k.m24554b0();
            } else {
                c5189k.m24556d0();
            }
        }
    }
}
