package com.baidu.navisdk.p159ui.routeguide.mapmode;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4771s;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.business.C5004b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.newguide.abs.AbstractC5122a;
import com.baidu.navisdk.module.newguide.abs.AbstractC5123b;
import com.baidu.navisdk.module.newguide.abs.AbstractC5124c;
import com.baidu.navisdk.module.newguide.abs.AbstractC5125d;
import com.baidu.navisdk.module.newguide.abs.AbstractC5126e;
import com.baidu.navisdk.module.pronavi.InterfaceC5235c;
import com.baidu.navisdk.module.pronavi.InterfaceC5237d;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.module.viewbound.C5378a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.control.C6852a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6897k;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6901o;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6907q;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6930c;
import com.baidu.navisdk.p159ui.routeguide.model.C6934e;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6940k;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.model.C6948s;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7007b;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7051c;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.RGRootViewFrameLayout;
import com.baidu.navisdk.pageframe.store.data.C5404c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame;
import com.baidu.navisdk.pronavi.data.C5444f;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.p138vm.C5490b;
import com.baidu.navisdk.pronavi.data.p138vm.C5528h;
import com.baidu.navisdk.pronavi.data.p138vm.C5531i;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.jmode.p144ui.notification.C5735a;
import com.baidu.navisdk.pronavi.jmode.p144ui.notification.C5737c;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6221d;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6222e;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.ugc.dialog.C6473g;
import com.baidu.navisdk.ugc.dialog.DialogC6474h;
import com.baidu.navisdk.util.common.C7258d;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.C7298x;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.jar.style.BNInflaterFactory;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.statistic.C7405r;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.base.MsgField;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6851a {

    /* JADX INFO: renamed from: J */
    private static final Object f32541J = new Object();

    /* JADX INFO: renamed from: K */
    private static volatile C6851a f32542K;

    /* JADX INFO: renamed from: A */
    public boolean f32543A;

    /* JADX INFO: renamed from: B */
    public boolean f32544B;

    /* JADX INFO: renamed from: C */
    private AbstractC5122a f32545C;

    /* JADX INFO: renamed from: D */
    private boolean f32546D;

    /* JADX INFO: renamed from: E */
    private C5978b f32547E;

    /* JADX INFO: renamed from: F */
    final AbstractC7421f<String, String> f32548F;

    /* JADX INFO: renamed from: G */
    private o f32549G;

    /* JADX INFO: renamed from: H */
    private boolean f32550H;

    /* JADX INFO: renamed from: I */
    private final View.OnLayoutChangeListener f32551I;

    /* JADX INFO: renamed from: a */
    private Activity f32552a;

    /* JADX INFO: renamed from: f */
    private View f32557f;

    /* JADX INFO: renamed from: g */
    private int f32558g;

    /* JADX INFO: renamed from: h */
    private ViewGroup f32559h;

    /* JADX INFO: renamed from: i */
    private View f32560i;

    /* JADX INFO: renamed from: j */
    private int f32561j;

    /* JADX INFO: renamed from: k */
    private ViewGroup f32562k;

    /* JADX INFO: renamed from: l */
    private View f32563l;

    /* JADX INFO: renamed from: m */
    private int f32564m;

    /* JADX INFO: renamed from: o */
    private AbstractC5124c f32566o;

    /* JADX INFO: renamed from: p */
    private InterfaceC7030a f32567p;

    /* JADX INFO: renamed from: q */
    private C7258d f32568q;

    /* JADX INFO: renamed from: r */
    private AbstractC5126e f32569r;

    /* JADX INFO: renamed from: s */
    private InterfaceC6142b f32570s;

    /* JADX INFO: renamed from: t */
    private AbstractC5125d f32571t;

    /* JADX INFO: renamed from: u */
    private C6897k f32572u;

    /* JADX INFO: renamed from: v */
    private AbstractC5123b f32573v;

    /* JADX INFO: renamed from: w */
    private InterfaceC6853a f32574w;

    /* JADX INFO: renamed from: x */
    private View f32575x;

    /* JADX INFO: renamed from: y */
    private InterfaceC5237d f32576y;

    /* JADX INFO: renamed from: z */
    private boolean f32577z;

    /* JADX INFO: renamed from: b */
    private ViewGroup f32553b = null;

    /* JADX INFO: renamed from: c */
    private FrameLayout f32554c = null;

    /* JADX INFO: renamed from: d */
    private RGRootViewFrameLayout f32555d = null;

    /* JADX INFO: renamed from: e */
    private int f32556e = 1;

    /* JADX INFO: renamed from: n */
    private final ArrayList<n> f32565n = new ArrayList<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$a */
    public class a implements InterfaceC5235c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f32578a;

        public a(C6851a c6851a, C5978b c5978b) {
            this.f32578a = c5978b;
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5235c
        /* JADX INFO: renamed from: a */
        public void mo24813a() {
            this.f32578a.m20786j().m19141e("RGNewQuitNaviComponent").m19123a(7005).m19132b("need_reset_time_out", Boolean.TRUE).m19126a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$b */
    public class b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C6851a.this.m35216Z0();
            }
        }

        public b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (view == C6851a.this.f32553b && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
                return;
            }
            if (C6851a.this.m35128c2() && !C6784b.m34170h0()) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RouteGuide", "mLayoutSizeChangeLis onLayoutChange: is not NaviBegin");
                    return;
                }
                return;
            }
            int i18 = i12 - i10;
            int i19 = i13 - i11;
            int iMax = Math.max(i18, i19);
            int iMin = Math.min(i18, i19);
            C6378a c6378a = C6378a.f29433a;
            if (c6378a.m31094a(iMin, iMax)) {
                ScreenUtil.getInstance().setNavibarShown(C6851a.this.f32556e != 2 ? c6378a.m31097c() - iMax != 0 : !(c6378a.m31097c() - iMax == 0 || c6378a.m31097c() - iMax == ScreenUtil.getInstance().getStatusBarHeight(C6851a.this.f32552a)));
                C4751a.m21395a().m21403a(new C4771s(0));
                C6851a.this.f32553b.post(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f32581a;

        public c(View view) {
            this.f32581a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ViewGroup.MarginLayoutParams) this.f32581a.getLayoutParams()).bottomMargin = C5121a.m23683e().m23684a() + ((C6851a.this.f32559h == null || C6851a.this.f32559h.getVisibility() != 0) ? C6851a.this.f32561j : C6851a.this.f32561j + C6851a.this.f32558g);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$d */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f32583a;

        static {
            int[] iArr = new int[o.values().length];
            f32583a = iArr;
            try {
                iArr[o.FuzzyGuide.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32583a[o.Highway.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32583a[o.SimpleGuide.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32583a[o.ExitMainRoadGuide.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ViewGroup.MarginLayoutParams) C6851a.this.f32559h.getLayoutParams()).bottomMargin = (C6851a.this.f32561j - C7080b.m37804d(C4662R.dimen.navi_dimens_5dp)) + C7080b.m37804d(C4662R.dimen.nsdk_rg_new_control_panel_bottom_margin);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$f */
    public class f extends AbstractC7421f<String, String> {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C6851a.this.m35111V1();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$g */
    public class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f32586a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f32587b;

        public g(C6851a c6851a, View view, int i10) {
            this.f32586a = view;
            this.f32587b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ViewGroup.MarginLayoutParams) this.f32586a.getLayoutParams()).bottomMargin += this.f32587b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$h */
    public class h extends C6920u.l {
        public h() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C6929b0.f33533A = false;
            C6851a.this.m35142u(true);
            BNRouteGuider.getInstance().cancelOffline2OnlineRoute();
            if (BNRoutePlaner.getInstance().m20332B()) {
                C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_offline_to_online_failure), false);
            }
            C7411b.m39083r().m39087a("3.6.3.1", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            Context contextM20959a = C4665a.m20958c().m20959a();
            if (C7086h.m37839a() || contextM20959a == null) {
                return;
            }
            C7411b.m39083r().m39087a("3.6.3.1", null, "1", null);
            C6929b0.f33533A = false;
            C6851a.this.m35142u(true);
            BNRouteGuider.getInstance().cancelOffline2OnlineRoute();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$i */
    public class i implements AbstractC6919t.d {
        public i() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
        public void onDismiss() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", "showOfflineToOnlineView --> onDismiss!!!");
                LogUtil.m37974e("RouteGuide", "showOfflineToOnlineView --> isOfflineToOnlineViewExist = " + C6823s.m34780f0().m34930m(110));
            }
            if (C6823s.m34780f0().m34930m(110)) {
                return;
            }
            C6851a.this.m35142u(true);
            C6929b0.f33533A = false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$j */
    public class j extends C6920u.l {
        public j(C6851a c6851a) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            LogUtil.m37974e("RouteGuide", "showFirstYawingFailedView-> onCancelBtnClick");
            C7411b.m39083r().m39087a("3.6.3.2", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            LogUtil.m37974e("RouteGuide", "showFirstYawingFailedView --> click confirm btn");
            C7411b.m39083r().m39087a("3.6.3.2", null, "1", null);
            C7411b.m39083r().m39087a("3.6.4.1", "1", null, null);
            BNRouteGuider.getInstance().refreshRoute(3);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$k */
    public class k implements InterfaceC5235c {
        public k(C6851a c6851a) {
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5235c
        /* JADX INFO: renamed from: a */
        public void mo24813a() {
            C6741d.m33915k().m33933i();
            BNRoutePlaner.getInstance().m20363o();
            C6784b.m34169g0().m34229f().m37351b(C6784b.m34169g0().m34229f().m37348a());
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("RouteGuide", "onQuitClick: " + C6929b0.f33537E);
            }
            C6741d.m33915k().m33924b(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$l */
    public class l implements InterfaceC5235c {
        public l() {
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5235c
        /* JADX INFO: renamed from: a */
        public void mo24813a() {
            C6741d.m33915k().m33933i();
            BNRoutePlaner.getInstance().m20363o();
            C6851a.this.m35276d0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$m */
    public class m implements InterfaceC5235c {
        public m() {
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5235c
        /* JADX INFO: renamed from: a */
        public void mo24813a() {
            C6741d.m33915k().m33933i();
            BNRouteGuider.getInstance().cancelOffline2OnlineRoute();
            C6851a.this.m35215Z();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$n */
    public interface n {
        /* JADX INFO: renamed from: a */
        void mo24411a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.a$o */
    public enum o {
        FuzzyGuide,
        Highway,
        ExitMainRoadGuide,
        SimpleGuide
    }

    private C6851a() {
        new C5444f();
        this.f32569r = null;
        this.f32570s = null;
        this.f32571t = null;
        this.f32572u = null;
        this.f32546D = false;
        this.f32548F = new f("HideControlPanel", null);
        this.f32549G = o.SimpleGuide;
        this.f32550H = false;
        this.f32551I = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V1 */
    public void m35111V1() {
        C6784b.m34169g0().m34244u().m37277n();
        if (C5415a.m26041k().m26058h()) {
            C6828x.m34987a().m35245a0();
            C6828x.m34987a().m35288f0();
            C6828x.m34987a().m35171J();
            if (C5415a.m26041k().m26054e() > -1) {
                BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
                BNMapController.getInstance().updateLayer(4);
                C5415a.m26041k().m26060j();
            }
        }
    }

    /* JADX INFO: renamed from: W1 */
    public static void m35112W1() {
        if (f32542K != null) {
            synchronized (C6851a.class) {
                try {
                    if (f32542K != null) {
                        f32542K.m35295h();
                        f32542K = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: X1 */
    public static C6851a m35113X1() {
        if (f32542K == null) {
            synchronized (C6851a.class) {
                try {
                    if (f32542K == null) {
                        f32542K = new C6851a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32542K;
    }

    /* JADX INFO: renamed from: Y1 */
    private void m35114Y1() {
        if (this.f32570s == null) {
            InterfaceC6142b interfaceC6142bM23692c = C5121a.m23683e().m23692c(this.f32552a.getApplicationContext(), this.f32555d, this.f32567p);
            this.f32570s = interfaceC6142bM23692c;
            if (interfaceC6142bM23692c != null) {
                interfaceC6142bM23692c.mo29976p();
            }
        }
    }

    /* JADX INFO: renamed from: Z1 */
    private void m35115Z1() {
        View view;
        if (C4820j.m21710e() || (view = this.f32575x) == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(this.f32575x);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        ViewGroup viewGroup = (ViewGroup) this.f32554c.findViewById(C4662R.id.bnav_rg_map_content);
        if (viewGroup != null) {
            viewGroup.addView(this.f32575x, 0, layoutParams);
            viewGroup.requestLayout();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35119a(Context context, boolean z10, int i10, ViewGroup viewGroup) {
        RGRootViewFrameLayout rGRootViewFrameLayout;
        try {
            FrameLayout frameLayout = this.f32554c;
            if (frameLayout != null && (rGRootViewFrameLayout = this.f32555d) != null) {
                frameLayout.removeView(rGRootViewFrameLayout);
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("RouteGuide", e10);
            }
        }
        if (m35124b(context, z10, i10, viewGroup)) {
            m35141k2();
        }
        if (context == null) {
            return;
        }
        C7369k.m38753r().m38763a(C6828x.m34987a().m35159F());
        if (this.f32555d == null) {
            return;
        }
        C6821q.m34723c().m34730b();
        if (this.f32554c != null && this.f32555d != null) {
            try {
                this.f32554c.addView(this.f32555d, 4, new FrameLayout.LayoutParams(-1, -1));
            } catch (Exception e11) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("RouteGuide", e11);
                }
            }
            this.f32554c.requestLayout();
            m35319l1();
        }
        if (C6784b.m34169g0().m34230g() != null && C6784b.m34169g0().m34171A()) {
            C6784b.m34169g0().m34230g().sendMessageDelayed(C6784b.m34169g0().m34230g().obtainMessage(10921, 1, 0), 500L);
        }
        C7051c.m37629a(this.f32552a, (ViewGroup) this.f32555d, 1, 4, 2, 5, 6, 8, 9, 10, 11, 7);
        if (BNSettingManager.isShowNativeLog()) {
            C7051c.m37621F();
        }
    }

    /* JADX INFO: renamed from: a2 */
    private boolean m35122a2() {
        return this.f32547E.m29105a("RGNormalLaneLineComponent", 10007);
    }

    /* JADX INFO: renamed from: b */
    private boolean m35124b(Context context, boolean z10, int i10, ViewGroup viewGroup) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "loadViews: isWideScreen: " + C6378a.f29433a.m31113n() + SystemInfoUtil.COMMA + i10);
        }
        if (context == null || viewGroup == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RouteGuide", "loadViews: " + context + SystemInfoUtil.COMMA + viewGroup);
            }
            return false;
        }
        RGRootViewFrameLayout rGRootViewFrameLayout = this.f32555d;
        if (rGRootViewFrameLayout != null) {
            rGRootViewFrameLayout.removeAllViews();
            this.f32555d = null;
        }
        if (!z10) {
            m35136g2();
        }
        this.f32555d = (RGRootViewFrameLayout) viewGroup;
        if (z10) {
            m35117a(i10, context);
        } else {
            this.f32566o = C5121a.m23683e().m23686a(this.f32555d);
            this.f32569r = C5121a.m23683e().m23698g(context, this.f32555d, this.f32567p);
            this.f32572u = new C6897k(context, this.f32555d, this.f32567p, this.f32547E);
        }
        if (1 == C6828x.m34987a().m35144A()) {
            if (this.f32557f != null) {
                this.f32559h = (ViewGroup) this.f32555d.findViewById(C4662R.id.bnav_sdk_above_bar_view);
                if (this.f32557f.getParent() != null) {
                    ((ViewGroup) this.f32557f.getParent()).removeAllViews();
                }
                this.f32559h.addView(this.f32557f);
                this.f32559h.getLayoutParams().height = this.f32558g;
                this.f32559h.setVisibility(0);
                m35314k1();
            }
            if (this.f32560i != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.f32555d.findViewById(C4662R.id.bnav_sdk_below_bar_view);
                this.f32562k = viewGroup2;
                if (viewGroup2 != null) {
                    if (this.f32560i.getParent() != null) {
                        ((ViewGroup) this.f32560i.getParent()).removeAllViews();
                    }
                    this.f32562k.addView(this.f32560i);
                    this.f32562k.getLayoutParams().height = this.f32561j;
                    this.f32562k.setVisibility(0);
                }
            }
            m35301i(this.f32561j + this.f32558g);
        }
        return true;
    }

    /* JADX INFO: renamed from: b2 */
    private boolean m35126b2() {
        C5588d c5588d = (C5588d) m35220a(C5588d.class);
        return c5588d != null && c5588d.m27260d() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c2 */
    public boolean m35128c2() {
        return C6378a.f29433a.m31110k();
    }

    /* JADX INFO: renamed from: d2 */
    private boolean m35130d2() {
        C4330h c4330hM19126a;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return (c5978bM34245v == null || (c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1007).m19126a()) == null || !c4330hM19126a.m19165b("resultA")) ? false : true;
    }

    /* JADX INFO: renamed from: e2 */
    private boolean m35132e2() {
        C4330h c4330hM19126a;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return (c5978bM34245v == null || (c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1008).m19126a()) == null || !c4330hM19126a.m19165b("resultA")) ? false : true;
    }

    /* JADX INFO: renamed from: f2 */
    private void m35134f2() {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            abstractC5124c.mo23733i();
        }
        this.f32566o = null;
    }

    /* JADX INFO: renamed from: g2 */
    private void m35136g2() {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23860b();
            this.f32569r = null;
        }
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.m29963b();
            this.f32570s = null;
        }
        C6897k c6897k = this.f32572u;
        if (c6897k != null) {
            c6897k.mo23860b();
            this.f32572u = null;
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23860b();
            this.f32573v = null;
        }
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23860b();
            this.f32571t = null;
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23860b();
            this.f32545C = null;
        }
        C6815k.m34664g().m34666a();
    }

    /* JADX INFO: renamed from: h2 */
    private void m35138h2() {
        if (this.f32573v == null) {
            this.f32573v = C5121a.m23683e().m23685a(C6784b.m34169g0().m34226e(), this.f32555d, C5369b.m25766i().mo21370c());
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23955g();
        }
    }

    /* JADX INFO: renamed from: i2 */
    private void m35139i2() {
        C5978b c5978b = this.f32547E;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGNormalLaneLineComponent").m19123a(10003).m19126a();
        }
    }

    /* JADX INFO: renamed from: j2 */
    private void m35140j2() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1009).m19126a();
        }
    }

    /* JADX INFO: renamed from: k2 */
    private void m35141k2() {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo24535a(this.f32567p);
        }
        C6897k c6897k = this.f32572u;
        if (c6897k != null) {
            c6897k.mo24535a(this.f32567p);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m26191a(this.f32567p);
        }
        C6823s.m34780f0().m34850a(this.f32567p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m35142u(boolean z10) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(2001).m19124a(Boolean.valueOf(z10)).m19126a();
        }
    }

    /* JADX INFO: renamed from: A */
    public int m35144A() {
        return m35147B();
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m35145A0() {
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            return abstractC5125d.mo23778f();
        }
        return false;
    }

    /* JADX INFO: renamed from: A1 */
    public void m35146A1() {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23748X();
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23705W();
        }
    }

    /* JADX INFO: renamed from: B */
    public int m35147B() {
        C6378a c6378a = C6378a.f29433a;
        if (c6378a.m31105g() != 0) {
            return c6378a.m31105g();
        }
        Activity activity = this.f32552a;
        return activity != null ? activity.getResources().getConfiguration().orientation : C5255k.f25691a;
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m35148B0() {
        if (LogUtil.LOGGABLE && this.f32574w != null) {
            LogUtil.m37974e("RouteGuide", "isInterceptFakeYawingNotificationOnVdr isYawing: " + this.f32574w.mo35400b() + ", isOpenVdr:" + this.f32574w.mo35402d());
        }
        InterfaceC6853a interfaceC6853a = this.f32574w;
        return interfaceC6853a != null && interfaceC6853a.mo35402d() && this.f32574w.mo35400b();
    }

    /* JADX INFO: renamed from: B1 */
    public void m35149B1() {
        boolean zM35126b2 = m35126b2();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "showRGSimpleGuideView: " + zM35126b2);
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e == null || zM35126b2) {
            return;
        }
        abstractC5126e.mo23955g();
    }

    /* JADX INFO: renamed from: C */
    public InterfaceC6853a m35150C() {
        if (this.f32574w == null) {
            synchronized (C6852a.class) {
                try {
                    if (this.f32574w == null) {
                        this.f32574w = new C6852a(C6784b.m34169g0().m34245v(), C6784b.m34169g0().m34233j());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f32574w;
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m35151C0() {
        if (m35154D0()) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                EnumC7268i.ASR.m38122e("RouteGuide", "isInterceptReCalcRoute OnVdr");
            }
            C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_vdr_intercept_recal_route_tip), false);
            return true;
        }
        if (!C6929b0.m36405D().m36450s()) {
            return false;
        }
        if (EnumC7268i.PRO_NAV.m38120d()) {
            EnumC7268i.ASR.m38122e("RouteGuide", "isInterceptReCalcRoute isPreYawing");
        }
        C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_intercept_pre_yawing_route_tip), false);
        return true;
    }

    /* JADX INFO: renamed from: C1 */
    public void m35152C1() {
        m35267c(C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_loading_text), new l());
    }

    /* JADX INFO: renamed from: D */
    public String m35153D() {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        String strMo35405g = interfaceC6853a != null ? interfaceC6853a.mo35405g() : null;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "viewcontroller getVdrMiddleLowRoadName: " + strMo35405g);
        }
        return strMo35405g;
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m35154D0() {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        if (interfaceC6853a == null) {
            return false;
        }
        return interfaceC6853a.mo35403e();
    }

    /* JADX INFO: renamed from: D1 */
    public void m35155D1() {
        if (m35354u0()) {
            return;
        }
        C6828x.m34987a().m35338q(false);
        C6823s.m34780f0().m34826W();
    }

    /* JADX INFO: renamed from: E */
    public Drawable m35156E() {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        if (interfaceC6853a != null) {
            return interfaceC6853a.mo35407i();
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m35157E0() {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        boolean zMo35404f = interfaceC6853a != null ? interfaceC6853a.mo35404f() : false;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "viewcontroller isInterceptToHUDModeOnVdr: " + zMo35404f);
        }
        return zMo35404f;
    }

    /* JADX INFO: renamed from: E1 */
    public void m35158E1() {
        if (!m35354u0()) {
            C6823s.m34780f0().m34828Y();
            return;
        }
        LogUtil.m37974e("RouteGuide", "showRouteAroundPickPointView --> isEnlargeOrColladaShow(): " + m35354u0());
    }

    /* JADX INFO: renamed from: F */
    public ViewGroup m35159F() {
        return this.f32555d;
    }

    /* JADX INFO: renamed from: F0 */
    public boolean m35160F0() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGLaneInfoNewModel", "isLaneViewShow " + RouteGuideParams.NavState.NAV_STATE_NAVING.equals(C6936g.m36525g().m36531b()));
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return (c5978bM34245v != null ? ((C5543m) c5978bM34245v.mo25969c(C5543m.class)).m27008k() : false) && RouteGuideParams.NavState.NAV_STATE_NAVING.equals(C6936g.m36525g().m36531b());
    }

    /* JADX INFO: renamed from: F1 */
    public void m35161F1() {
        if (this.f32566o == null || m35126b2()) {
            return;
        }
        this.f32566o.mo23735l();
    }

    /* JADX INFO: renamed from: G */
    public InterfaceC5237d m35162G() {
        return this.f32576y;
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m35163G0() {
        return m35147B() == 1;
    }

    /* JADX INFO: renamed from: G1 */
    public void m35164G1() {
        m35255b("您已偏离路线");
    }

    /* JADX INFO: renamed from: H */
    public void m35165H() {
        DialogC6474h.m31629j();
        C6473g.m31595e().m31606c();
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m35166H0() {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            return abstractC5126e.mo23778f();
        }
        return false;
    }

    /* JADX INFO: renamed from: H1 */
    public void m35167H1() {
        if (this.f32566o == null || m35126b2()) {
            return;
        }
        if (C6784b.m34169g0().m34177G() && this.f32556e == 2) {
            return;
        }
        this.f32566o.mo23735l();
    }

    /* JADX INFO: renamed from: I */
    public void m35168I() {
        m35272d(0);
    }

    /* JADX INFO: renamed from: I0 */
    public boolean m35169I0() {
        boolean zM35130d2;
        synchronized (f32541J) {
            zM35130d2 = m35130d2();
        }
        return zM35130d2;
    }

    /* JADX INFO: renamed from: I1 */
    public void m35170I1() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("XDVoice", "showXDVoiceView - isOrientationPortrait = " + m35163G0() + "isInNormalScene" + C6741d.m33915k().m33927c());
        }
        C6784b.m34169g0().m34233j().m28073a("RGAsrService", 1);
    }

    /* JADX INFO: renamed from: J */
    public void m35171J() {
        C6823s.m34780f0().m34944x();
    }

    /* JADX INFO: renamed from: J0 */
    public boolean m35172J0() {
        boolean zM35132e2;
        synchronized (f32541J) {
            zM35132e2 = m35132e2();
        }
        return zM35132e2;
    }

    /* JADX INFO: renamed from: J1 */
    public void m35173J1() {
        if (m35169I0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("scenic_broadcast", "stop ScenicBroadcast");
            }
            m35140j2();
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("scenic_broadcast", "stop ScenicBroadcast, but not playing");
        }
    }

    /* JADX INFO: renamed from: K */
    public void m35174K() {
        C6823s.m34780f0().m34945y();
    }

    /* JADX INFO: renamed from: K0 */
    public boolean m35175K0() {
        return this.f32550H;
    }

    /* JADX INFO: renamed from: K1 */
    public void m35176K1() {
        if (C6828x.m34987a().m35193Q0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("VdrModeGuide", "refreshGuidePanelMode:,isVdrMiddleLowInStart:" + C6828x.m34987a().m35193Q0());
            }
            m35138h2();
            m35259b0();
            m35332o1();
            m35201T();
            m35195R();
            this.f32549G = o.FuzzyGuide;
        } else if (C6942m.m36610w().m36640s()) {
            LogUtil.m37974e("RouteGuide", "refreshGuidePanelMode RGHighwayModel.isExists()");
            m35348s1();
            m35259b0();
            m35286f();
            m35198S();
            m35311k(8);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("guide_info", "refreshGuidePanelMode highway isExists, NextDirectionIndicator -> GONE()");
            }
            this.f32549G = o.Highway;
        } else if (C6929b0.m36405D().m36453v()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RouteGuide", "refreshGuidePanelMode switchGuidePanel:isShowExitMainRoadGuide ");
            }
            m35198S();
            m35201T();
            m35259b0();
            m35344r1();
            this.f32549G = o.ExitMainRoadGuide;
        } else {
            if (this.f32577z) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RouteGuide", "refreshGuidePanelMode mIsFuzzyMode:" + this.f32577z);
                }
                m35138h2();
                m35259b0();
                this.f32549G = o.FuzzyGuide;
            } else {
                LogUtil.m37974e("RouteGuide", "refreshGuidePanelMode - showRGSimpleGuideView");
                m35198S();
                m35149B1();
                this.f32549G = o.SimpleGuide;
            }
            m35201T();
            m35286f();
        }
        C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
        if (c5758aM34233j != null) {
            c5758aM34233j.m20786j().m19141e("RGGuidePanelModelService").m19123a(MsgField.MSG_NO_NETWORK_FOR_DOWNLOAD_RES).m19124a(Integer.valueOf(!C7050b.m37611s() ? 1 : 0)).m19126a();
        }
    }

    /* JADX INFO: renamed from: L */
    public void m35177L() {
        InterfaceC7030a interfaceC7030a = this.f32567p;
        if (interfaceC7030a != null) {
            interfaceC7030a.mo37326a(2, 0, 1, Integer.valueOf(m35144A()));
        }
    }

    /* JADX INFO: renamed from: L0 */
    public boolean m35178L0() {
        InterfaceC4726k interfaceC4726kM37255k;
        if (C6954y.m36851z().f33846a) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return true;
            }
            enumC7268i.m38122e("RouteGuide", "isShowFastRouteRecommendPanel: isViewCanShow");
            return true;
        }
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        boolean zMo21324a = (c7008cM34236m == null || (interfaceC4726kM37255k = c7008cM34236m.m37255k()) == null) ? false : interfaceC4726kM37255k.mo21324a();
        if (zMo21324a) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RouteGuide", "isShowFastRouteRecommendPanel: true");
            }
        }
        return zMo21324a;
    }

    /* JADX INFO: renamed from: L1 */
    public void m35179L1() {
        m35346s(false);
    }

    /* JADX INFO: renamed from: M */
    public void m35180M() {
        m35248b();
        C6936g.m36525g().m36528a(RouteGuideParams.NavState.NAV_STATE_NAVING);
    }

    /* JADX INFO: renamed from: M0 */
    public boolean m35181M0() {
        ViewGroup viewGroupM35218a = m35218a(C4662R.id.bnav_rg_ugc_menu_panel);
        return viewGroupM35218a != null && viewGroupM35218a.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: M1 */
    public void m35182M1() {
        C7258d c7258d = this.f32568q;
        if (c7258d != null) {
            c7258d.m38032b();
        }
    }

    /* JADX INFO: renamed from: N */
    public void m35183N() {
        C6823s.m34780f0().m34946z();
    }

    /* JADX INFO: renamed from: N0 */
    public boolean m35184N0() {
        return m35193Q0();
    }

    /* JADX INFO: renamed from: N1 */
    public void m35185N1() {
        ViewGroup viewGroup = this.f32553b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeOnLayoutChangeListener(this.f32551I);
    }

    /* JADX INFO: renamed from: O */
    public void m35186O() {
        LogUtil.m37974e("RouteGuide", "hideDeviceStateView()");
        C5978b c5978b = this.f32547E;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGDeviceStateComponent").m19123a(10002).m19126a();
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23744T();
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23702T();
        }
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23737S();
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23712S();
        }
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m35187O0() {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        boolean zMo35402d = interfaceC6853a != null ? interfaceC6853a.mo35402d() : false;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "viewcontroller isVdrGuide: " + zMo35402d);
        }
        return zMo35402d;
    }

    /* JADX INFO: renamed from: O1 */
    public void m35188O1() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1010).m19126a();
        }
    }

    /* JADX INFO: renamed from: P */
    public void m35189P() {
        C7054f.f34366a.m37679a(C6784b.m34169g0().m34233j(), "RGJEnlargeMapService", 7340033);
        if (this.f32570s != null) {
            m35199S0();
            m35257b(false);
            this.f32570s.m29960a();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGLaneInfoNewModel", "lanelineenlarge hideEnlargeRoadMapAnimation");
            }
        }
        m35303i0();
    }

    /* JADX INFO: renamed from: P0 */
    public boolean m35190P0() {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        boolean z10 = false;
        if (interfaceC6853a != null && interfaceC6853a.mo35397a() == 3) {
            z10 = true;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "viewcontroller isVdrLowPrecisionGuide: " + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: P1 */
    public void m35191P1() {
        C6823s.m34780f0().m34914e0();
    }

    /* JADX INFO: renamed from: Q */
    public void m35192Q() {
        C7054f.f34366a.m37679a(C6784b.m34169g0().m34233j(), "RGJEnlargeMapService", 7340033);
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29973i();
            m35257b(false);
            m35309j1();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGLaneInfoNewModel", "lanelineenlarge hideEnlargeRoadMapWithoutAnimation");
            }
        }
        m35303i0();
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m35193Q0() {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        boolean z10 = false;
        if (interfaceC6853a != null && interfaceC6853a.mo35397a() == 5) {
            z10 = true;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "viewcontroller isVdrMiddleLowInStart: " + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m35194Q1() {
        m35241a(18);
    }

    /* JADX INFO: renamed from: R */
    public void m35195R() {
        C5531i c5531i;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "hideExitMainRoadGuideView");
        }
        if (this.f32545C != null) {
            if (m35357v0() && (c5531i = (C5531i) m35220a(C5531i.class)) != null) {
                c5531i.m26929a(false);
            }
            this.f32545C.mo23851a();
        }
    }

    /* JADX INFO: renamed from: R0 */
    public void m35196R0() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "moveDownSimpleModePanel ->");
        }
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            int iMo23727c = abstractC5124c.mo23727c();
            AbstractC5126e abstractC5126e = this.f32569r;
            if (abstractC5126e != null) {
                abstractC5126e.mo23752e(iMo23727c);
            }
            AbstractC5125d abstractC5125d = this.f32571t;
            if (abstractC5125d != null) {
                abstractC5125d.mo23741e(iMo23727c);
            }
            AbstractC5122a abstractC5122a = this.f32545C;
            if (abstractC5122a != null) {
                abstractC5122a.mo23708e(iMo23727c);
            }
            AbstractC5123b abstractC5123b = this.f32573v;
            if (abstractC5123b != null) {
                abstractC5123b.mo23720e(iMo23727c);
            }
        }
    }

    /* JADX INFO: renamed from: R1 */
    public void m35197R1() {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23749Y();
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23706X();
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23717X();
        }
    }

    /* JADX INFO: renamed from: S */
    public void m35198S() {
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23851a();
            this.f32573v = null;
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m35199S0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "moveLeftViewsWithEnlargeView, isOrientationPortrait() = " + m35163G0());
        }
        m35121a(false, true);
    }

    /* JADX INFO: renamed from: S1 */
    public void m35200S1() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGNewXDBtnComponent").m19123a(MsgField.MSG_STAT_DOWNLOAD_3D_RES_SUCCESS).m19126a();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m35201T() {
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23851a();
        }
    }

    /* JADX INFO: renamed from: T0 */
    public void m35202T0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "moveRightViewsWithEnlargeView:" + m35163G0());
        }
        m35121a(true, true);
    }

    /* JADX INFO: renamed from: T1 */
    public void m35203T1() {
        this.f32546D = true;
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29968c(true);
            m35305j();
        }
    }

    /* JADX INFO: renamed from: U */
    public void m35204U() {
        View viewFindViewById;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("hideInterveneMasking");
        }
        RGRootViewFrameLayout rGRootViewFrameLayout = this.f32555d;
        if (rGRootViewFrameLayout == null || (viewFindViewById = rGRootViewFrameLayout.findViewById(C4662R.id.bnav_rg_notification_panel)) == null) {
            return;
        }
        viewFindViewById.setFocusable(false);
        viewFindViewById.setFocusableInTouchMode(false);
        viewFindViewById.setClickable(false);
        viewFindViewById.setLongClickable(false);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("hideInterveneMasking end");
        }
    }

    /* JADX INFO: renamed from: U0 */
    public void m35205U0() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "moveUpSimpleModePanel ->");
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23745U();
        }
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23738T();
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23703U();
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23714U();
        }
    }

    /* JADX INFO: renamed from: U1 */
    public void m35206U1() {
        this.f32546D = false;
        m35114Y1();
        boolean zEquals = RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState());
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29968c(false);
            if (C6828x.m34987a().m35347s0() && zEquals) {
                RouteGuideFSM.getInstance().getState(RGFSMTable.FsmState.EnlargeRoadmap).excute();
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public void m35207V() {
        C5978b c5978b = this.f32547E;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGNormalLaneLineComponent").m19123a(10004).m19126a();
        }
    }

    /* JADX INFO: renamed from: V0 */
    public void m35208V0() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.m29957G();
        }
    }

    /* JADX INFO: renamed from: W */
    public void m35209W() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBottomBarStatusComponent").m19123a(ErrorCode.MSP_ERROR_INVALID_PARA_VALUE).m19132b("show_type", 4).m19126a();
        }
    }

    /* JADX INFO: renamed from: W0 */
    public void m35210W0() {
        if (m35365y() != null) {
            m35365y().m36132R();
        }
    }

    /* JADX INFO: renamed from: X */
    public void m35211X() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBottomBarStatusComponent").m19123a(ErrorCode.MSP_ERROR_INVALID_PARA_VALUE).m19132b("show_type", 2).m19126a();
        }
    }

    /* JADX INFO: renamed from: X0 */
    public void m35212X0() {
        m35290g();
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.onPause();
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m35213Y() {
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        if (c6784bM34169g0 == null || c6784bM34169g0.m34236m() == null) {
            return;
        }
        c6784bM34169g0.m34236m().m37253i().m34952a(false);
    }

    /* JADX INFO: renamed from: Y0 */
    public void m35214Y0() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.onResume();
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m35215Z() {
        LogUtil.m37974e("RouteGuide", " hideOfflineToOnlineProgress->");
        m35269c0();
        m35142u(true);
        if (C6784b.m34169g0().m34235l().m37233a() == null || !C6784b.m34169g0().m34235l().m37233a().m26498r()) {
            return;
        }
        m35312k(true);
    }

    /* JADX INFO: renamed from: Z0 */
    public void m35216Z0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onSizeChanged: w:");
            C6378a c6378a = C6378a.f29433a;
            sb2.append(c6378a.m31095b());
            sb2.append(" h:");
            sb2.append(c6378a.m31089a());
            enumC7268i.m38122e("RouteGuide", sb2.toString());
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            C6378a c6378a2 = C6378a.f29433a;
            c5978bM34245v.m26188a(c6378a2.m31089a(), c6378a2.m31095b());
        }
        C6821q.m34723c().m34730b();
        RGDefaultBaseUiFrame rGDefaultBaseUiFrameM34246w = C6784b.m34169g0().m34246w();
        if (rGDefaultBaseUiFrameM34246w != null) {
            rGDefaultBaseUiFrameM34246w.m28895C();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m35245a0() {
        C6823s.m34780f0().m34808B();
    }

    /* JADX INFO: renamed from: a1 */
    public void m35246a1() {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        if (interfaceC6853a != null) {
            interfaceC6853a.onDestroy();
            this.f32574w = null;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m35259b0() {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23851a();
        }
    }

    /* JADX INFO: renamed from: b1 */
    public void m35260b1() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1005).m19126a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m35262c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "handleShowHideExitMainRoadView: " + i10 + ", last:" + C6929b0.m36405D().m36453v());
        }
        boolean z10 = i10 == 1;
        C6848a.m35100d().m35104b(z10);
        if (C6938i.m36542u().m36568l()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "handleShowHideExitMainRoadView: is show enlarge road ");
            }
        } else if (z10) {
            if (m35357v0()) {
                return;
            }
            m35270c1();
        } else if (m35357v0()) {
            m35270c1();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m35269c0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "hideReRoutePlanView: ");
        }
        C6929b0.m36405D().m36427d(false);
        m35209W();
        C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
        if (c5466iM37233a == null || !c5466iM37233a.m26498r()) {
            return;
        }
        m35312k(true);
    }

    /* JADX INFO: renamed from: c1 */
    public void m35270c1() {
        if (C6813d.m34556K().m34634m() && !C6813d.m34556K().m34633l()) {
            LogUtil.m37974e("RouteGuide", "refreshGuidePanelMode is FsmState.IndoorPark not navi");
            m35259b0();
            m35198S();
            m35201T();
            m35286f();
            m35323m0();
            return;
        }
        if (C6741d.m33915k().m33928d()) {
            LogUtil.m37974e("RouteGuide", "refreshGuidePanelMode isRoused FuseStatus - false");
            m35176K1();
            return;
        }
        if (!RGFSMTable.FsmState.ArriveDest.equals(RouteGuideFSM.getInstance().getTopState())) {
            LogUtil.m37974e("RouteGuide", "refreshGuidePanelMode 普通诱导显示");
            m35331o0();
            m35176K1();
            return;
        }
        LogUtil.m37974e("RouteGuide", "refreshGuidePanelMode is FsmState.ArriveDest");
        m35259b0();
        m35286f();
        m35198S();
        m35201T();
        m35186O();
        m35323m0();
    }

    /* JADX INFO: renamed from: d */
    public void m35274d(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "showReRoutePlanLoading: " + str);
        }
        C6929b0.m36405D().m36427d(true);
        m35239a(str, new k(this));
        if (C6784b.m34169g0().m34235l().m37233a() == null || !C6784b.m34169g0().m34235l().m37233a().m26498r()) {
            return;
        }
        m35312k(false);
    }

    /* JADX INFO: renamed from: d0 */
    public void m35276d0() {
        LogUtil.m37974e("RouteGuide", " hideRefreshRoadProgess->");
        m35269c0();
        m35143v(true);
        if (C6784b.m34169g0().m34235l().m37233a() == null || !C6784b.m34169g0().m34235l().m37233a().m26498r()) {
            return;
        }
        m35312k(true);
    }

    /* JADX INFO: renamed from: d1 */
    public void m35277d1() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "refreshLeftBucketMarginTop: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1018).m19126a();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m35280e(Bundle bundle) {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo24431b(bundle);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", "updateSimpleGuideInfo! b --> " + bundle.toString());
            }
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo24431b(bundle);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m35283e0() {
        C6823s.m34780f0().m34809C();
    }

    /* JADX INFO: renamed from: e1 */
    public void m35284e1() {
        m35296h(10);
    }

    /* JADX INFO: renamed from: f */
    public void m35286f() {
        C5531i c5531i;
        if (this.f32545C != null) {
            if (m35357v0() && (c5531i = (C5531i) m35220a(C5531i.class)) != null) {
                c5531i.m26929a(false);
            }
            this.f32545C.mo23851a();
            this.f32545C.mo23860b();
            this.f32545C = null;
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m35288f0() {
        C6823s.m34780f0().m34811E();
    }

    /* JADX INFO: renamed from: f1 */
    public void m35289f1() {
        ViewGroup viewGroup = this.f32553b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.addOnLayoutChangeListener(this.f32551I);
    }

    /* JADX INFO: renamed from: g */
    public void m35292g(boolean z10) {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            abstractC5124c.mo23725a(z10);
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23857a(z10);
        }
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23857a(z10);
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23857a(z10);
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23857a(z10);
        }
        C5004b.m22887d().m22896a(z10, false);
        C6815k.m34664g().m34668a(z10);
        if (C5044f.m23195c().f24119c.f24255C) {
            return;
        }
        BNInflaterFactory.getInstance().updateStyle(z10);
    }

    /* JADX INFO: renamed from: g0 */
    public void m35293g0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "hideRouteRecommendPanel: ");
        }
        if (C6954y.m36851z().f33846a) {
            C6823s.m34780f0().m34857a(true, -1);
        }
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37255k().mo21326b();
        }
    }

    /* JADX INFO: renamed from: g1 */
    public void m35294g1() {
        try {
            m35177L();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("releaseAllDialogs", e10);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m35295h() {
        synchronized (f32541J) {
            try {
                if (C6784b.m34170h0()) {
                    LogUtil.m37974e("RouteGuide", "reset return isNaviBegin");
                    return;
                }
                C6784b.m34169g0().m34230g().removeMessages(10921);
                C6823s.m34780f0().m34850a((InterfaceC7030a) null);
                C6823s.m34780f0().m34868b();
                m35165H();
                C7051c.m37620E();
                m35185N1();
                m35248b();
                m35294g1();
                m35136g2();
                m35134f2();
                this.f32557f = null;
                this.f32560i = null;
                this.f32558g = 0;
                this.f32561j = 0;
                this.f32565n.clear();
                ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22468a();
                C6930c.m36458a().m36459a(false);
                C6930c.m36458a().m36460b(false);
                C6948s.m36764a().m36765a(false);
                this.f32567p = null;
                m35182M1();
                RGRootViewFrameLayout rGRootViewFrameLayout = this.f32555d;
                if (rGRootViewFrameLayout != null) {
                    rGRootViewFrameLayout.removeAllViews();
                    this.f32555d = null;
                }
                this.f32552a = null;
                this.f32547E = null;
                C5378a.m25801e().m25812d();
                C7298x.m38323b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m35298h0() {
        m35241a(18);
    }

    /* JADX INFO: renamed from: h1 */
    public void m35299h1() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29959I();
        }
        C6938i.m36542u().m36575s();
    }

    /* JADX INFO: renamed from: i */
    public void m35301i(int i10) {
        if (C4820j.m21710e()) {
            return;
        }
        int heightPixels = ScreenUtil.getInstance().getHeightPixels();
        if (i10 != 0) {
            BNSettingManager.setCarIconOffsetForNavi(BNSettingManager.getCarIconOffsetForNavi()[0], (i10 + 100) - (heightPixels / 2));
        } else {
            BNSettingManager.setCarIconOffsetForNavi(0, 0);
        }
        for (int i11 = 0; i11 < this.f32565n.size(); i11++) {
            if (this.f32565n.get(i11) != null) {
                this.f32565n.get(i11).mo24411a();
            }
        }
        this.f32564m = i10;
        m35324m1();
    }

    /* JADX INFO: renamed from: i0 */
    public void m35303i0() {
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19982b(C6784b.m34169g0().m34220c(), "Raster", null);
        }
    }

    /* JADX INFO: renamed from: i1 */
    public void m35304i1() {
        if (C6854a.m35415c().m35423b()) {
            m35319l1();
        } else {
            C6854a.m35415c().m35420a(m35218a(C4662R.id.bnav_rg_content_panel_land));
        }
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.m29972h();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m35305j() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29958H();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m35308j0() {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23743S();
        }
    }

    /* JADX INFO: renamed from: j1 */
    public void m35309j1() {
        LogUtil.m37974e("RouteGuide", "resetViewsLocationWithEnlargeView" + m35163G0());
        m35121a(false, false);
    }

    /* JADX INFO: renamed from: k */
    public void m35311k(int i10) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("随后-setNextTurnVisibility! visible = ");
            sb2.append(i10 == 0);
            LogUtil.m37974e("RouteGuide", sb2.toString());
        }
        if (i10 != 0) {
            if (this.f32570s != null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RouteGuide", "放大图随后gone掉(放大图)");
                }
                this.f32570s.mo29966b(8);
                m35332o1();
            }
            C5978b c5978b = this.f32547E;
            if (c5978b != null) {
                c5978b.m20786j().m19141e("RGGuideFollowComponent").m19123a(10002).m19124a(Boolean.TRUE).m19126a();
            }
            AbstractC5126e abstractC5126e = this.f32569r;
            if (abstractC5126e != null) {
                abstractC5126e.mo23754g(8);
            }
            AbstractC5122a abstractC5122a = this.f32545C;
            if (abstractC5122a != null) {
                abstractC5122a.mo23710g(8);
            }
            AbstractC5123b abstractC5123b = this.f32573v;
            if (abstractC5123b != null) {
                abstractC5123b.mo23722g(8);
                return;
            }
            return;
        }
        if (C6929b0.m36405D().m36449r() || C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RouteGuide", "随后-current NaviReady || isYawing - setNextTurnVisibility return");
                return;
            }
            return;
        }
        if (this.f32570s != null && C6938i.m36542u().m36568l()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RouteGuide", "放大图随后是否显示:(放大图)" + C6938i.m36542u().m36568l());
            }
            this.f32570s.mo29966b(0);
        }
        AbstractC5126e abstractC5126e2 = this.f32569r;
        if (abstractC5126e2 != null) {
            abstractC5126e2.mo23754g(0);
        }
        AbstractC5122a abstractC5122a2 = this.f32545C;
        if (abstractC5122a2 != null) {
            abstractC5122a2.mo23710g(0);
        }
        AbstractC5123b abstractC5123b2 = this.f32573v;
        if (abstractC5123b2 != null) {
            abstractC5123b2.mo23722g(0);
        }
        C5978b c5978b2 = this.f32547E;
        if (c5978b2 != null) {
            c5978b2.m20786j().m19141e("RGGuideFollowComponent").m19123a(10001).m19126a();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public void m35313k0() {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            abstractC5124c.mo23730f();
        }
    }

    /* JADX INFO: renamed from: k1 */
    public void m35314k1() {
        this.f32559h.post(new e());
    }

    /* JADX INFO: renamed from: l */
    public void m35315l(int i10) {
        C5574q c5574q = (C5574q) m35220a(C5574q.class);
        if (c5574q != null) {
            c5574q.m27140a(i10);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void m35318l0() {
        C5528h c5528h = (C5528h) m35220a(C5528h.class);
        if (c5528h != null) {
            c5528h.m26887a(true);
        }
    }

    /* JADX INFO: renamed from: l1 */
    public void m35319l1() {
        ViewGroup viewGroupM35218a;
        if (m35163G0() || (viewGroupM35218a = C6828x.m34987a().m35218a(C4662R.id.bnav_rg_content_panel_land)) == null) {
            return;
        }
        C6828x.m34987a().m35258b(true, !C7050b.m37602j().m21265a(), viewGroupM35218a);
    }

    /* JADX INFO: renamed from: m */
    public void m35321m(int i10) {
        LogUtil.m37974e("RouteGuide", "showAssistView - entry=" + i10);
        if (C6929b0.m36405D().m36456y()) {
            LogUtil.m37974e("RouteGuide", "showAssistView - isYawing return !");
            return;
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.ArriveDest)) {
            LogUtil.m37974e("RouteGuide", "showAssistView - ArriveDest return !");
            return;
        }
        if (C6813d.m34556K().m34634m()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", "showAssistView isIndoorParkState return ");
            }
        } else if (i10 == 0 || i10 == 1) {
            m35180M();
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m35323m0() {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            abstractC5124c.mo23731g();
        }
    }

    /* JADX INFO: renamed from: m1 */
    public void m35324m1() {
        View viewFindViewById;
        int i10;
        int i11;
        RGRootViewFrameLayout rGRootViewFrameLayout = this.f32555d;
        if (rGRootViewFrameLayout == null || (viewFindViewById = rGRootViewFrameLayout.findViewById(C4662R.id.bnav_rg_notification_container)) == null) {
            return;
        }
        ViewGroup viewGroup = this.f32562k;
        if (viewGroup == null || viewGroup.getVisibility() != 0 || (i10 = this.f32561j) == 0) {
            i10 = 0;
        }
        ViewGroup viewGroup2 = this.f32559h;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 0 && (i11 = this.f32558g) != 0) {
            i10 += i11;
        }
        viewFindViewById.post(new g(this, viewFindViewById, i10));
    }

    /* JADX INFO: renamed from: n */
    public void m35326n(boolean z10) {
        C6936g.m36525g().m36528a(RouteGuideParams.NavState.NAV_STATE_OPERATE);
        LogUtil.m37974e("RouteGuide", "peng showControlManualOperatePanel 2");
        m35248b();
        if (z10) {
            LogUtil.m37974e("RouteGuide", "RouteGuideFSM.getInstance().getTopState()=" + RouteGuideFSM.getInstance().getTopState());
            if ((RouteGuideFSM.getInstance().getTopState() != null && RGFSMTable.FsmState.SimpleGuide.equals(RouteGuideFSM.getInstance().getTopState())) || RouteGuideFSM.getInstance().isBrowseState() || RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState()) || RGFSMTable.FsmState.Colladamap.equals(RouteGuideFSM.getInstance().getTopState())) {
                m35227a(0L);
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    public void m35327n0() {
        LogUtil.m37974e("RouteGuide", "hideWaitCalLoading");
        if (C6929b0.m36405D().m36456y()) {
            LogUtil.m37974e("RouteGuide", "hideWaitCalLoading return isYawing");
        } else {
            m35211X();
        }
    }

    /* JADX INFO: renamed from: n1 */
    public void m35328n1() {
        InterfaceC7030a interfaceC7030a;
        Activity activity = this.f32552a;
        if (activity == null || activity.isFinishing() || (interfaceC7030a = this.f32567p) == null) {
            return;
        }
        interfaceC7030a.mo37326a(2, 1, 1, Integer.valueOf(m35144A()));
    }

    /* JADX INFO: renamed from: o */
    public void m35330o(boolean z10) {
        LogUtil.m37974e("RouteGuide", "showFirstYawingFailedView --> show = " + z10);
        if (!z10) {
            C6823s.m34780f0().m34916f(117);
            return;
        }
        if (!C6823s.m34780f0().m34878b(117)) {
            LogUtil.m37974e("RouteGuide", "showFirstYawingFailedView allowOperableNotificationShow return false!");
            return;
        }
        C6920u c6920uM34832a = C6823s.m34780f0().m34832a(new j(this));
        if (c6920uM34832a == null || c6920uM34832a.mo23778f()) {
            return;
        }
        c6920uM34832a.mo23955g();
        C7411b.m39083r().m39087a("3.6.3.2", "1", null, null);
    }

    /* JADX INFO: renamed from: o0 */
    public void m35331o0() {
        if (C4820j.m21710e()) {
            C6784b.m34169g0().m34233j().m28073a("RGAsrService", 2);
        }
    }

    /* JADX INFO: renamed from: o1 */
    public void m35332o1() {
        LogUtil.m37974e("RouteGuide", "showDeviceStateView()!");
        if (!C6784b.m34170h0()) {
            LogUtil.m37974e("RouteGuide", "showDeviceStateView(), !isNaviBegin() return");
            return;
        }
        if (C6929b0.m36405D().m36454w() && !C7050b.m37611s()) {
            LogUtil.m37974e("RouteGuide", "showDeviceStateView(),isShowFollowView() return");
            return;
        }
        C5978b c5978b = this.f32547E;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGDeviceStateComponent").m19123a(10001).m19126a();
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23747W();
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23704V();
        }
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23739U();
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23715V();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m35334p(boolean z10) {
        if (this.f32552a == null || this.f32555d == null) {
            return;
        }
        if (!z10 && !this.f32577z) {
            LogUtil.m37974e("RouteGuide", "fuzzy : " + z10 + ", mIsFuzzyMode : " + this.f32577z);
            return;
        }
        LogUtil.m37974e("RouteGuide", "fuzzy changed: " + z10);
        this.f32577z = z10;
        m35270c1();
        AbstractC5123b abstractC5123b = this.f32573v;
        if (z10) {
            if (abstractC5123b != null) {
                abstractC5123b.mo24431b((Bundle) null);
            }
        } else if (abstractC5123b != null) {
            abstractC5123b.mo23716W();
        }
        m35268c(false);
    }

    /* JADX INFO: renamed from: p0 */
    public void m35335p0() {
        m35211X();
    }

    /* JADX INFO: renamed from: p1 */
    public boolean m35336p1() {
        m35114Y1();
        if (this.f32570s == null) {
            EnumC7268i.PRO_NAV.m38104a("showEnlargeRoadMap fail view is null");
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("showEnlargeRoadMap", new Throwable());
            }
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGLaneInfoNewModel", "showEnlargeRoadMap()");
        }
        if (!this.f32570s.m29971g()) {
            return false;
        }
        m35202T0();
        C5490b c5490b = (C5490b) m35220a(C5490b.class);
        if (c5490b != null) {
            c5490b.m26719a(8);
        }
        C7054f.f34366a.m37680a(C6784b.m34169g0().m34233j(), "RGJEnlargeMapService", 7340034, C6938i.m36542u().m36562f());
        return true;
    }

    /* JADX INFO: renamed from: q */
    public void m35338q(boolean z10) {
        LogUtil.m37974e("RouteGuide", "showOfflineToOnlineView - " + z10);
        if (!z10) {
            C6823s.m34780f0().m34916f(110);
            return;
        }
        if (!C6823s.m34780f0().m34878b(110)) {
            LogUtil.m37974e("RouteGuide", "showOfflineToOnlineView allowOperableNotificationShow return false!");
            return;
        }
        int prefRoutPlanMode = BNCommSettingManager.getInstance().getPrefRoutPlanMode();
        if (prefRoutPlanMode == 1 || prefRoutPlanMode == 3) {
            C7411b.m39083r().m39087a("3.6.1", "1", null, null);
            C6929b0.f33533A = true;
            C6920u c6920uM34833a = C6823s.m34780f0().m34833a(new h(), new i());
            if (c6920uM34833a == null || c6920uM34833a.mo23778f()) {
                return;
            }
            c6920uM34833a.mo23955g();
            m35142u(false);
            C7411b.m39083r().m39087a("3.6.3.1", "1", null, null);
            BNRouteGuider.getInstance().calcOtherRoute(3);
            if (LogUtil.LOGGABLE) {
                TipTool.onCreateToastDialog(this.f32552a.getApplicationContext(), "测试toast: 20s弹窗展示，开始自动请求在线算路!!!");
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public void m35339q0() {
        m35114Y1();
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29974j();
        }
    }

    /* JADX INFO: renamed from: q1 */
    public void m35340q1() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "showEnterNavAnim->");
        }
        if (this.f32569r == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", "showEnterNavAnim-> return! mSimpleGuideView= " + this.f32569r);
                return;
            }
            return;
        }
        AbstractC5124c abstractC5124c = this.f32566o;
        View viewMo23728d = abstractC5124c != null ? abstractC5124c.mo23728d() : null;
        if (viewMo23728d == null || !m35163G0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", "showEnterNavAnim-> view == null,return! mRGGuidePanelManager= " + this.f32566o);
                return;
            }
            return;
        }
        AnimatorSet animatorSetM35217a = m35217a(viewMo23728d);
        if (animatorSetM35217a != null) {
            animatorSetM35217a.start();
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "showEnterNavAnim-> anim == null,return!");
        }
    }

    /* JADX INFO: renamed from: r */
    public void m35342r(boolean z10) {
        if (this.f32552a == null || this.f32555d == null) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "showVdrMiddleLowInStartGuide: " + z10);
        }
        m35270c1();
        AbstractC5123b abstractC5123b = this.f32573v;
        if (z10) {
            if (abstractC5123b != null) {
                abstractC5123b.mo24431b((Bundle) null);
            }
        } else if (abstractC5123b != null) {
            abstractC5123b.mo23716W();
        }
        m35268c(false);
    }

    /* JADX INFO: renamed from: r0 */
    public void m35343r0() {
        LogUtil.m37974e("RouteGuide", "RGSimpleGuideModel===  initFirstRGInfo --> bundle = " + C6929b0.m36405D().m36435g().toString());
        Bundle bundleM36437h = C6929b0.m36405D().m36437h();
        int iM38146a = C7270j.m38146a();
        C6941l.f33675e = iM38146a;
        int iM38148b = C7270j.m38148b();
        if (bundleM36437h != null && bundleM36437h.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist)) {
            iM38146a = bundleM36437h.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist);
        }
        if (bundleM36437h != null && bundleM36437h.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime)) {
            iM38148b = bundleM36437h.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
        }
        if (iM38146a > 0) {
            ProNaviStatItem.m38884L().m38900a(iM38146a);
            C6929b0.m36405D().m36418b(iM38146a, iM38148b);
        }
        C4927f.f23625y = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22519k();
        Bundle bundleM36435g = C6929b0.m36405D().m36435g();
        if (bundleM36435g.getInt("resid") <= 0 || iM38146a <= 0) {
            return;
        }
        if (C6929b0.m36405D().m36446o()) {
            m35334p(true);
        } else {
            LogUtil.m37974e("RouteGuide", "initFirstRGInfo --> data = " + bundleM36435g);
            m35334p(false);
            C6828x.m34987a().m35280e(bundleM36435g);
            C6828x.m34987a().m35280e(bundleM36437h);
        }
        C6848a.m35100d().m35105c();
        C7405r.m39028a(0, "sdk_routeguide_refresh_firstinfo", System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: r1 */
    public void m35344r1() {
        boolean zM35126b2 = m35126b2();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "showExitMainRoadGuideView: " + zM35126b2);
        }
        if (zM35126b2) {
            return;
        }
        if (this.f32545C == null) {
            this.f32545C = C5121a.m23683e().m23695d(C6784b.m34169g0().m34226e(), this.f32555d, this.f32567p);
        }
        if (this.f32545C == null) {
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "showExitMainRoadGuideView mExitMainRoadView: " + this.f32545C.mo23778f());
        }
        C5531i c5531i = (C5531i) m35220a(C5531i.class);
        if (c5531i != null) {
            c5531i.m26929a(true);
        }
        this.f32545C.mo23955g();
    }

    /* JADX INFO: renamed from: s */
    public void m35346s(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "元素碰撞 - switchToSimpleGuideMode , is simpleGuideMode = " + C7050b.m37611s());
        }
        if (z10 || !(m35366y0() || m35184N0())) {
            m35270c1();
            if (C7050b.m37611s()) {
                this.f32547E.m20786j().m19141e("RGNormalLaneLineComponent").m19123a(10008).m19126a();
            }
            m35257b(false);
            this.f32547E.m20786j().m19141e("RGNormalLaneLineComponent").m19123a(10009).m19126a();
            m35277d1();
        }
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m35347s0() {
        if (!BNCommSettingManager.getInstance().getPrefRealEnlargementNavi()) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow get enlarge show setting not show");
            return false;
        }
        if (this.f32546D) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow hideEnlarge is true");
            return false;
        }
        if (this.f32543A) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow fail mIsForceSwitchPanelShow");
            return false;
        }
        if (this.f32544B) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow fail mIsLocalLimitPanelShow");
            return false;
        }
        if (C6954y.m36851z().f33846a) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow routeRecommend is show ");
            return false;
        }
        if (RouteGuideFSM.getInstance().isBrowseState()) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow fail BrowseMap");
            return false;
        }
        if (C5415a.m26041k().m26058h()) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow fail isRouteSearchMode");
            return false;
        }
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null && c7008cM34236m.m37255k().mo21324a()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("RouteGuide", "isAllowEnlargeMapShow fail: isShowAvoidJamPanel");
            }
            return false;
        }
        if (c7008cM34236m != null && c7008cM34236m.m37245b().m34524h()) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow fail isArriveViaCardShowing");
            return false;
        }
        if (C6815k.m34664g().m34672c(1004)) {
            LogUtil.m37974e("RouteGuide", "isAllowEnlargeMapShow fail serviceArea arriveRemindCard isShowing");
            return false;
        }
        if (!C7050b.m37602j().m21269c(m35163G0())) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RouteGuide", "isAllowEnlargeMapShow: is not normal navi state");
            }
            return false;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null && c5978bM34245v.mo28629Y()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RouteGuide", "isAllowEnlargeMapShow: isShowChargeStationList");
            }
            return false;
        }
        if (c5978bM34245v != null && c5978bM34245v.m29113d0()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RouteGuide", "isAllowEnlargeMapShow: isShowParkRecList");
            }
            return false;
        }
        if (c5978bM34245v != null && c5978bM34245v.m29103Z()) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("RouteGuide", "isAllowEnlargeMapShow: isShowDestRecParkPointView");
            }
            return false;
        }
        if (c5978bM34245v != null && c5978bM34245v.m26182G() && m35125b(c5978bM34245v)) {
            EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
            if (enumC7268i6.m38120d()) {
                enumC7268i6.m38122e("RouteGuide", "isAllowEnlargeMapShow: isPhoneCarBindNotificationShowed");
            }
            return false;
        }
        C5474o c5474o = c5978bM34245v == null ? null : (C5474o) c5978bM34245v.m25968b(C5474o.class);
        if (c5474o != null && c5474o.m26565i() && m35144A() == 1) {
            EnumC7268i enumC7268i7 = EnumC7268i.PRO_NAV;
            if (enumC7268i7.m38120d()) {
                enumC7268i7.m38122e("RouteGuide", "isAllowEnlargeMapShow: isSplit3DMap");
            }
            return false;
        }
        if (EnumC4802b.FUNC_ENLARGE.m21675b()) {
            return true;
        }
        EnumC7268i enumC7268i8 = EnumC7268i.PRO_NAV;
        if (enumC7268i8.m38120d()) {
            enumC7268i8.m38122e("RouteGuide", "isAllowEnlargeMapShow: not FUNC_ENLARGE");
        }
        return false;
    }

    /* JADX INFO: renamed from: s1 */
    public void m35348s1() {
        if (this.f32571t == null) {
            this.f32571t = C5121a.m23683e().m23696e(C6784b.m34169g0().m34226e(), this.f32555d, this.f32567p);
        }
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23955g();
        }
    }

    /* JADX INFO: renamed from: t */
    public SpannableStringBuilder m35349t() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            return interfaceC6142b.mo29977x();
        }
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m35351t0() {
        C6897k c6897k = this.f32572u;
        if (c6897k != null) {
            return c6897k.m35943R();
        }
        return false;
    }

    /* JADX INFO: renamed from: t1 */
    public void m35352t1() {
        View viewFindViewById;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("showInterveneMasking");
        }
        RGRootViewFrameLayout rGRootViewFrameLayout = this.f32555d;
        if (rGRootViewFrameLayout == null || (viewFindViewById = rGRootViewFrameLayout.findViewById(C4662R.id.bnav_rg_notification_panel)) == null) {
            return;
        }
        viewFindViewById.setFocusable(true);
        viewFindViewById.setFocusableInTouchMode(true);
        viewFindViewById.setClickable(true);
        viewFindViewById.setLongClickable(true);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("showInterveneMasking end");
        }
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m35354u0() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            return interfaceC6142b.mo29975m();
        }
        return false;
    }

    /* JADX INFO: renamed from: u1 */
    public void m35355u1() {
        m35255b("正在算路，请稍等");
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23746V();
        }
    }

    /* JADX INFO: renamed from: v */
    public GuidePanelMessage m35356v() {
        AbstractC5122a abstractC5122a;
        int i10 = d.f32583a[this.f32549G.ordinal()];
        if (i10 == 1) {
            AbstractC5123b abstractC5123b = this.f32573v;
            if (abstractC5123b != null) {
                return abstractC5123b.mo24433v();
            }
            return null;
        }
        if (i10 == 2) {
            AbstractC5125d abstractC5125d = this.f32571t;
            if (abstractC5125d != null) {
                return abstractC5125d.mo24433v();
            }
            return null;
        }
        if (i10 != 3) {
            if (i10 == 4 && (abstractC5122a = this.f32545C) != null) {
                return abstractC5122a.mo24433v();
            }
            return null;
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            return abstractC5126e.mo24433v();
        }
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m35357v0() {
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            return abstractC5122a.mo23778f();
        }
        return false;
    }

    /* JADX INFO: renamed from: v1 */
    public void m35358v1() {
        C5490b c5490b = (C5490b) m35220a(C5490b.class);
        if (c5490b != null) {
            C5256l.m25012f().f25699b = true;
            c5490b.m26720a(true);
        }
    }

    /* JADX INFO: renamed from: w */
    public View m35359w() {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            return abstractC5124c.mo23726b();
        }
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m35360w0() {
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            return abstractC5122a.mo23701S();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return false;
        }
        enumC7268i.m38122e("RouteGuide", "出口面板为空");
        return false;
    }

    /* JADX INFO: renamed from: w1 */
    public void m35361w1() {
        m35315l(0);
        m35255b("正在计算路线");
    }

    /* JADX INFO: renamed from: x */
    public int m35362x() {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            return abstractC5124c.mo23723a();
        }
        return C7050b.m37611s() ? C7050b.m37596e() : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_width);
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m35363x0() {
        if (this.f32573v != null) {
            return (this.f32577z || m35184N0()) && this.f32573v.mo23713T();
        }
        return false;
    }

    /* JADX INFO: renamed from: x1 */
    public void m35364x1() {
        m35256b(C7080b.m37807g(C4662R.string.nsdk_string_rg_offline_to_online_text), new m());
    }

    /* JADX INFO: renamed from: y */
    public C6907q m35365y() {
        C4330h c4330hM19126a = C6784b.m34169g0().m34245v().m20786j().m19141e("RGLandGuideBelowBucketComponent").m19123a(122661).m19126a();
        if (c4330hM19126a != null) {
            return (C6907q) c4330hM19126a.m19160a("resultA");
        }
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m35366y0() {
        return this.f32577z;
    }

    /* JADX INFO: renamed from: y1 */
    public void m35367y1() {
        if (m35354u0()) {
            LogUtil.m37974e("RouteGuide", "showPickPointView --> isEnlargeOrColladaShow(): " + m35354u0());
        } else if (C4820j.m21710e()) {
            C6823s.m34780f0().m34823T();
        } else {
            C6823s.m34780f0().m34824U();
        }
    }

    /* JADX INFO: renamed from: z */
    public ViewGroup m35368z() {
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m35369z0() {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            return abstractC5124c.mo23732h();
        }
        return false;
    }

    /* JADX INFO: renamed from: z1 */
    public void m35370z1() {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            abstractC5124c.mo23734j();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m35307j(boolean z10) {
        this.f32550H = z10;
    }

    /* JADX INFO: renamed from: j */
    public void m35306j(int i10) {
        m35296h(2);
    }

    /* JADX INFO: renamed from: t */
    public void m35350t(boolean z10) {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29965b(z10);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m35316l(boolean z10) {
        this.f32546D = z10;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC4673a0[] m35317l() {
        return new InterfaceC4673a0[]{this.f32566o};
    }

    /* JADX INFO: renamed from: f */
    public void m35287f(boolean z10) {
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null && z10) {
            abstractC5124c.mo23729e();
        }
        C5490b c5490b = (C5490b) m35220a(C5490b.class);
        if (c5490b != null) {
            c5490b.m26721b(false);
        }
    }

    /* JADX INFO: renamed from: u */
    public int m35353u() {
        if (this.f32570s != null) {
            boolean zM35163G0 = m35163G0();
            InterfaceC6142b interfaceC6142b = this.f32570s;
            return zM35163G0 ? interfaceC6142b.mo29954l() : interfaceC6142b.mo29955r();
        }
        if (m35163G0()) {
            return C6901o.m36013b0();
        }
        return C6901o.m36017d0();
    }

    /* JADX INFO: renamed from: e */
    public void m35279e() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29956C();
        }
    }

    /* JADX INFO: renamed from: f */
    public C6920u m35285f(int i10) {
        C5737c c5737c = new C5737c(C6784b.m34169g0().m34226e(), this.f32555d, i10);
        C6823s.m34780f0().m34845a(c5737c);
        return c5737c;
    }

    /* JADX INFO: renamed from: e */
    public void m35282e(boolean z10) {
        C5490b c5490b = (C5490b) m35220a(C5490b.class);
        if (c5490b != null) {
            c5490b.m26720a(false);
        }
    }

    /* JADX INFO: renamed from: e */
    public C6895j m35278e(int i10) {
        return m35223a(i10, 0);
    }

    /* JADX INFO: renamed from: e */
    public void m35281e(String str) {
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23740b(str);
        }
    }

    /* JADX INFO: renamed from: r */
    public int m35341r() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            return interfaceC6142b.mo29953A();
        }
        return C6901o.m36011a0();
    }

    /* JADX INFO: renamed from: v */
    private void m35143v(boolean z10) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(2002).m19124a(Boolean.valueOf(z10)).m19126a();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m35291g(int i10) {
        C7258d c7258d = this.f32568q;
        if (c7258d != null) {
            c7258d.m38029a(i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m35290g() {
        C6473g.m31595e().m31596a();
    }

    /* JADX INFO: renamed from: i */
    public void m35302i(boolean z10) {
        InterfaceC6853a interfaceC6853a = this.f32574w;
        if (interfaceC6853a != null) {
            interfaceC6853a.mo35399a(z10);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m35300i() {
        InterfaceC7030a interfaceC7030a = this.f32567p;
        if (interfaceC7030a != null) {
            interfaceC7030a.mo37326a(3, 0, 0, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m35271d() {
        if (!C6784b.m34169g0().m34171A()) {
            C6936g.m36525g().m36526a(4);
        }
        C5978b c5978b = this.f32547E;
        if (c5978b == null || !c5978b.m29106a0()) {
            m35332o1();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m35272d(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "hideAllViews");
        }
        m35180M();
        if (i10 != 1) {
            m35192Q();
            m35322m(false);
        }
        m35213Y();
    }

    /* JADX INFO: renamed from: o */
    public int m35329o() {
        return this.f32561j;
    }

    /* JADX INFO: renamed from: m */
    public void m35322m(boolean z10) {
        C6897k c6897k = this.f32572u;
        if (c6897k != null) {
            c6897k.m35946d(z10);
        }
    }

    /* JADX INFO: renamed from: p */
    public int m35333p() {
        return this.f32564m;
    }

    /* JADX INFO: renamed from: d */
    public void m35273d(Bundle bundle) {
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo24431b((Bundle) null);
        }
    }

    /* JADX INFO: renamed from: m */
    public int m35320m() {
        int i10;
        int i11;
        ViewGroup viewGroup = this.f32562k;
        if (viewGroup == null || viewGroup.getVisibility() != 0 || (i10 = this.f32561j) == 0) {
            i10 = 0;
        }
        ViewGroup viewGroup2 = this.f32559h;
        return (viewGroup2 == null || viewGroup2.getVisibility() != 0 || (i11 = this.f32558g) == 0) ? i10 : i10 + i11;
    }

    /* JADX INFO: renamed from: d */
    public void m35275d(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGLaneInfoNewModel", "handlePortraitLargeLaneViewShow " + z10);
        }
        if (z10) {
            if (m35160F0()) {
                m35297h(true);
            }
            m35207V();
        } else {
            if (m35160F0()) {
                m35139i2();
            }
            m35297h(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m35261c() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32548F, false);
    }

    /* JADX INFO: renamed from: s */
    public int m35345s() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            return interfaceC6142b.mo29955r();
        }
        return C6901o.m36017d0();
    }

    /* JADX INFO: renamed from: c */
    public void m35266c(String str) {
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e == null || !abstractC5126e.mo23778f()) {
            return;
        }
        this.f32569r.mo23751b(str);
    }

    /* JADX INFO: renamed from: c */
    public void m35263c(int i10, boolean z10) {
        if (m35354u0()) {
            LogUtil.m37974e("RouteGuide", "showDestRecParkPoint --> isEnlargeOrColladaShow(): " + m35354u0());
            return;
        }
        C6823s.m34780f0().m34917f(i10, z10);
    }

    /* JADX INFO: renamed from: c */
    public void m35268c(boolean z10) {
        if (z10 && !m35366y0() && !m35184N0() && !m35126b2()) {
            boolean zM35354u0 = m35113X1().m35354u0();
            if (m35244a(zM35354u0)) {
                m35297h(true);
                m35207V();
            } else {
                m35139i2();
                m35297h(false);
            }
            LogUtil.m37974e("RGLaneInfoNewModel", "handleLaneLineViewShow " + zM35354u0 + SystemInfoUtil.COMMA + m35144A());
            return;
        }
        m35207V();
        m35297h(false);
    }

    /* JADX INFO: renamed from: c */
    public void m35267c(String str, InterfaceC5235c interfaceC5235c) {
        LogUtil.m37974e("RouteGuide", " showRefreshRoadProgress->");
        m35239a(str, interfaceC5235c);
        m35143v(false);
        if (C6784b.m34169g0().m34235l().m37233a() == null || !C6784b.m34169g0().m34235l().m37233a().m26498r()) {
            return;
        }
        m35312k(false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX INFO: renamed from: n */
    public int m35325n() {
        int iMo23742R;
        if (C6942m.m36610w().m36640s()) {
            AbstractC5125d abstractC5125d = this.f32571t;
            if (abstractC5125d != null) {
                iMo23742R = abstractC5125d.mo23736R();
            } else {
                iMo23742R = 0;
            }
        } else if (m35357v0()) {
            AbstractC5122a abstractC5122a = this.f32545C;
            if (abstractC5122a != null) {
                iMo23742R = abstractC5122a.mo23700R();
            } else {
                iMo23742R = 0;
            }
        } else {
            AbstractC5126e abstractC5126e = this.f32569r;
            if (abstractC5126e != null) {
                iMo23742R = abstractC5126e.mo23742R();
            } else {
                iMo23742R = 0;
            }
        }
        if (iMo23742R == 0) {
            iMo23742R = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_height);
        }
        return C6784b.m34169g0().m34244u().mo21352h() ? iMo23742R + ScreenUtil.getInstance().getStatusBarHeight(this.f32552a) : iMo23742R;
    }

    /* JADX INFO: renamed from: c */
    public void m35265c(View view) {
        LogUtil.out("RouteGuide", "setNaviPageMarginBottom");
        if (view == null || C4820j.m21710e()) {
            return;
        }
        if ((this.f32557f == null && this.f32560i == null) || this.f32556e == 2) {
            return;
        }
        view.post(new c(view));
    }

    /* JADX INFO: renamed from: c */
    public void m35264c(Bundle bundle) {
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        if (c6784bM34169g0 == null || c6784bM34169g0.m34236m() == null) {
            return;
        }
        c6784bM34169g0.m34236m().m37251g().m34703c(bundle);
    }

    /* JADX INFO: renamed from: q */
    public Bitmap m35337q() {
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b == null) {
            return null;
        }
        interfaceC6142b.mo29969d();
        return null;
    }

    /* JADX INFO: renamed from: h */
    public void m35297h(boolean z10) {
        C5978b c5978b = this.f32547E;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGEnlargeLaneLineComponent").m19123a(10003).m19124a(Boolean.valueOf(z10)).m19126a();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m35296h(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "refreshLeftBucketItemVisible: " + C7050b.m37580a(i10));
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1017).m19124a(Integer.valueOf(i10)).m19126a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35235a(InterfaceC5237d interfaceC5237d) {
        this.f32576y = interfaceC5237d;
    }

    /* JADX INFO: renamed from: a */
    public void m35230a(Configuration configuration, ViewGroup viewGroup) {
        this.f32556e = configuration.orientation;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onOrientationChanged - " + this.f32556e);
        }
        m35119a(this.f32552a, true, configuration.orientation, viewGroup);
        C5004b.m22887d().m22895a((Context) C6784b.m34169g0().m34220c(), true);
        C5952e.f28160a.m29028d();
        InterfaceC5954b interfaceC5954bM37590c = C7050b.m37590c();
        if (interfaceC5954bM37590c != null) {
            interfaceC5954bM37590c.mo28961a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35228a(Activity activity, ViewGroup viewGroup, View view, InterfaceC7030a interfaceC7030a, int i10, ViewGroup viewGroup2) {
        this.f32552a = activity;
        this.f32553b = viewGroup;
        this.f32554c = (FrameLayout) viewGroup.findViewById(C4662R.id.bnav_mapmode_container);
        this.f32567p = interfaceC7030a;
        this.f32568q = new C7258d(activity);
        this.f32575x = view;
        this.f32556e = i10;
        m35115Z1();
        m35289f1();
        m35118a(activity, i10, viewGroup2);
        m35149B1();
    }

    /* JADX INFO: renamed from: a */
    public void m35229a(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = this.f32552a.getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(C4662R.id.bnav_fragment_container, fragment);
        fragmentTransactionBeginTransaction.commit();
        C7007b.m37235b().m37238a(fragment);
    }

    /* JADX INFO: renamed from: a */
    private void m35117a(int i10, Context context) {
        if (this.f32566o == null) {
            this.f32566o = C5121a.m23683e().m23686a(this.f32555d);
        }
        AbstractC5124c abstractC5124c = this.f32566o;
        if (abstractC5124c != null) {
            abstractC5124c.mo23724a(this.f32555d, i10);
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23854a(this.f32555d, i10);
        }
        C6897k c6897k = this.f32572u;
        if (c6897k != null) {
            c6897k.mo23854a(this.f32555d, i10);
        }
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.m29961a(this.f32555d, i10);
        }
        AbstractC5125d abstractC5125d = this.f32571t;
        if (abstractC5125d != null) {
            abstractC5125d.mo23854a(this.f32555d, i10);
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23854a(this.f32555d, i10);
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23854a(this.f32555d, i10);
        }
        C6813d.m34556K().m34610a(this.f32555d, i10);
    }

    /* JADX INFO: renamed from: a */
    private void m35118a(Context context, int i10, ViewGroup viewGroup) {
        m35119a(context, false, i10, viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public void m35242a(View... viewArr) {
        m35258b(true, true, viewArr);
    }

    /* JADX INFO: renamed from: a */
    public void m35240a(boolean z10, boolean z11, View... viewArr) {
        if (viewArr != null) {
            C6854a.m35415c().m35417a(m35144A(), z10, z11, viewArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35227a(long j10) {
        LogUtil.m37974e("RouteGuide", "autoHideControlPanelView :" + j10);
        if (RouteGuideFSM.getInstance().getCurrentEvent() == null || !RouteGuideFSM.getInstance().getCurrentEvent().equals(RGFSMTable.FsmEvent.MSG_YAWING_START)) {
            if (j10 <= 0) {
                j10 = C7050b.m37579a();
            }
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32548F, false);
            C7418c.m39119a().mo39124a(this.f32548F, new C7420e(2, 0), j10);
        }
    }

    /* JADX INFO: renamed from: a */
    public ViewGroup m35219a(AbstractC6919t abstractC6919t) {
        C4330h c4330hM19126a;
        if (!(abstractC6919t instanceof C6895j) && !(abstractC6919t instanceof C6222e)) {
            c4330hM19126a = C6784b.m34169g0().m34245v().m20786j().m19141e("RGXDVoiceComponent").m19123a(2222).m19126a();
        } else {
            c4330hM19126a = C6784b.m34169g0().m34245v().m20786j().m19141e("RGBottomNotification").m19123a(4).m19126a();
        }
        if (c4330hM19126a == null) {
            return null;
        }
        return (ViewGroup) c4330hM19126a.m19161a("resultA", (Object) null);
    }

    /* JADX INFO: renamed from: k */
    public void m35310k() {
        LogUtil.m37974e("RouteGuide", "foceHideNextTurnView");
        if (this.f32570s != null && C6938i.m36542u().m36568l() && this.f32570s.mo29978z()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "强制隐藏随后逻辑(放大图)");
            }
            this.f32570s.mo29966b(8);
        }
        C5978b c5978b = this.f32547E;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGGuideFollowComponent").m19123a(10002).m19124a(Boolean.FALSE).m19126a();
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23753f(8);
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23709f(8);
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23721f(8);
        }
        C6828x.m34987a().m35332o1();
    }

    /* JADX INFO: renamed from: a */
    public ViewGroup m35218a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "getViewContails -> id=" + i10 + ", mRootViewGroup = " + this.f32555d);
        }
        RGRootViewFrameLayout rGRootViewFrameLayout = this.f32555d;
        if (rGRootViewFrameLayout == null) {
            return null;
        }
        View viewFindViewById = rGRootViewFrameLayout.findViewById(i10);
        if (viewFindViewById != null && (viewFindViewById instanceof ViewGroup)) {
            return (ViewGroup) viewFindViewById;
        }
        if (!LogUtil.LOGGABLE) {
            return null;
        }
        LogUtil.m37974e("RouteGuide", "getViewContails -> id=" + i10 + ", mRootViewGroup = " + this.f32555d + ", v = " + viewFindViewById);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m35231a(Drawable drawable, C6940k c6940k) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "updateFollowGuideData followGuideModel =" + c6940k);
        }
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29962a(drawable);
        }
        C5978b c5978b = this.f32547E;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGGuideFollowComponent").m19123a(10003).m19124a(c6940k).m19126a();
        }
        AbstractC5126e abstractC5126e = this.f32569r;
        if (abstractC5126e != null) {
            abstractC5126e.mo23750b(drawable);
        }
        AbstractC5122a abstractC5122a = this.f32545C;
        if (abstractC5122a != null) {
            abstractC5122a.mo23707b(drawable);
        }
        AbstractC5123b abstractC5123b = this.f32573v;
        if (abstractC5123b != null) {
            abstractC5123b.mo23719b(drawable);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m35312k(boolean z10) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(2016).m19124a(Boolean.valueOf(z10)).m19126a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35233a(Bundle bundle, boolean z10) {
        m35114Y1();
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            if (z10) {
                interfaceC6142b.mo29967c(bundle);
            } else {
                interfaceC6142b.m29964b(bundle);
            }
        }
        C7054f.f34366a.m37680a(C6784b.m34169g0().m34233j(), "RGJEnlargeMapService", 7340035, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m35226a(int i10, boolean z10) {
        if (m35354u0()) {
            LogUtil.m37974e("RouteGuide", "showAroundNeCsPointView --> isEnlargeOrColladaShow(): " + m35354u0());
            return;
        }
        C6823s.m34780f0().m34911e(i10, z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m35244a(boolean z10) {
        if (m35144A() == 2 && z10 && m35122a2()) {
            return true;
        }
        return z10 && m35144A() != 2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m35243a(int i10, boolean z10, int i11) {
        C6897k c6897k = this.f32572u;
        if (c6897k != null) {
            return c6897k.m35945a(i10, z10, i11);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m35258b(boolean z10, boolean z11, View... viewArr) {
        if (viewArr != null) {
            C6854a.m35415c().m35421b(m35144A(), z10, z11, viewArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35224a() {
        RGRootViewFrameLayout rGRootViewFrameLayout;
        View viewFindViewById;
        int iM35362x;
        if (m35144A() != 2 || (rGRootViewFrameLayout = this.f32555d) == null || (viewFindViewById = rGRootViewFrameLayout.findViewById(C4662R.id.bnav_rg_notification_container)) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getCurrentState())) {
            iM35362x = C6378a.f29433a.m31099d() / 2;
        } else {
            iM35362x = m35362x();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "adjustNotificationPos" + marginLayoutParams.leftMargin + ", left:" + iM35362x);
        }
        if (marginLayoutParams.leftMargin != iM35362x) {
            marginLayoutParams.leftMargin = iM35362x;
            viewFindViewById.requestLayout();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35248b() {
        LogUtil.m37974e("RouteGuide", "cancelAutoHideControlPanel :");
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32548F, false);
    }

    /* JADX INFO: renamed from: b */
    public ViewGroup m35247b(AbstractC6919t abstractC6919t) {
        C4330h c4330hM19126a;
        if (!(abstractC6919t instanceof C6895j) && !(abstractC6919t instanceof C6222e)) {
            c4330hM19126a = C6784b.m34169g0().m34245v().m20786j().m19141e("RGXDVoiceComponent").m19123a(4444).m19126a();
        } else {
            c4330hM19126a = C6784b.m34169g0().m34245v().m20786j().m19141e("RGBottomNotification").m19123a(3).m19126a();
        }
        if (c4330hM19126a == null) {
            return null;
        }
        return (ViewGroup) c4330hM19126a.m19161a("resultA", (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public C6222e m35221a(C6221d c6221d) {
        C6222e c6222e = new C6222e(C6784b.m34169g0().m34226e(), this.f32555d, c6221d);
        C6823s.m34780f0().m34840a(c6222e);
        return c6222e;
    }

    /* JADX INFO: renamed from: a */
    public C6895j m35223a(int i10, int i11) {
        C6895j c6895j = new C6895j(C6784b.m34169g0().m34226e(), this.f32555d, i10, i11);
        C6823s.m34780f0().m34843a(c6895j);
        return c6895j;
    }

    /* JADX INFO: renamed from: a */
    public C6888i m35222a(C6934e c6934e) {
        Context contextM34226e = C6784b.m34169g0().m34226e();
        if (contextM34226e == null) {
            return null;
        }
        C5735a c5735a = new C5735a(contextM34226e, this.f32555d, c6934e);
        C6823s.m34780f0().m34842a(c5735a);
        return c5735a;
    }

    /* JADX INFO: renamed from: b */
    public void m35257b(boolean z10) {
        C6897k c6897k = this.f32572u;
        if (c6897k != null) {
            c6897k.m35944a(C6828x.m34987a().m35144A(), z10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGLaneInfoNewModel", "lanelineenlarge handleLaneEnlargeShow");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public AnimatorSet m35217a(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", -ScreenUtil.getInstance().dip2px(180), LlmConfig.TEMPERATURE_MIN);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat);
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    public void m35250b(int i10, boolean z10) {
        if (m35354u0()) {
            LogUtil.m37974e("RouteGuide", "showAroundServiceAreaPointView --> isEnlargeOrColladaShow(): " + m35354u0());
            return;
        }
        C6823s.m34780f0().m34902d(i10, z10);
    }

    /* JADX INFO: renamed from: b */
    public void m35256b(String str, InterfaceC5235c interfaceC5235c) {
        LogUtil.m37974e("RouteGuide", " showOfflineToOnlineProgress->");
        m35239a(str, interfaceC5235c);
        m35142u(false);
        if (C6784b.m34169g0().m34235l().m37233a() == null || !C6784b.m34169g0().m34235l().m37233a().m26498r()) {
            return;
        }
        m35312k(false);
    }

    /* JADX INFO: renamed from: a */
    public void m35239a(String str, InterfaceC5235c interfaceC5235c) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBottomBarStatusComponent").m19123a(ErrorCode.MSP_ERROR_INVALID_PARA_VALUE).m19132b("show_type", 3).m19132b("show_text", str).m19132b("show_callback", interfaceC5235c).m19126a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35255b(String str) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBottomBarStatusComponent").m19123a(ErrorCode.MSP_ERROR_INVALID_PARA_VALUE).m19132b("show_type", 1).m19132b("show_text", str).m19132b("show_callback", new a(this, c5978bM34245v)).m19126a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35121a(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "enlargeViewVisibleChange: " + z11 + SystemInfoUtil.COMMA + z10);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1025).m19124a(Boolean.valueOf(z10)).m19131b(Boolean.valueOf(z11)).m19126a();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m35125b(C5978b c5978b) {
        C4330h c4330hM19126a = c5978b.m20786j().m19141e("RGPhoneCarBindComponent").m19123a(50100).m19126a();
        return c4330hM19126a != null && c4330hM19126a.m19165b("resultA");
    }

    /* JADX INFO: renamed from: a */
    public void m35234a(View view, int i10) {
        this.f32557f = view;
        this.f32558g = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m35238a(String str) {
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37250f().m23756a();
        }
        InterfaceC6142b interfaceC6142b = this.f32570s;
        if (interfaceC6142b != null) {
            interfaceC6142b.mo29970e();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35252b(View view) {
        this.f32563l = view;
    }

    /* JADX INFO: renamed from: b */
    public void m35253b(View view, int i10) {
        this.f32560i = view;
        this.f32561j = i10;
    }

    /* JADX INFO: renamed from: b */
    public void m35249b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "handleRecommendRouteRouteDisappear: " + i10);
        }
        if (C6954y.m36851z().f33846a && (((int) Math.pow(2.0d, C6954y.m36851z().m36874k())) & i10) != 0) {
            C6823s.m34780f0().m34857a(true, -1);
        }
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37255k().mo21323a(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35232a(Bundle bundle) {
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        if (c6784bM34169g0 == null || c6784bM34169g0.m34236m() == null) {
            return;
        }
        c6784bM34169g0.m34236m().m37251g().m34697a(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m35241a(int... iArr) {
        for (int i10 : iArr) {
            m35225a(i10, (Object) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35225a(int i10, Object obj) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "refreshRightBucketItemVisible: " + C7050b.m37580a(i10) + SystemInfoUtil.COMMA + obj);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1017).m19124a(Integer.valueOf(i10)).m19131b(obj).m19126a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35251b(Bundle bundle) {
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        if (c6784bM34169g0 == null || c6784bM34169g0.m34236m() == null) {
            return;
        }
        c6784bM34169g0.m34236m().m37251g().m34702b(bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m35254b(n nVar) {
        if (nVar != null) {
            this.f32565n.remove(nVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35236a(C5978b c5978b) {
        this.f32547E = c5978b;
    }

    /* JADX INFO: renamed from: a */
    public <T extends C5404c> T m35220a(Class<T> cls) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            return (T) c5978bM34245v.mo25969c(cls);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m35237a(n nVar) {
        if (nVar != null) {
            this.f32565n.add(nVar);
        }
    }
}
