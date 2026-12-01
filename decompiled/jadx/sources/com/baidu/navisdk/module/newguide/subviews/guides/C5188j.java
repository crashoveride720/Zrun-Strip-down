package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.newguide.abs.AbstractC5126e;
import com.baidu.navisdk.module.newguide.controllers.C5128b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6857b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6952w;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5188j extends AbstractC5126e {

    /* JADX INFO: renamed from: l */
    private static boolean f25271l = false;

    /* JADX INFO: renamed from: i */
    private C5184f f25272i;

    /* JADX INFO: renamed from: j */
    private C6857b0 f25273j;

    /* JADX INFO: renamed from: k */
    private TTSPlayerControl.InterfaceC4617f f25274k;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.j$a */
    public class a extends TTSPlayerControl.C4618g {
        public a(C5188j c5188j) {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "onTTSPlayStateListener,onPlayStart,rgRepeatBroadcastModel:" + C5128b.f24690i + ",,speechId:" + str);
            }
            C6952w c6952w = C5128b.f24690i;
            if (c6952w != null && c6952w.m36839a().equalsIgnoreCase(str)) {
                C5128b.f24690i.m36840a(false);
            }
            if (TTSPlayerControl.CAR_LIMIT_VOICE_TAG.equals(str)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGSimpleGuideControlNew", "CarLimitVoice-, onPlayStart(), speechId=" + str);
                }
                JNIGuidanceControl.getInstance().setVoicePlayResult(true, 1);
            }
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "onTTSPlayStateListener,onPlayEnd,rgRepeatBroadcastModel:" + C5128b.f24690i + ",,speechId:" + str);
            }
            C6952w c6952w = C5128b.f24690i;
            if (c6952w == null || !c6952w.m36839a().equalsIgnoreCase(str)) {
                return;
            }
            C5128b.f24690i.m36840a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.j$b */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "gestureDetector,onDoubleTap,rgRepeatBroadcastModel:" + C5128b.f24690i);
            }
            if (C5128b.f24690i == null) {
                C5128b.f24690i = new C6952w(C5188j.this.m24524a0(), true);
            }
            if (C5128b.f24690i.m36841b()) {
                C5188j.m24523a(C5128b.f24690i);
            }
            return super.onDoubleTap(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.j$c */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ GestureDetector f25276a;

        public c(C5188j c5188j, GestureDetector gestureDetector) {
            this.f25276a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            GestureDetector gestureDetector = this.f25276a;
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

    public C5188j(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25274k = new a(this);
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo20010j0();
        }
        m24530e0();
        m24529e(f25271l);
    }

    /* JADX INFO: renamed from: Z */
    private AbstractC7056a m24521Z() {
        return C7050b.m37611s() ? this.f25272i : this.f25273j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public String m24524a0() {
        return "repeat_broadcast";
    }

    /* JADX INFO: renamed from: b0 */
    private void m24525b0() {
        C5184f c5184f = this.f25272i;
        if (c5184f != null) {
            c5184f.mo23851a();
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m24526c(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSimpleGuideControlNew", "repeatPlayGuideContentInner,speechIdStr:" + str);
        }
        if (C7255b0.m38005s()) {
            return -999;
        }
        if (C6851a.m35113X1().m35172J0()) {
            return -998;
        }
        String nearestGPVoice = JNIGuidanceControl.getInstance().getNearestGPVoice();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSimpleGuideControlNew", "repeatPlayGuideContentInner,s:" + nearestGPVoice);
        }
        if (TextUtils.isEmpty(nearestGPVoice)) {
            return -997;
        }
        return TTSPlayerControl.playTTS(nearestGPVoice, 1, str);
    }

    /* JADX INFO: renamed from: d */
    private void m24527d(boolean z10) {
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.mo23851a();
            if (z10) {
                this.f25273j.mo23860b();
                this.f25273j = null;
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    private void m24528d0() {
        m24534i0();
        m24533h0();
        GestureDetector gestureDetector = new GestureDetector(this.f34375b.getContext(), new b());
        if (m24521Z() != null && m24521Z().mo24425R() != null) {
            m24521Z().mo24425R().setOnTouchListener(new c(this, gestureDetector));
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", "getxxxView() is null!!!");
        }
    }

    /* JADX INFO: renamed from: e */
    private void m24529e(boolean z10) {
        f25271l = z10;
        if (z10) {
            mo23851a();
            C6857b0 c6857b0 = this.f25273j;
            if (c6857b0 != null) {
                c6857b0.m35504f(0);
                this.f25273j.m35503e(true);
            }
            C5184f c5184f = this.f25272i;
            if (c5184f != null) {
                c5184f.m24484e(true);
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m24530e0() {
        if (this.f34375b == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "RGMMSimpleGuideController mRootViewGroup == null!!!");
                return;
            }
            return;
        }
        boolean zM37611s = C7050b.m37611s();
        Context context = this.f34374a;
        if (!zM37611s) {
            this.f25273j = new C6857b0(context, this.f34375b, this.f34376c);
            C6828x.m34987a().m35323m0();
        } else {
            this.f25272i = new C5184f(context, this.f34375b, this.f34376c);
            C6828x.m34987a().m35167H1();
            m24527d(true);
        }
    }

    /* JADX INFO: renamed from: f0 */
    private C5184f m24531f0() {
        if (this.f25272i == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "obtainDefaultModeView - mDefaultModeGuideView == null");
            }
            this.f25272i = new C5184f(this.f34374a, this.f34375b, this.f34376c);
        }
        return this.f25272i;
    }

    /* JADX INFO: renamed from: g0 */
    private C6857b0 m24532g0() {
        if (this.f25273j == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "obtainSimpleModeView - mSimpleModeGuideView == null");
            }
            this.f25273j = new C6857b0(this.f34374a, this.f34375b, this.f34376c);
        }
        return this.f25273j;
    }

    /* JADX INFO: renamed from: h0 */
    private void m24533h0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", "register,onTTSPlayStateListener:" + this.f25274k);
        }
        TTSPlayerControl.addTTSPlayStateListener(this.f25274k);
    }

    /* JADX INFO: renamed from: i0 */
    private void m24534i0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", "unRegister,onTTSPlayStateListener:" + this.f25274k);
        }
        TTSPlayerControl.removeTTSPlayStateListener(this.f25274k);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: R */
    public int mo23742R() {
        AbstractC7056a abstractC7056aM24521Z = m24521Z();
        if (abstractC7056aM24521Z != null) {
            return abstractC7056aM24521Z.mo24426S();
        }
        return C7050b.m37611s() ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_default_top_guide_panel_total_min_height) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_height);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: S */
    public void mo23743S() {
        m24527d(false);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: T */
    public void mo23744T() {
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.m35495Y();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: U */
    public void mo23745U() {
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.m35496Z();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: V */
    public void mo23746V() {
        AbstractC7056a abstractC7056aM24521Z = m24521Z();
        if (abstractC7056aM24521Z != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "onRPWatting->");
            }
            abstractC7056aM24521Z.mo24427T();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: W */
    public void mo23747W() {
        C6857b0 c6857b0;
        if (f25271l || (c6857b0 = this.f25273j) == null) {
            return;
        }
        c6857b0.m35499a0();
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: X */
    public void mo23748X() {
        AbstractC7056a abstractC7056aM24521Z;
        if (f25271l || (abstractC7056aM24521Z = m24521Z()) == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", abstractC7056aM24521Z.getClass().getSimpleName().concat(" - showSuitableView"));
        }
        abstractC7056aM24521Z.mo24428U();
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: Y */
    public void mo23749Y() {
        AbstractC7056a abstractC7056aM24521Z;
        if (f25271l || (abstractC7056aM24521Z = m24521Z()) == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", abstractC7056aM24521Z.getClass().getSimpleName().concat(" - updateDataByLastest"));
        }
        abstractC7056aM24521Z.mo24429V();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        C5184f c5184f = this.f25272i;
        if (c5184f != null) {
            c5184f.mo23857a(z10);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "mDefaultModeGuideView.updateStyle = " + z10);
            }
        }
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.mo23857a(z10);
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGSimpleGuideControlNew", "RGMMSimpleGuideController.updateStyle = " + z10);
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("RGMMSimpleGuideController updateData b = ");
            sb2.append(bundle == null ? "null" : bundle.toString());
            enumC7268i.m38122e("RGSimpleGuideControlNew", sb2.toString());
        }
        AbstractC7056a abstractC7056aM24521Z = m24521Z();
        if (abstractC7056aM24521Z != null) {
            abstractC7056aM24521Z.mo24431b(bundle);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: f */
    public void mo23753f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", "随后-setSimpleModeNextTurnVisible - visibility = " + i10);
        }
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.m35504f(i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", "show()");
        }
        if (f25271l || C6828x.m34987a().m35366y0() || C6828x.m34987a().m35184N0()) {
            return false;
        }
        super.mo23955g();
        if (C6813d.m34556K().m34633l()) {
            C6828x.m34987a().m35323m0();
            m24532g0().mo23955g();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "SimpleModeView show()");
            }
        } else if (C7050b.m37611s()) {
            m24527d(true);
            m24531f0().mo23955g();
            C6828x.m34987a().m35167H1();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "DefaultModeView show()");
            }
        } else {
            C6828x.m34987a().m35323m0();
            m24525b0();
            m24532g0().mo23955g();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideControlNew", "SimpleModeView show()");
            }
        }
        m24528d0();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        return m24521Z() == null ? new GuidePanelMessage() : m24521Z().mo24433v();
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: e */
    public void mo23752e(int i10) {
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.m35502e(i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.module.newguide.interfaces.InterfaceC5130a
    /* JADX INFO: renamed from: f */
    public boolean mo23778f() {
        AbstractC7056a abstractC7056aM24521Z = m24521Z();
        if (abstractC7056aM24521Z != null) {
            return abstractC7056aM24521Z.mo23778f();
        }
        return false;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m24534i0();
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.mo23860b();
        }
        C5184f c5184f = this.f25272i;
        if (c5184f != null) {
            c5184f.mo23860b();
        }
        this.f25272i = null;
        this.f25273j = null;
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: b */
    public void mo23751b(String str) {
        AbstractC7056a abstractC7056aM24521Z;
        if (f25271l || (abstractC7056aM24521Z = m24521Z()) == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", abstractC7056aM24521Z.getClass().getSimpleName().concat(" - showYawingProgressView"));
        }
        abstractC7056aM24521Z.mo24432b(str);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: b */
    public void mo23750b(Drawable drawable) {
        C6857b0 c6857b0;
        if (f25271l || (c6857b0 = this.f25273j) == null) {
            return;
        }
        c6857b0.m35497a(drawable);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        C5184f c5184f = this.f25272i;
        if (c5184f != null) {
            c5184f.mo23860b();
            this.f25272i = null;
        }
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.mo23860b();
            this.f25273j = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", "RGMMSimpleGuideController - hide()");
        }
        m24525b0();
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.mo23851a();
        }
        super.mo23851a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo24535a(InterfaceC7030a interfaceC7030a) {
        super.mo24535a(interfaceC7030a);
        C5184f c5184f = this.f25272i;
        if (c5184f != null) {
            c5184f.mo24535a(interfaceC7030a);
        }
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            c6857b0.mo24535a(interfaceC7030a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m24523a(C6952w c6952w) {
        if (c6952w == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGSimpleGuideControlNew", "repeatPlayGuideContent,invalid arguments");
            }
        } else {
            int iM24526c = m24526c(c6952w.m36839a());
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGSimpleGuideControlNew", "repeatPlayGuideContent---end,ret:" + iM24526c);
            }
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5126e
    /* JADX INFO: renamed from: g */
    public void mo23754g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideControlNew", "随后-setSimpleModeNextTurnVisibleWithAnim - visibility = " + i10);
        }
        C6857b0 c6857b0 = this.f25273j;
        if (c6857b0 != null) {
            if (i10 == 0) {
                c6857b0.m35500b0();
            } else {
                c6857b0.m35501d0();
            }
        }
    }
}
