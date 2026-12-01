package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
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
import com.baidu.navisdk.module.newguide.abs.AbstractC5125d;
import com.baidu.navisdk.module.newguide.controllers.C5128b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6859c0;
import com.baidu.navisdk.p159ui.routeguide.model.C6952w;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5187i extends AbstractC5125d {

    /* JADX INFO: renamed from: i */
    private C5185g f25265i;

    /* JADX INFO: renamed from: j */
    private C6859c0 f25266j;

    /* JADX INFO: renamed from: k */
    boolean f25267k;

    /* JADX INFO: renamed from: l */
    private TTSPlayerControl.InterfaceC4617f f25268l;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.i$a */
    public class a extends TTSPlayerControl.C4618g {
        public a(C5187i c5187i) {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMHighwayViewContrNew", "onTTSPlayStateListener,onPlayStart,rgRepeatBroadcastModel:" + C5128b.f24690i + ",,speechId:" + str);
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
                enumC7268i.m38122e("RGMMHighwayViewContrNew", "onTTSPlayStateListener,onPlayEnd,rgRepeatBroadcastModel:" + C5128b.f24690i + ",,speechId:" + str);
            }
            C6952w c6952w = C5128b.f24690i;
            if (c6952w == null || !c6952w.m36839a().equalsIgnoreCase(str)) {
                return;
            }
            C5128b.f24690i.m36840a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.i$b */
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
                C5128b.f24690i = new C6952w(C5187i.this.m24512X(), true);
            }
            if (C5128b.f24690i.m36841b()) {
                C5188j.m24523a(C5128b.f24690i);
            }
            return C5187i.this.m24511W() != null ? C5187i.this.m24511W().mo24498T() : super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (motionEvent == null) {
                return false;
            }
            if (C5187i.this.m24511W() != null) {
                if (motionEvent2.getY() - motionEvent.getRawY() > 30.0f) {
                    return C5187i.this.m24511W().mo24501e(1);
                }
                if (motionEvent2.getY() - motionEvent.getY() < -30.0f) {
                    return C5187i.this.m24511W().mo24501e(-1);
                }
            }
            return super.onFling(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return C5187i.this.m24511W() != null ? C5187i.this.m24511W().mo24498T() : super.onSingleTapConfirmed(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.i$c */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ GestureDetector f25270a;

        public c(C5187i c5187i, GestureDetector gestureDetector) {
            this.f25270a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            GestureDetector gestureDetector = this.f25270a;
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

    public C5187i(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25267k = false;
        this.f25268l = new a(this);
        m24514Z();
        m24513Y();
    }

    /* JADX INFO: renamed from: V */
    private void m24510V() {
        C6859c0 c6859c0 = this.f25266j;
        if (c6859c0 != null) {
            c6859c0.mo23851a();
            this.f25266j.mo23860b();
            this.f25266j = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public AbstractC7057b m24511W() {
        return C7050b.m37611s() ? this.f25265i : this.f25266j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public String m24512X() {
        return "repeat_broadcast";
    }

    /* JADX INFO: renamed from: Y */
    private void m24513Y() {
        m24520e0();
        m24519d0();
        TTSPlayerControl.addTTSPlayStateListener(this.f25268l);
        GestureDetector gestureDetector = new GestureDetector(this.f34375b.getContext(), new b());
        if (m24511W() != null && m24511W().mo24496R() != null) {
            m24511W().mo24496R().setOnTouchListener(new c(this, gestureDetector));
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMHighwayViewContrNew", "getxxxView() is null!!!");
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m24514Z() {
        if (this.f34375b == null) {
            return;
        }
        if (!C7050b.m37611s()) {
            this.f25266j = new C6859c0(this.f34374a, this.f34375b, this.f34376c);
            C6828x.m34987a().m35323m0();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMHighwayViewContrNew", "initViews: mSimpleModeHighwayView");
                return;
            }
            return;
        }
        m24510V();
        C6828x.m34987a().m35167H1();
        this.f25265i = new C5185g(this.f34374a, this.f34375b, this.f34376c);
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGMMHighwayViewContrNew", "initViews: mDefaultModeHighwayView");
        }
    }

    /* JADX INFO: renamed from: a0 */
    private C5185g m24516a0() {
        if (this.f25265i == null) {
            this.f25265i = new C5185g(this.f34374a, this.f34375b, this.f34376c);
        }
        return this.f25265i;
    }

    /* JADX INFO: renamed from: b0 */
    private C6859c0 m24518b0() {
        if (this.f25266j == null) {
            this.f25266j = new C6859c0(this.f34374a, this.f34375b, this.f34376c);
        }
        return this.f25266j;
    }

    /* JADX INFO: renamed from: d0 */
    private void m24519d0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMHighwayViewContrNew", "register,onTTSPlayStateListener:" + this.f25268l);
        }
        TTSPlayerControl.addTTSPlayStateListener(this.f25268l);
    }

    /* JADX INFO: renamed from: e0 */
    private void m24520e0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMHighwayViewContrNew", "unRegister,onTTSPlayStateListener:" + this.f25268l);
        }
        TTSPlayerControl.removeTTSPlayStateListener(this.f25268l);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5125d
    /* JADX INFO: renamed from: R */
    public int mo23736R() {
        AbstractC7057b abstractC7057bM24511W = m24511W();
        if (abstractC7057bM24511W != null) {
            return abstractC7057bM24511W.mo24497S();
        }
        return C7050b.m37611s() ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_default_top_guide_panel_total_min_height) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_height);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5125d
    /* JADX INFO: renamed from: S */
    public void mo23737S() {
        C6859c0 c6859c0 = this.f25266j;
        if (c6859c0 != null) {
            c6859c0.m35518U();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5125d
    /* JADX INFO: renamed from: T */
    public void mo23738T() {
        C6859c0 c6859c0 = this.f25266j;
        if (c6859c0 != null) {
            c6859c0.m35519V();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5125d
    /* JADX INFO: renamed from: U */
    public void mo23739U() {
        C6859c0 c6859c0 = this.f25266j;
        if (c6859c0 != null) {
            c6859c0.m35520W();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        C5185g c5185g = this.f25265i;
        if (c5185g != null) {
            c5185g.mo23860b();
            this.f25265i = null;
        }
        C6859c0 c6859c0 = this.f25266j;
        if (c6859c0 != null) {
            c6859c0.mo23860b();
            this.f25266j = null;
        }
        m24514Z();
        m24513Y();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
        AbstractC7057b abstractC7057bM24511W;
        if ((RouteGuideFSM.getInstance().getCurrentEvent() == null || !RouteGuideFSM.getInstance().getCurrentEvent().equals(RGFSMTable.FsmEvent.MSG_YAWING_START)) && (abstractC7057bM24511W = m24511W()) != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMHighwayViewContrNew", "updateData: " + abstractC7057bM24511W);
            }
            abstractC7057bM24511W.mo24431b(bundle);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5125d
    /* JADX INFO: renamed from: e */
    public void mo23741e(int i10) {
        C6859c0 c6859c0 = this.f25266j;
        if (c6859c0 != null) {
            c6859c0.m35522f(i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.module.newguide.interfaces.InterfaceC5130a
    /* JADX INFO: renamed from: f */
    public boolean mo23778f() {
        AbstractC7057b abstractC7057bM24511W = m24511W();
        if (abstractC7057bM24511W != null) {
            return abstractC7057bM24511W.mo23778f();
        }
        return false;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f25267k || C6828x.m34987a().m35366y0() || C6828x.m34987a().m35184N0()) {
            return false;
        }
        if (C7050b.m37611s()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMHighwayViewContrNew", "show: isDefaultGuidePanelMode");
            }
            m24510V();
            C6828x.m34987a().m35167H1();
            m24516a0().mo23955g();
        } else {
            C6828x.m34987a().m35323m0();
            C5185g c5185g = this.f25265i;
            if (c5185g != null) {
                c5185g.mo23851a();
            }
            m24518b0().mo23955g();
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMMHighwayViewContrNew", "show: obtainSimpleModeView");
            }
        }
        m24513Y();
        super.mo23955g();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        return m24511W().mo24433v();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        C5185g c5185g = this.f25265i;
        if (c5185g != null) {
            c5185g.mo23857a(z10);
        }
        C6859c0 c6859c0 = this.f25266j;
        if (c6859c0 != null) {
            c6859c0.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        C5185g c5185g = this.f25265i;
        if (c5185g != null) {
            c5185g.mo23851a();
        }
        C6859c0 c6859c0 = this.f25266j;
        if (c6859c0 != null) {
            c6859c0.mo23851a();
        }
        super.mo23851a();
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5125d
    /* JADX INFO: renamed from: b */
    public void mo23740b(String str) {
        AbstractC7057b abstractC7057bM24511W = m24511W();
        if (abstractC7057bM24511W != null) {
            abstractC7057bM24511W.mo24500b(str);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        m24520e0();
    }
}
