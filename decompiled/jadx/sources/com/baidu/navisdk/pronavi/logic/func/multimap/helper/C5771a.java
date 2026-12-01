package com.baidu.navisdk.pronavi.logic.func.multimap.helper;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.animation.DecelerateInterpolator;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGStateCar3D;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGStateNorth2D;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5769a;
import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5770b;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5778a;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5779b;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5781d;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5782e;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20221e0;
import p739xn.C20232n;
import to.C18912h;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.helper.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5771a implements InterfaceC5773c {

    /* JADX INFO: renamed from: a */
    private MapStatus.WinRound f27723a;

    /* JADX INFO: renamed from: b */
    private boolean f27724b;

    /* JADX INFO: renamed from: c */
    private int f27725c;

    /* JADX INFO: renamed from: d */
    private int f27726d;

    /* JADX INFO: renamed from: e */
    private final MapStatus.WinRound f27727e;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.helper.a$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27728a;

        static {
            int[] iArr = new int[EnumC5770b.values().length];
            iArr[EnumC5770b.D3.ordinal()] = 1;
            iArr[EnumC5770b.SPLIT.ordinal()] = 2;
            f27728a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.helper.a$c */
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f27730b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f27731c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C5779b f27732d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C5779b f27733e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ boolean f27734f;

        public c(int i10, boolean z10, C5779b c5779b, C5779b c5779b2, boolean z11) {
            this.f27730b = i10;
            this.f27731c = z10;
            this.f27732d = c5779b;
            this.f27733e = c5779b2;
            this.f27734f = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            super.onAnimationEnd(animator);
            C5771a.this.m28135a(this.f27731c ? this.f27733e.m28205d() : 0, this.f27734f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            animator.getClass();
            super.onAnimationStart(animator);
            C5771a.this.m28148a(this.f27730b, this.f27731c, this.f27732d);
        }
    }

    static {
        new a(null);
    }

    public C5771a(C5758a c5758a) {
        c5758a.getClass();
        C6378a c6378a = C6378a.f29433a;
        this.f27725c = c6378a.m31095b();
        this.f27726d = c6378a.m31089a();
        this.f27727e = new MapStatus.WinRound();
        m28132a();
    }

    /* JADX INFO: renamed from: a */
    private final void m28137a(EnumC5770b enumC5770b, boolean z10, C5779b c5779b) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("BaseMapHelper", "setWindowRound --> mapState =  " + enumC5770b + ", isPortrait = " + z10 + ", container = " + c5779b);
        }
        MapController mapControllerM15517a = C3584a.m15515h().m15517a();
        C20221e0 c20221e0 = null;
        MapStatus mapStatus = mapControllerM15517a != null ? mapControllerM15517a.getMapStatus() : null;
        if (mapStatus != null) {
            MapStatus.WinRound winRound = mapStatus.winRound;
            if (z10) {
                winRound.left = 0;
                winRound.top = 0;
                if (enumC5770b == EnumC5770b.SPLIT) {
                    if (c5779b != null) {
                        winRound.bottom = this.f27726d - c5779b.m28205d();
                        c20221e0 = C20221e0.f100007a;
                    }
                    if (c20221e0 == null) {
                        mapStatus.winRound.bottom = this.f27726d;
                    }
                    mapStatus.winRound.right = this.f27725c;
                } else {
                    winRound.right = this.f27725c;
                    winRound.bottom = this.f27726d;
                }
            } else {
                winRound.left = 0;
                winRound.top = 0;
                winRound.bottom = this.f27725c;
                winRound.right = this.f27726d;
            }
            if (enumC7268i.m38117c()) {
                m28139a(mapStatus.winRound, "setWindowRound");
            }
            mapControllerM15517a.setMapStatusWithAnimation(mapStatus, 4, 0);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m28143c(boolean z10) {
        MapStatus mapStatus;
        MapStatus.WinRound winRound = this.f27723a;
        if (winRound != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BaseMapHelper", "resetWinRoundQuitNavi: " + z10);
                m28139a(winRound, "resetWinRoundQuitNavi original:");
            }
            MapController mapControllerM15517a = C3584a.m15515h().m15517a();
            if (mapControllerM15517a != null && (mapStatus = mapControllerM15517a.getMapStatus()) != null) {
                if (enumC7268i.m38120d()) {
                    m28139a(mapStatus.winRound, "resetWinRoundQuitNavi current:");
                }
                C6378a c6378a = C6378a.f29433a;
                int iM31089a = c6378a.m31089a();
                int iM31095b = c6378a.m31095b();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BaseMapHelper", "screen: " + iM31095b + ':' + iM31089a);
                }
                MapStatus.WinRound winRound2 = mapStatus.winRound;
                if (z10) {
                    if (winRound2.bottom < iM31089a) {
                        if (this.f27724b) {
                            winRound2.bottom = winRound.bottom;
                            winRound2.right = winRound.right;
                        } else {
                            winRound2.bottom = winRound.right;
                            winRound2.right = winRound.bottom;
                        }
                        winRound2.right = C18912h.m91892d(winRound2.right, iM31095b);
                        MapStatus.WinRound winRound3 = mapStatus.winRound;
                        winRound3.bottom = C18912h.m91892d(winRound3.bottom, iM31089a);
                        if (enumC7268i.m38120d()) {
                            m28139a(mapStatus.winRound, "portrait resetWinRoundQuitNavi");
                        }
                    }
                } else if (winRound2.right < iM31089a) {
                    if (this.f27724b) {
                        winRound2.right = winRound.bottom;
                        winRound2.bottom = winRound.right;
                    } else {
                        winRound2.right = winRound.right;
                        winRound2.bottom = winRound.bottom;
                    }
                    winRound2.right = C18912h.m91892d(winRound2.right, iM31089a);
                    MapStatus.WinRound winRound4 = mapStatus.winRound;
                    winRound4.bottom = C18912h.m91892d(winRound4.bottom, iM31095b);
                    if (enumC7268i.m38120d()) {
                        m28139a(mapStatus.winRound, "land resetWinRoundQuitNavi");
                    }
                }
                mapControllerM15517a.setMapStatus(mapStatus);
                if (enumC7268i.m38120d()) {
                    m28139a(mapStatus.winRound, "resetWinRoundQuitNavi set later:");
                }
            }
        }
        this.f27723a = null;
    }

    /* JADX INFO: renamed from: b */
    public void m28152b(C5782e c5782e) {
        C5778a c5778aM28210a;
        c5782e.getClass();
        InterfaceC5773c.a.m28188b(this, c5782e);
        m28132a();
        C6821q.m34723c().m34730b();
        m28141b(c5782e.m28214e() == 1);
        int iM28214e = c5782e.m28214e();
        C5781d c5781dM28212c = c5782e.m28212c();
        m28134a(2, iM28214e, c5781dM28212c != null ? c5781dM28212c.m28209a() : null);
        if (!c5782e.m28213d() || (c5778aM28210a = c5782e.m28210a()) == null || c5778aM28210a.m28201c() < 0) {
            m28136a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), true);
            m28133a(0, 2);
        } else {
            Animator animatorM28131a = m28131a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), c5778aM28210a, true);
            if (animatorM28131a != null) {
                c5778aM28210a.m28199a().add(animatorM28131a);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m28154d(C5782e c5782e) {
        C5778a c5778aM28210a;
        c5782e.getClass();
        InterfaceC5773c.a.m28190d(this, c5782e);
        m28132a();
        C6821q.m34723c().m34730b();
        m28141b(c5782e.m28214e() == 1);
        int iM28214e = c5782e.m28214e();
        C5781d c5781dM28212c = c5782e.m28212c();
        m28134a(2, iM28214e, c5781dM28212c != null ? c5781dM28212c.m28209a() : null);
        if (!c5782e.m28213d() || (c5778aM28210a = c5782e.m28210a()) == null || c5778aM28210a.m28201c() < 0) {
            m28136a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), true);
            m28133a(3, 2);
        } else {
            Animator animatorM28131a = m28131a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), c5778aM28210a, true);
            if (animatorM28131a != null) {
                c5778aM28210a.m28199a().add(animatorM28131a);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m28155e(C5782e c5782e) {
        C5778a c5778aM28210a;
        c5782e.getClass();
        InterfaceC5773c.a.m28191e(this, c5782e);
        m28132a();
        C6821q.m34723c().m34730b();
        m28134a(0, c5782e.m28214e(), (Bundle) null);
        if (!c5782e.m28213d() || (c5778aM28210a = c5782e.m28210a()) == null || c5778aM28210a.m28201c() < 0) {
            m28136a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), false);
            m28133a(2, 0);
        } else {
            Animator animatorM28131a = m28131a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), c5778aM28210a, false);
            if (animatorM28131a != null) {
                c5778aM28210a.m28199a().add(animatorM28131a);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m28156f(C5782e c5782e) {
        C5778a c5778aM28210a;
        c5782e.getClass();
        InterfaceC5773c.a.m28192f(this, c5782e);
        m28132a();
        C6821q.m34723c().m34730b();
        int iM28214e = c5782e.m28214e();
        C5781d c5781dM28212c = c5782e.m28212c();
        m28134a(3, iM28214e, c5781dM28212c != null ? c5781dM28212c.m28209a() : null);
        if (!c5782e.m28213d() || (c5778aM28210a = c5782e.m28210a()) == null || c5778aM28210a.m28201c() < 0) {
            m28136a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), false);
            m28133a(2, 3);
        } else {
            Animator animatorM28131a = m28131a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), c5778aM28210a, false);
            if (animatorM28131a != null) {
                c5778aM28210a.m28199a().add(animatorM28131a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.helper.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m28141b(boolean z10) {
        if (this.f27723a == null) {
            MapController mapControllerM15517a = C3584a.m15515h().m15517a();
            MapStatus mapStatus = mapControllerM15517a != null ? mapControllerM15517a.getMapStatus() : null;
            if (mapStatus != null) {
                MapStatus.WinRound winRound = new MapStatus.WinRound();
                MapStatus.WinRound winRound2 = mapStatus.winRound;
                winRound.bottom = winRound2.bottom;
                winRound.top = winRound2.top;
                winRound.left = winRound2.left;
                winRound.right = winRound2.right;
                this.f27723a = winRound;
                this.f27724b = z10;
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    m28139a(this.f27723a, "initOriginalWinRound");
                    enumC7268i.m38122e("BaseMapHelper", "initOriginalWinRound " + z10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28151a(boolean z10) {
        InterfaceC5773c.a.m28186a(this, z10);
    }

    /* JADX INFO: renamed from: a */
    private final void m28132a() {
        C6378a c6378a = C6378a.f29433a;
        this.f27725c = c6378a.m31095b();
        this.f27726d = c6378a.m31089a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BaseMapHelper", "initScreenSize: " + this.f27725c + ':' + this.f27726d);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28144a(int i10) {
        InterfaceC5773c.a.m28181a(this, i10);
        m28143c(i10 == 1);
    }

    /* JADX INFO: renamed from: a */
    public void m28150a(C5782e c5782e) {
        c5782e.getClass();
        InterfaceC5773c.a.m28185a(this, c5782e);
        m28132a();
        m28141b(c5782e.m28214e() == 1);
        int iM28214e = c5782e.m28214e();
        C5781d c5781dM28212c = c5782e.m28212c();
        m28134a(3, iM28214e, c5781dM28212c != null ? c5781dM28212c.m28209a() : null);
        m28133a(0, 3);
    }

    /* JADX INFO: renamed from: a */
    private final void m28133a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BaseMapHelper", "stateSwitch: " + i10 + " -> " + i11);
        }
        ViewOnKeyListenerC7547l mapController = BNMapController.getInstance().getMapController();
        if (mapController != null) {
            mapController.m40127j(i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28147a(int i10, EnumC5770b enumC5770b, C5779b c5779b, Bundle bundle) {
        enumC5770b.getClass();
        InterfaceC5773c.a.m28184a(this, i10, enumC5770b, c5779b, bundle);
        m28132a();
        m28137a(enumC5770b, i10 != 2, c5779b);
    }

    /* JADX INFO: renamed from: a */
    public void m28146a(int i10, EnumC5770b enumC5770b, C5779b c5779b) {
        enumC5770b.getClass();
        InterfaceC5773c.a.m28183a(this, i10, enumC5770b, c5779b);
        m28132a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BaseMapHelper", "sizeChanged --> " + this.f27725c + ':' + this.f27726d + ", mapState = " + enumC5770b + '}');
        }
        if (enumC5770b != EnumC5770b.D2) {
            m28137a(enumC5770b, i10 != 2, c5779b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28145a(int i10, Bundle bundle) {
        m28141b(i10 == 1);
        m28134a(1, i10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m28149a(EnumC5770b enumC5770b, EnumC5769a enumC5769a, int i10, Bundle bundle) {
        enumC5769a.getClass();
        if (enumC5769a != EnumC5769a.LANE) {
            return;
        }
        int i11 = enumC5770b == null ? -1 : b.f27728a[enumC5770b.ordinal()];
        if (i11 == 1) {
            m28134a(3, i10, bundle);
        } else if (i11 != 2) {
            m28134a(0, i10, bundle);
        } else {
            m28134a(2, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28134a(int i10, int i11, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BaseMapHelper", "notifyMapDataUpdate --> toState = " + i10 + ", orientation = " + i11 + ", data = " + bundle);
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.containsKey("screenState")) {
            bundle.putInt("screenState", i10);
        }
        bundle.putInt("orientation", i11 == 2 ? 1 : 0);
        boolean hDDataToMap = BNMapController.getInstance().setHDDataToMap(bundle);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BaseMapHelper", "notifyMapDataUpdate --> result = " + hDDataToMap);
        }
    }

    /* JADX INFO: renamed from: a */
    private final Animator m28131a(EnumC5770b enumC5770b, int i10, C5779b c5779b, C5778a c5778a, boolean z10) {
        ValueAnimator valueAnimatorOfInt;
        if (c5779b == null) {
            return null;
        }
        final boolean z11 = i10 != 2;
        if (z10) {
            valueAnimatorOfInt = ValueAnimator.ofInt(0, c5779b.m28205d());
        } else {
            valueAnimatorOfInt = ValueAnimator.ofInt(c5779b.m28205d(), 0);
        }
        valueAnimatorOfInt.setDuration(c5778a.m28201c());
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.pronavi.logic.func.multimap.helper.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5771a.m28140a(z11, this, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new c(i10, z10, c5779b, c5779b, z11));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28140a(boolean z10, C5771a c5771a, ValueAnimator valueAnimator) {
        c5771a.getClass();
        valueAnimator.getClass();
        if (z10) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                c5771a.m28135a(((Integer) animatedValue).intValue(), z10);
            } else {
                C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28136a(EnumC5770b enumC5770b, int i10, C5779b c5779b, boolean z10) {
        m28148a(i10, z10, c5779b);
        m28137a(enumC5770b, i10 != 2, c5779b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28135a(int i10, boolean z10) {
        MapStatus mapStatus;
        MapStatus.WinRound winRound;
        MapController mapControllerM15517a = C3584a.m15515h().m15517a();
        if (mapControllerM15517a == null || (winRound = (mapStatus = mapControllerM15517a.getMapStatus()).winRound) == null) {
            return;
        }
        MapStatus.WinRound winRound2 = this.f27727e;
        winRound2.bottom = winRound.bottom;
        winRound2.top = winRound.top;
        winRound2.left = winRound.left;
        winRound2.right = winRound.right;
        winRound.left = 0;
        winRound.top = 0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BaseMapHelper", "changeBaseMapWinRound --> value = " + i10);
        }
        int i11 = this.f27725c;
        if (z10) {
            winRound.right = i11;
            winRound.bottom = this.f27726d - i10;
        } else {
            winRound.bottom = i11;
            winRound.right = this.f27726d;
        }
        if (C15526s.m79938b(this.f27727e, winRound)) {
            return;
        }
        m28139a(mapStatus.winRound, "changeBaseMapWinRound");
        mapControllerM15517a.setMapStatusWithAnimation(mapStatus, 4, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m28148a(int i10, boolean z10, C5779b c5779b) {
        C20232n<Integer, Integer> xYOffset;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BaseMapHelper", "onAnimatorStartBaseMapOffsetXY --> orientation = " + i10 + ", from2DOr3DToSplit = " + z10);
        }
        if (C6784b.m34169g0().m34247x() == 1) {
            xYOffset = RGStateCar3D.getXYOffset();
        } else {
            xYOffset = RGStateNorth2D.getXYOffset(false);
        }
        if (xYOffset != null) {
            BNMapController.getInstance().setCarLogoOffsetXY(xYOffset.m95608c().intValue(), xYOffset.m95609d().intValue(), true);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28139a(MapStatus.WinRound winRound, String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(", winRound{");
            sb2.append(winRound != null ? Integer.valueOf(winRound.left) : null);
            sb2.append(',');
            sb2.append(winRound != null ? Integer.valueOf(winRound.top) : null);
            sb2.append(',');
            sb2.append(winRound != null ? Integer.valueOf(winRound.right) : null);
            sb2.append(',');
            sb2.append(winRound != null ? Integer.valueOf(winRound.bottom) : null);
            sb2.append('}');
            enumC7268i.m38122e("BaseMapHelper", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m28153c(C5782e c5782e) {
        c5782e.getClass();
        InterfaceC5773c.a.m28189c(this, c5782e);
        m28132a();
        m28141b(c5782e.m28214e() == 1);
        m28134a(0, c5782e.m28214e(), (Bundle) null);
        m28133a(3, 0);
    }
}
