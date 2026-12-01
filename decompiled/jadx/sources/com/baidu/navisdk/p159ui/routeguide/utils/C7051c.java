package com.baidu.navisdk.p159ui.routeguide.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.behavrules.C4466c;
import com.baidu.navisdk.behavrules.p125sp.C4504b;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.module.carlogo.control.C5009b;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.roadcondition.C5260a;
import com.baidu.navisdk.module.vmsr.C5380b;
import com.baidu.navisdk.module.vmsr.C5381c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6801b;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6819o;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6858c;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6901o;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.C6863b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.C6864c;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.p159ui.routeguide.model.C6934e;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.ugc.C7047f;
import com.baidu.navisdk.p159ui.util.AbstractC7079a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pronavi.data.model.C5461d;
import com.baidu.navisdk.pronavi.data.model.multiroute.C5471a;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.icar.p140ui.fragment.RGICarFragmentAdapterComponent;
import com.baidu.navisdk.pronavi.jmode.p144ui.DialogC5717a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6218a;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6221d;
import com.baidu.navisdk.pronavi.test.C5966a;
import com.baidu.navisdk.ugc.interaction.C6524c;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.p057b.p065d.C3573d;
import com.baidu.platform.comapi.UIMsg;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7051c {

    /* JADX INFO: renamed from: a */
    private static String f34327a = "DebugGate";

    /* JADX INFO: renamed from: m */
    private static int f34339m;

    /* JADX INFO: renamed from: q */
    public static boolean f34343q;

    /* JADX INFO: renamed from: r */
    private static List<C6888i.k> f34344r;

    /* JADX INFO: renamed from: u */
    public static AbstractC7079a f34347u;

    /* JADX INFO: renamed from: x */
    private static WeakReference<C5380b> f34350x;

    /* JADX INFO: renamed from: b */
    public static boolean f34328b = LogUtil.LOGGABLE;

    /* JADX INFO: renamed from: c */
    public static WeakReference<C7246a> f34329c = null;

    /* JADX INFO: renamed from: d */
    private static int f34330d = 0;

    /* JADX INFO: renamed from: e */
    private static int f34331e = 5;

    /* JADX INFO: renamed from: f */
    private static boolean f34332f = false;

    /* JADX INFO: renamed from: g */
    private static int f34333g = 0;

    /* JADX INFO: renamed from: h */
    private static boolean f34334h = false;

    /* JADX INFO: renamed from: i */
    private static C6901o f34335i = null;

    /* JADX INFO: renamed from: j */
    private static TextView f34336j = null;

    /* JADX INFO: renamed from: k */
    private static f3<String, InterfaceC7053e> f34337k = new f3<>();

    /* JADX INFO: renamed from: l */
    public static int f34338l = 0;

    /* JADX INFO: renamed from: n */
    private static int f34340n = 0;

    /* JADX INFO: renamed from: o */
    private static boolean f34341o = false;

    /* JADX INFO: renamed from: p */
    private static boolean f34342p = false;

    /* JADX INFO: renamed from: s */
    private static boolean f34345s = false;

    /* JADX INFO: renamed from: t */
    public static boolean f34346t = false;

    /* JADX INFO: renamed from: v */
    private static int f34348v = 0;

    /* JADX INFO: renamed from: w */
    private static AbstractC6919t.e f34349w = new c();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$a */
    public class a implements InterfaceC7053e {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$a$a, reason: collision with other inner class name */
        public class C21538a extends AbstractC7079a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int[] f34351a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21538a(a aVar, long j10, long j11, int[] iArr) {
                super(j10, j11);
                this.f34351a = iArr;
            }

            @Override // com.baidu.navisdk.p159ui.util.AbstractC7079a
            public void onFinish() {
                C7051c.f34347u.cancel();
                C7439b.m39154a(4538, 0, 0);
            }

            @Override // com.baidu.navisdk.p159ui.util.AbstractC7079a
            public void onTick(long j10) {
                int i10 = this.f34351a[0];
                if (i10 <= 0) {
                    C7051c.f34347u.cancel();
                    C7439b.m39154a(4538, 0, 0);
                } else {
                    C7439b.m39154a(4538, 1, i10);
                    int[] iArr = this.f34351a;
                    iArr[0] = iArr[0] - 40;
                }
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            int[] iArr = {1500};
            AbstractC7079a abstractC7079a = C7051c.f34347u;
            if (abstractC7079a != null) {
                abstractC7079a.cancel();
            }
            C7051c.f34347u = null;
            C21538a c21538a = new C21538a(this, 60000L, 1000L, iArr);
            C7051c.f34347u = c21538a;
            c21538a.start();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$a0 */
    public class a0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            int i10 = C7051c.f34348v % 6;
            if (i10 == 0) {
                C6828x.m34987a().m35278e(110).m35919f(true).m35928n(40).m35916c("UGC上报成功").m35921g(5000).mo23955g();
            } else if (i10 == 1) {
                C6828x.m34987a().m35278e(110).m35925k(200).m35919f(true).m35928n(40).m35916c("UGC上报成功").m35921g(5000).mo23955g();
            } else if (i10 == 2) {
                C6828x.m34987a().m35278e(110).m35925k(300).m35919f(true).m35928n(40).m35916c("UGC上报成功").m35921g(5000).mo23955g();
            } else if (i10 == 3) {
                C6823s.m34780f0().m34875b((String) null);
            } else if (i10 == 4) {
                C6828x.m34987a().m35278e(130).m35916c("点击选择3D打开车道底图").m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_rg_hd_navi_icon)).m35924j(C4662R.drawable.nsdk_common_notification_beidou_bg).m35921g(5000).mo23955g();
            } else if (i10 == 5) {
                C6851a.m35113X1().m35278e(110).m35925k(170).m35915b("lottie/nsdk_common_notification_like_anim.json").m35916c("感谢反馈，你最可爱").m35921g(5000).mo23955g();
            }
            C7051c.m37635b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$a1 */
    public class a1 implements InterfaceC7053e {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$a1$a */
        public class a extends AbstractRunnableC7425b {
            public a(a1 a1Var, String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$a1$b */
        public class b implements InterfaceC5022e {
            public b(a1 a1Var) {
            }

            @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
            /* JADX INFO: renamed from: a */
            public void mo22952a(String str) {
            }

            @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
            public void onFailed() {
            }

            @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
            public void onStart() {
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            TTSPlayerControl.stopVoiceTTSOutput();
            int iNextInt = new Random().nextInt(101) / 10;
            if (iNextInt < 2) {
                C7424a.m39135b(new a(this, "test catch crash"));
            } else if (iNextInt < 4) {
                C7439b.m39154a(4529, -12345, 0);
            } else if (iNextInt < 6) {
                new C5009b().mo22962a(C7326b.m38528d().m38534b("carLogo3DList"), new b(this), 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$a2 */
    public class a2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C5381c.m25823f().mo25815a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$a3 */
    public class a3 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4500, 3, 0);
            C7439b.m39154a(4501, 3, 99);
            C7439b.m39154a(4502, 28, UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$b */
    public class b implements InterfaceC7053e {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$b$a */
        public class a implements Runnable {
            public a(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(100000L);
                } catch (InterruptedException e10) {
                    C3573d.m15456a(e10);
                }
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            new Handler(Looper.getMainLooper()).post(new a(this));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$b0 */
    public class b0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (C7051c.f34348v == 0) {
                C7051c.m37635b();
            }
            StringBuilder sb2 = C7051c.f34348v < 10 ? new StringBuilder("0") : new StringBuilder();
            sb2.append(C7051c.f34348v);
            sb2.append("");
            String strConcat = "13".concat(sb2.toString());
            C6784b.m34169g0().m34233j().m28074a("RGVirtualHumanService", 1, strConcat);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C7051c.f34327a, "action = ".concat(strConcat));
            }
            C7051c.m37635b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$b1 */
    public class b1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4540, 1, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$b2 */
    public class b2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            TTSPlayerControl.playTTSText("嗒嗒嗒", null, 1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$b3 */
    public class b3 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4500, 4, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$c */
    public class c extends AbstractC6919t.f {
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C7051c.f34327a, "RGMMNotificationBaseView.NotificationDisplayListener - onShowWithAnim");
            }
            C6828x.m34987a().m35248b();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C7051c.f34327a, "RGMMNotificationBaseView.NotificationDisplayListener - onShowWithOutAnim");
            }
            C6828x.m34987a().m35248b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$c0 */
    public class c0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d() && enumC7268i.m38117c()) {
                boolean z10 = BNSettingManager.getBoolean(SettingParams.Key.ICAR_PHONE_SWITCH, false);
                BNSettingManager.putBoolean(SettingParams.Key.ICAR_PHONE_SWITCH, !z10);
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), (z10 ? "手机" : "车机").concat("----切换"));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$c1 */
    public class c1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (C7051c.f34341o) {
                C7439b.m39154a(4405, -1, -3456);
            } else {
                C7439b.m39154a(4405, 10, -3456);
            }
            if (EnumC7268i.PRO_NAV.m38120d()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "限速值--- ".concat(C7051c.f34341o ? "关" : "10"));
            }
            boolean unused = C7051c.f34341o = !C7051c.f34341o;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$c2 */
    public class c2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            TTSPlayerControl.playTTS("嘀嘀嘀`", 1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$c3 */
    public class c3 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            boolean unused = C7051c.f34345s = !C7051c.f34345s;
            if (C7051c.f34345s) {
                C5254j.m24998g().m25008d(true);
                C6784b.m34169g0().m34245v().m20786j().m19141e("RGBucketGroupComponent").m19123a(2661).m19124a((Object) 2).m19131b((Object) 100).m19126a();
            } else {
                C5254j.m24998g().m25008d(false);
                C6784b.m34169g0().m34245v().m20786j().m19141e("RGBucketGroupComponent").m19123a(2661).m19126a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$d */
    public class d extends C6920u.l {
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
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$d0 */
    public class d0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            boolean zM23105a = C5032a.m23099b().m23105a("is_close_3d_guide_panel", false);
            C5032a.m23099b().m23115c("is_close_3d_guide_panel", !zM23105a);
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), (zM23105a ? "展示" : "关闭").concat("--3D诱导面板--下次导航"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$d1 */
    public class d1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (C7051c.f34341o) {
                C7439b.m39154a(4405, -1, -3456);
            } else {
                C7439b.m39154a(4405, 10, 40);
            }
            if (EnumC7268i.PRO_NAV.m38120d()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "限速值--- ".concat(C7051c.f34341o ? "关" : "10"));
            }
            boolean unused = C7051c.f34341o = !C7051c.f34341o;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$d2 */
    public class d2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                C6929b0.f33536D = !C6929b0.f33536D;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$d3 */
    public class d3 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            throw new IllegalStateException("主动抛出Crash，提供给QA测试使用");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$e */
    public class e extends C6920u.l {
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
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$e0 */
    public class e0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.m37623H();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$e1 */
    public class e1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C5966a.f28176c.m29049a().m29048a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$e2 */
    public class e2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4172, 14, 100);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$e3 */
    public class e3 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6221d c6221d = new C6221d();
            c6221d.m30369a("测试一下哈哈哈");
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C6218a("存在", ""));
            arrayList.add(new C6218a("不存在", ""));
            c6221d.m30370a(arrayList);
            c6221d.m30371a(true);
            c6221d.m30366a(5000);
            C6851a.m35113X1().m35221a(c6221d).mo23955g();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$f */
    public class f extends C6920u.l {
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            LogUtil.m37974e(C7051c.f34327a, "showFirstYawingFailedView-> onCancelBtnClick");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            LogUtil.m37974e(C7051c.f34327a, "showFirstYawingFailedView --> click confirm btn");
            BNRouteGuider.getInstance().refreshRoute(3);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$f0 */
    public class f0 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f34352a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Button f34353b;

        public f0(ViewGroup viewGroup, Button button) {
            this.f34352a = viewGroup;
            this.f34353b = button;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int visibility = this.f34352a.getVisibility();
            ViewGroup viewGroup = this.f34352a;
            if (visibility == 8) {
                viewGroup.setVisibility(0);
                this.f34353b.setText("Debug收起");
            } else {
                viewGroup.setVisibility(8);
                this.f34353b.setText("Debug");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$f1 */
    public class f1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6885j.f32892d = !C6885j.f32892d;
            if (EnumC7268i.PRO_NAV.m38120d()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "高速看板名称超长测试--- ".concat(C6885j.f32892d ? "开" : "关"));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$f2 */
    public class f2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            boolean z10 = C6819o.f32348a;
            C6819o.f32348a = !z10;
            if (EnumC7268i.PRO_NAV.m38120d()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "车道线--- ".concat(!z10 ? "开" : "关"));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$f3 */
    public static class f3<StringT, DebugLogicT> extends HashMap {

        /* JADX INFO: renamed from: a */
        ArrayList<String> f34354a = new ArrayList<>();

        /* JADX INFO: renamed from: a */
        public Object m37670a(String str, Object obj) {
            if (str != null && !this.f34354a.contains(str)) {
                this.f34354a.add(str);
            }
            return super.put(str, obj);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$g */
    public class g extends C6920u.l {
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C6823s.m34780f0().m34916f(103);
            C6784b.m34169g0().m34244u().m37279p();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C6823s.m34780f0().m34916f(103);
            C6784b.m34169g0().m34244u().m37279p();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$g0 */
    public class g0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4219, 5, 121212);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$g1 */
    public class g1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            int i10 = C7051c.f34340n % 4;
            C7051c.m37665v();
            if (i10 == 3) {
                i10 = 2;
            }
            C7439b.m39154a(4483, i10, -3456);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$g2 */
    public class g2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6949t.f33772v = !C6949t.f33772v;
            if (EnumC7268i.PRO_NAV.m38120d()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "极端天气面板--- ".concat(C6949t.f33772v ? "开" : "关"));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$h */
    public class h implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            C7439b.m39154a(4172, 7, 100);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$h0 */
    public class h0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C4665a.m20958c().m20961b().startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), 4109);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$h1 */
    public class h1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4444, 0, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$h2 */
    public class h2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            BNRoutePlaner.getInstance().f21913j = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$i */
    public class i implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            C7439b.m39154a(4445, C7051c.f34331e, -113);
            if (C7051c.f34331e == 5) {
                int unused = C7051c.f34331e = 1;
                return;
            }
            if (C7051c.f34331e == 1) {
                int unused2 = C7051c.f34331e = 2;
                return;
            }
            if (C7051c.f34331e == 2) {
                int unused3 = C7051c.f34331e = 3;
                return;
            }
            if (C7051c.f34331e == 3) {
                int unused4 = C7051c.f34331e = 4;
            } else if (C7051c.f34331e == 4) {
                int unused5 = C7051c.f34331e = 0;
            } else if (C7051c.f34331e == 0) {
                int unused6 = C7051c.f34331e = 5;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$i1 */
    public class i1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7051c.m37637b(NavigationLuaField.NAVI_LUA_NPC_CLOSE));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$i2 */
    public class i2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4473, 2, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$j */
    public class j implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            C7439b.m39154a(4420, C7051c.f34330d % 2 == 0 ? 1 : 2, 7);
            C7051c.m37660q();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$j1 */
    public class j1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7051c.m37637b("all_scene"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$k */
    public class k implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7051c.m37669z();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$k0 */
    public class k0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            boolean unused = C7051c.f34342p = !C7051c.f34342p;
            if (C7051c.f34329c.get() == null || !(C7051c.f34329c.get() instanceof C5978b)) {
                return;
            }
            C7051c.f34329c.get().m20786j().m19141e("RGParkingTipComponent").m19123a(C7051c.f34342p ? 10001 : 10002).m19126a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$k1 */
    public class k1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.m37618C();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$k2 */
    public class k2 implements InterfaceC7053e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f34357a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f34358b;

        public k2(Context context, ViewGroup viewGroup) {
            this.f34357a = context;
            this.f34358b = viewGroup;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6828x.m34987a().m35323m0();
            int i10 = C7051c.f34333g % 3;
            if (C7051c.f34335i == null) {
                C6901o unused = C7051c.f34335i = new C6901o(this.f34357a, this.f34358b, null);
            }
            if (i10 == 0) {
                C7051c.f34335i.mo23955g();
                C7051c.f34335i.m36048b("第一次，还没想好测啥");
            } else if (i10 == 1) {
                C7051c.f34335i.mo23955g();
                C7051c.f34335i.m36048b("长长长长长长长长长得不得了");
            } else if (i10 == 2) {
                C7051c.f34335i.mo29973i();
                C6828x.m34987a().m35167H1();
            }
            C7051c.m37652i();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$l */
    public class l implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (EnumC7268i.PRO_NAV.m38117c() && LogUtil.LOGGABLE) {
                C7051c.f34343q = true;
                if (BNCommSettingManager.getInstance().getSettingBoolean(SettingParams.Key.NAVI_DEBUG_DIGITAL_USE_PNG, false)) {
                    BNCommSettingManager.getInstance().setNaviDebugDigitalUsePng(false);
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "切换数字人或重进导航后---使用动态图");
                } else {
                    BNCommSettingManager.getInstance().setNaviDebugDigitalUsePng(true);
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "切换数字人或重进导航后---使用静态图");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$l0 */
    public class l0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4420, 4, 7);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$l1 */
    public class l1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            int iRandom = (int) (Math.random() * 10.0d);
            if (iRandom > 8) {
                C6828x.m34987a().m35278e(110).m35919f(true).m35928n(40).m35916c("UGC上报成功").m35921g(5000).mo23955g();
            } else if (iRandom > 6) {
                C6823s.m34780f0().m34851a("通知型消息");
            } else {
                C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_route_result_yawing_success), true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$l2 */
    public class l2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (C7051c.f34332f) {
                C6851a.m35113X1().m35203T1();
            } else {
                C6851a.m35113X1().m35206U1();
            }
            boolean unused = C7051c.f34332f = !C7051c.f34332f;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$m */
    public class m implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.f34346t = true;
            C7439b.m39154a(4537, 1, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$m0 */
    public class m0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            boolean zIsShowHighSpeedPanel = BNCommSettingManager.getInstance().isShowHighSpeedPanel();
            boolean z10 = !zIsShowHighSpeedPanel;
            if (zIsShowHighSpeedPanel) {
                C6784b.m34169g0().m34245v().m20786j().m19141e("RGBucketGroupComponent").m19123a(UIMsg.MsgDefine.MSG_ONLINE_UPDATA).m19126a();
            } else if (C6784b.m34169g0().m34235l().m37233a() != null && C6784b.m34169g0().m34235l().m37233a().m26498r()) {
                C6784b.m34169g0().m34245v().m20786j().m19141e("RGBucketGroupComponent").m19123a(2011).m19126a();
            }
            BNCommSettingManager.getInstance().putIsShowHighSpeedPanel(z10);
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), (!zIsShowHighSpeedPanel ? "展示" : "隐藏").concat("---高速面板"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$m1 */
    public class m1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4540, 2, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$m2 */
    public class m2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d() && enumC7268i.m38123e()) {
                C5260a.f25707f = !C5260a.f25707f;
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "路况条--- ".concat(C5260a.f25707f ? "开" : "关"));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$n */
    public class n implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.f34346t = false;
            C7439b.m39154a(4537, 0, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$n0 */
    public class n0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (C7051c.f34348v > 7) {
                int unused = C7051c.f34348v = 0;
            }
            if (C7051c.f34348v == 0) {
                C7439b.m39154a(4500, 1, 2251);
            } else if (C7051c.f34348v == 1) {
                C7439b.m39154a(4500, 3, 0);
                C7439b.m39154a(4501, 3, 99);
                C7439b.m39154a(4502, 20, 100);
            } else if (C7051c.f34348v == 2) {
                C7439b.m39154a(4501, 3, 0);
            } else if (C7051c.f34348v == 3) {
                C7439b.m39154a(4501, 4, 10);
            } else if (C7051c.f34348v == 4) {
                C7439b.m39154a(4501, 2, 9);
            } else if (C7051c.f34348v == 5) {
                C7439b.m39154a(4500, 4, 0);
            } else if (C7051c.f34348v == 6) {
                C7439b.m39154a(4500, 2, 2251);
            }
            C7051c.m37635b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$n1 */
    public class n1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.m37622G();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$n2 */
    public class n2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d() && enumC7268i.m38123e()) {
                int i10 = C7051c.f34338l + 1;
                C7051c.f34338l = i10;
                C7051c.f34338l = i10 % 5;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$o */
    public class o implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4527, 2, 2251);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$o0 */
    public class o0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            Bundle bundle = new Bundle();
            bundle.putInt("key_type_show_views", 9);
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$o1 */
    public class o1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (EnumC7268i.PRO_NAV.m38117c()) {
                List unused = C7051c.f34344r = new ArrayList();
                C7051c.f34344r.add(new C6888i.k("左侧车道"));
                C7051c.f34344r.add(new C6888i.k("右侧车道"));
                C7051c.f34344r.add(new C6888i.k("中间车道"));
                C7051c.f34344r.add(new C6888i.k("不存在"));
                C6823s.m34780f0().m34894c(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$o2 */
    public class o2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            new DialogC5717a(C4665a.m20958c().m20961b()).show();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$p */
    public class p implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4530, 1, -100);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$p0 */
    public class p0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            BNMapController.getInstance().setACEParkViewMode(C7051c.f34339m);
            if (C7051c.f34339m == 1) {
                int unused = C7051c.f34339m = 2;
            } else {
                int unused2 = C7051c.f34339m = 1;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$p1 */
    public class p1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6815k.m34664g().m34667a(new C6858c(null));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$p2 */
    public class p2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d() && enumC7268i.m38123e()) {
                boolean unused = C7051c.f34334h = !C7051c.f34334h;
                C7439b.m39154a(4621, C7051c.f34334h ? 1 : 0, 10001);
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "高精导航--- ".concat(C7051c.f34334h ? "开" : "关"));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$q */
    public class q implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6784b.m34169g0().m34223d().m28796n();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$q0 */
    public class q0 implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$q1 */
    public class q1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.m37618C();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$q2 */
    public class q2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d() && enumC7268i.m38123e()) {
                C6828x.m34987a().m35262c(!C6929b0.m36405D().m36453v() ? 1 : 0);
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "驶出诱导面板--- ".concat(C6929b0.m36405D().m36453v() ? "开" : "关"));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$r */
    public class r implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6828x.m34987a().m35285f(145).m36277a("目的地已暂停营业，请谨慎前往").m36287c("知道了").m36311o(300).m36290e(30000).m36294f(true).m36302j(true).mo23955g();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$r0 */
    public class r0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4504, 1, -3456);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$r1 */
    public class r1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.m37617B();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$r2 */
    public class r2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d() && enumC7268i.m38123e()) {
                C6801b.m34390e().m34402a("前方存在事故吗？", "12345", 127, (C6888i) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$s */
    public class s implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4527, 2, 2251);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$s0 */
    public class s0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6805f.f32242a.m34437b(null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$s1 */
    public class s1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.m37619D();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$s2 */
    public class s2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d() && enumC7268i.m38123e()) {
                C6801b.m34390e().m34399a(5016, "110", -1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$t */
    public class t implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C5471a c5471a = (C5471a) C6784b.m34169g0().m34233j().m25951b(C5471a.class);
            c5471a.m26527a(true);
            c5471a.m26526a("测试文案");
            c5471a.m26525a(2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$t0 */
    public class t0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            int i10 = C7051c.f34340n % 2;
            C7051c.m37665v();
            C7439b.m39154a(4623, i10, -3456);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$t1 */
    public class t1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C5254j.m24998g().m25008d(false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$t2 */
    public class t2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            BNSettingManager.putBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, !BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false));
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "屏蔽问询频次限制开关--- ".concat(BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false) ? "开" : "关"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$u */
    public class u implements C7052d.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7052d f34359a;

        public u(C7052d c7052d) {
            this.f34359a = c7052d;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.utils.C7052d.b
        /* JADX INFO: renamed from: a */
        public void mo28843a(View view, int i10) {
            this.f34359a.m37672a().get(this.f34359a.m37675b().get(i10)).mo28844a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$u0 */
    public class u0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4446, 0, -3456);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$u1 */
    public class u1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7051c.m37616A();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$u2 */
    public class u2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7047f c7047fM37564a = C7047f.m37564a(C4665a.m20958c().m20959a());
            c7047fM37564a.m37566a(c7047fM37564a.m37565a(128));
            TipTool.onCreateToastDialog(C7051c.f34329c.get().mo20781e(), "已删除panelSp");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$v */
    public class v implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C5471a c5471a = (C5471a) C6784b.m34169g0().m34233j().m25951b(C5471a.class);
            c5471a.m26527a(true);
            c5471a.m26526a("测试文案");
            c5471a.m26525a(1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$v0 */
    public class v0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C5543m c5543m;
            C6946q value;
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v == null || (c5543m = (C5543m) c5978bM34245v.mo25969c(C5543m.class)) == null || (value = c5543m.m27006i().getValue()) == null) {
                return;
            }
            if (value.m36756g() == 0) {
                value.m36757g(1);
            } else {
                value.m36757g(0);
            }
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "车道线云控--- " + value.m36756g());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$v1 */
    public class v1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
            InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
            if (interfaceC4724iMo21247B != null) {
                interfaceC4724iMo21247B.mo21305o();
                interfaceC4724iMo21247B.mo21302l();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$v2 */
    public class v2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C4355a.m19359a(C4665a.m20958c().m20959a()).m19368f("ugc_common_verify");
            TipTool.onCreateToastDialog(C7051c.f34329c.get().mo20781e(), "已删除voiceSp");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$w */
    public class w implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C5461d c5461d = (C5461d) C6784b.m34169g0().m34233j().m25951b(C5461d.class);
            c5461d.m26424a("延安东路立交桥");
            c5461d.m26428b(40);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$w0 */
    public class w0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (BNSettingManager.isArRecordEnable()) {
                BNSettingManager.setArRecord(false);
            } else {
                BNSettingManager.setArRecord(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$w1 */
    public class w1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            Context contextM20959a = C4665a.m20958c().m20959a();
            C7361c.m38661l().mo38676i();
            C7369k.m38753r().m38770n();
            C7361c.m38661l().mo38670a(contextM20959a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$w2 */
    public class w2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4505, 1, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$x */
    public class x implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6784b.m34169g0().m34237n().m21318a(RGICarFragmentAdapterComponent.f27328u.m27547d());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$x0 */
    public class x0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (BNSettingManager.isArMockEnable()) {
                BNSettingManager.setArMock(false);
            } else {
                BNSettingManager.setArMock(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$x1 */
    public class x1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4473, 1, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$x2 */
    public class x2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (C6813d.m34556K().m34633l()) {
                C7439b.m39154a(4481, 0, 0);
            } else {
                C7439b.m39154a(4481, 1, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$y */
    public class y implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6784b.m34169g0().m34237n().m21320b(RGICarFragmentAdapterComponent.f27328u.m27547d());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$y0 */
    public class y0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6932d.f33571e = !C6932d.f33571e;
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "充电站提示条--- ".concat(C6932d.f33571e ? "开" : "关"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$y1 */
    public class y1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$y2 */
    public class y2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4432, -11110, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$z */
    public class z implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6784b.m34169g0().m34237n().m21322c(RGICarFragmentAdapterComponent.f27328u.m27547d());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$z0 */
    public class z0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4432, 10, -3456);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$z1 */
    public class z1 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$z2 */
    public class z2 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C7439b.m39154a(4500, 3, 0);
            C7439b.m39154a(4501, 3, 99);
            C7439b.m39154a(4502, 20, 78);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static void m37616A() {
        C7282p.m38198d().m38199a().postDelayed(new j(), 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static void m37617B() {
        C7282p.m38198d().m38199a().postDelayed(new h(), 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static void m37618C() {
        C7282p.m38198d().m38199a().postDelayed(new i(), 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static void m37619D() {
        C6864c c6864cM35584a = C6864c.m35584a(BNRouteGuider.getInstance().getDestRecommendInfo(), true);
        BNRoutePlaner.getInstance().m20363o();
        C6828x.m34987a().m35269c0();
        BNRouteGuider.getInstance().stopRouteGuide();
        C6741d.m33915k().m33933i();
        C5231f.m24805o().mo24789h();
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.Voice)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.VOICE_STATE_EXIT);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENTER_ARRIVE_DEST);
        C6828x.m34987a().m35216Z0();
        C6524c.m32484a().m32504a(2);
        BNRoutePlaner.getInstance().m20368q(10);
        C6815k.m34664g().m34667a(new C6863b(C6784b.m34169g0().m34226e(), c6864cM35584a, C6784b.m34169g0().m34177G()));
    }

    /* JADX INFO: renamed from: E */
    public static void m37620E() {
        C5380b c5380b;
        WeakReference<C5380b> weakReference = f34350x;
        if (weakReference == null || (c5380b = weakReference.get()) == null) {
            return;
        }
        c5380b.hide();
    }

    /* JADX INFO: renamed from: F */
    public static void m37621F() {
        WeakReference<C5380b> weakReference = f34350x;
        C5380b c5380b = weakReference == null ? null : weakReference.get();
        if (c5380b == null) {
            c5380b = new C5380b(C6784b.m34169g0().m34220c());
            f34350x = new WeakReference<>(c5380b);
        }
        c5380b.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static void m37622G() {
        int iRandom = (int) (Math.random() * 10.0d);
        if (iRandom > 6) {
            C6828x.m34987a().m35285f(115).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_scenic_broadcast)).m36311o(100).m36290e(20000).m36277a("播报景区简介将暂停导航播报，仅播提示音").m36303k(2).m36282b((CharSequence) "点击播放开始播报终点景区介绍").m36287c("开始播放").m36283b("取消").m36276a(new d()).mo23955g();
        } else if (iRandom > 3) {
            C6828x.m34987a().m35285f(115).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_scenic_broadcast)).m36311o(100).m36290e(20000).m36277a("播报景区简介将暂停导航播报，仅播提示音").m36303k(2).m36282b((CharSequence) "点击播放开始播报终点景区介绍").m36287c("退出导航").m36291e("完善上报").m36283b("取消").m36276a(new e()).mo23955g();
        } else {
            C6823s.m34780f0().m34832a(new f()).mo23955g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static void m37623H() {
        C6828x.m34987a().m35285f(107).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_type_default_trafic_accident)).m36311o(100).m36290e(10000).m36277a("花港路发生事故").m36303k(1).m36282b((CharSequence) "用户上报，发生事故").m36287c("查看详情").m36283b("取消").m36298h(true).m36314p(true).m36276a(new g()).mo35843a(f34349w).mo23955g();
    }

    /* JADX INFO: renamed from: a */
    private static void m37630a(Context context, ViewGroup viewGroup, int[] iArr) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
        }
        f34337k.m37670a("进入地库", new b1());
        f34337k.m37670a("出地库", new m1());
        f34337k.m37670a("进入隧道", new x1());
        f34337k.m37670a("出隧道", new i2());
        f34337k.m37670a("屏蔽问询频次限制", new t2());
        f34337k.m37670a("轻反馈面板", new e3());
        f34337k.m37670a("隧道倒计时", new a());
        f34337k.m37670a("数字人动态图与静态图切换", new l());
        f34337k.m37670a("进入智慧高速", new m());
        f34337k.m37670a("退出智慧高速", new n());
        f34337k.m37670a("横竖屏切换", new o());
        f34337k.m37670a("蓝牙弹框", new p());
        f34337k.m37670a("大小屏上层UI切换", new q());
        f34337k.m37670a("暂停营业", new r());
        f34337k.m37670a("进入探索态引擎消息", new s());
        f34337k.m37670a("有2条更优路线", new t());
        f34337k.m37670a("有1条更优路线", new v());
        f34337k.m37670a("当前路名测试", new w());
        f34337k.m37670a("测试webview1", new x());
        f34337k.m37670a("测试webview2", new y());
        f34337k.m37670a("测试webview3", new z());
        f34337k.m37670a("通知型消息六种ui样式", new a0());
        f34337k.m37670a("数字人动作调试", new b0());
        f34337k.m37670a("车机和手机切换", new c0());
        f34337k.m37670a("关闭3D诱导面板", new d0());
        f34337k.m37670a("ugc事件通知交互面板", new e0());
        f34337k.m37670a("按钮集外露部分触发（桥上桥下主路）", new g0());
        f34337k.m37670a("TrackMock", new h0());
        f34337k.m37670a("解耦大小面板ui", new i0());
        f34337k.m37670a("无按钮小面板", new j0());
        f34337k.m37670a("智能停车面板", new k0());
        f34337k.m37670a("旧验证链路", new l0());
        f34337k.m37670a("高速看板展示隐藏", new m0());
        f34337k.m37670a("智能交通变！", new n0());
        f34337k.m37670a("强推智能停车", new o0());
        f34337k.m37670a("切换地图视角", new p0());
        f34337k.m37670a("临近停车场", new r0());
        f34337k.m37670a("智能终点页", new s0());
        f34337k.m37670a("普通路车道级", new t0());
        f34337k.m37670a("SessionInvalid", new u0());
        f34337k.m37670a("车道线云控", new v0());
        f34337k.m37670a("记录AR", new w0());
        f34337k.m37670a("MockAR", new x0());
        if (C6784b.m34169g0().m34181K()) {
            f34337k.m37670a("充电站提示条开关", new y0());
        }
        f34337k.m37670a("主线改变消息", new z0());
        if (m37634a(iArr, 1)) {
            f34337k.m37670a("crash", new a1());
        }
        f34337k.m37670a("限速值10开关", new c1());
        f34337k.m37670a("限速值10、强限速值40开关", new d1());
        f34337k.m37670a("区间测速开关", new e1());
        f34337k.m37670a("高速看板名称超长测试", new f1());
        f34337k.m37670a("车道级导航", new g1());
        f34337k.m37670a("护航提示", new h1());
        f34337k.m37670a("关闭车道级", new i1());
        f34337k.m37670a("全屏车道级", new j1());
        f34337k.m37670a("测试VDR", new k1());
        f34337k.m37670a("通知型消息", new l1());
        f34337k.m37670a("操作面板", new n1());
        f34337k.m37670a("选择型面板", new o1());
        f34337k.m37670a("Show Card", new p1());
        f34337k.m37670a("VDR", new q1());
        if (m37634a(iArr, 2)) {
            f34337k.m37670a("show route", new r1());
            if (m37634a(iArr, 7)) {
                f34337k.m37670a("到达目的地", new s1());
            }
            f34337k.m37670a("ugc no route", new t1());
            f34337k.m37670a("dynamicUgcEvent", new u1());
        }
        f34337k.m37670a("重启GPS", new v1());
        f34337k.m37670a("重启GPS-2", new w1());
        if (m37634a(iArr, 4)) {
            f34337k.m37670a("simpleGuide", new y1());
        }
        f34337k.m37670a("测试测试ugc频次频次", new z1());
        if (m37634a(iArr, 6)) {
            f34337k.m37670a("debug_卫星定位", new a2());
        }
        if (m37634a(iArr, 8)) {
            f34337k.m37670a("嗒嗒嗒", new b2());
        }
        f34337k.m37670a("嘀嘀嘀", new c2());
        f34337k.m37670a("诱导路名折行", new d2());
        f34337k.m37670a("事故面板弹出", new e2());
        f34337k.m37670a("车道线", new f2());
        f34337k.m37670a("极端天气面板", new g2());
        f34337k.m37670a("IndoorParkLoc", new h2());
        f34337k.m37670a("测试拥堵面板UI", new j2(context));
        f34337k.m37670a("放大图UI查看", new k2(context, viewGroup));
        f34337k.m37670a("放大图关闭开启接口测试", new l2());
        f34337k.m37670a("路况条", new m2());
        f34337k.m37670a("路况条-避开", new n2());
        f34337k.m37670a("名称设置dialog", new o2());
        f34337k.m37670a("高精导航", new p2());
        f34337k.m37670a("驶出诱导面板", new q2());
        f34337k.m37670a("纯语音上报", new r2());
        f34337k.m37670a("诱导面板", new s2());
        f34337k.m37670a("removePanel", new u2());
        f34337k.m37670a("removeVoice", new v2());
        f34337k.m37670a("上层UI进入一图导航模式", new w2());
        f34337k.m37670a("进入室内停车位导航", new x2());
        f34337k.m37670a("行驶主线发生改变", new y2());
        f34337k.m37670a("绿波 20 - 40", new z2());
        f34337k.m37670a("绿波 20 - 100", new a3());
        f34337k.m37670a("退出绿波", new b3());
        f34337k.m37670a("货车避让提示面板", new c3());
        f34337k.m37670a("抛个Crash", new d3());
        f34337k.m37670a("抛个ANR", new b());
    }

    /* JADX INFO: renamed from: b */
    public static String m37638b(List<C6888i.k> list) {
        List<C6888i.k> list2 = f34344r;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        list.addAll(f34344r);
        f34344r = null;
        return "事故发生在哪侧车道哪侧车道哪侧车道？";
    }

    /* JADX INFO: renamed from: d */
    public static void m37644d(int i10) {
        TextView textView = f34336j;
        if (textView != null) {
            textView.setText("发热等级: " + i10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m37652i() {
        int i10 = f34333g;
        f34333g = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ int m37660q() {
        int i10 = f34330d;
        f34330d = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ int m37665v() {
        int i10 = f34340n;
        f34340n = i10 + 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static void m37669z() {
        C4504b.m19856a(C4665a.m20958c().m20959a()).m19857a();
        for (InterfaceC4501c interfaceC4501c : C4466c.m19769c().m19774b()) {
            interfaceC4501c.mo19826a(InterfaceC4501c.a.TIME_DIFF);
            interfaceC4501c.mo19826a(InterfaceC4501c.a.BY_SCENESET);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m37647e(int i10) {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$i0 */
    public class i0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            if (C7051c.f34348v >= 8) {
                int unused = C7051c.f34348v = 1;
            }
            ArrayList arrayList = new ArrayList();
            if (C7051c.f34348v < 4) {
                for (int i10 = 0; i10 < C7051c.f34348v; i10++) {
                    arrayList.add(new C6888i.k("测试" + i10));
                }
            } else {
                for (int i11 = C7051c.f34348v; i11 < 8; i11++) {
                    arrayList.add(new C6888i.k("测试" + i11));
                }
            }
            C6828x.m34987a().m35222a(new C6934e().m36507c(C7051c.f34348v >= 4 ? 2 : 1).m36497a(5000).m36505b(true).m36508c("测试测试测试很长很长很长很长很长长长长长长长").m36501a(arrayList).m36498a(new a(this))).mo23955g();
            C7051c.m37635b();
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$i0$a */
        public class a implements C6888i.l {
            public a(i0 i0Var) {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: a */
            public void mo34344a() {
                C6823s.m34780f0().m34886c(1);
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: b */
            public void mo34346b() {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: a */
            public void mo34345a(int i10, C6888i.k kVar) {
                kVar.m35852c();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$j0 */
    public class j0 implements InterfaceC7053e {
        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            C6828x.m34987a().m35222a(new C6934e().m36507c(1).m36497a(15000).m36505b(false).m36501a(new ArrayList()).m36508c("测试测试测试很长很长很长很长很长长长长长长长").m36498a(new a(this))).mo23955g();
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$j0$a */
        public class a implements C6888i.l {
            public a(j0 j0Var) {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: a */
            public void mo34344a() {
                C6823s.m34780f0().m34886c(1);
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: b */
            public void mo34346b() {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: a */
            public void mo34345a(int i10, C6888i.k kVar) {
                kVar.m35852c();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$j2 */
    public class j2 implements InterfaceC7053e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f34355a;

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$j2$b */
        public class b extends AbstractC6919t.f {
            public b(j2 j2Var) {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
            /* JADX INFO: renamed from: a */
            public void mo34407a() {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
            /* JADX INFO: renamed from: b */
            public void mo34275b() {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
            /* JADX INFO: renamed from: c */
            public void mo34276c() {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
            /* JADX INFO: renamed from: d */
            public void mo34408d() {
            }
        }

        public j2(Context context) {
            this.f34355a = context;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.utils.InterfaceC7053e
        /* JADX INFO: renamed from: a */
        public void mo28844a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C6888i.k(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_type_default_dangerous), (String) null, "正常"));
            C6888i c6888iM35222a = C6828x.m34987a().m35222a(new C6934e().m36507c(2).m36497a(10000).m36508c("测试拥堵面板UI").m36501a(arrayList).m36498a(new a()));
            c6888iM35222a.mo35843a((AbstractC6919t.e) new b(this));
            c6888iM35222a.mo23955g();
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.c$j2$a */
        public class a implements C6888i.l {
            public a() {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: a */
            public void mo34345a(int i10, C6888i.k kVar) {
                TipTool.onCreateToastDialog(j2.this.f34355a, "点击了" + i10);
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: b */
            public void mo34346b() {
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
            /* JADX INFO: renamed from: a */
            public void mo34344a() {
                C6823s.m34780f0().m34886c(108);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m37637b(String str) {
        if (TextUtils.isEmpty(null)) {
            return "当前路段暂不支持，请稍后再试";
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m37635b() {
        int i10 = f34348v;
        f34348v = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static void m37629a(Activity activity, ViewGroup viewGroup, int... iArr) {
        if (f34328b && viewGroup != null) {
            ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.open_the_door_for_me);
            if (viewStub == null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(f34327a, "debug: stub == null");
                    return;
                }
                return;
            }
            viewStub.inflate();
            Button button = (Button) viewGroup.findViewById(C4662R.id.debug_gate_btn);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(C4662R.id.debug_gate_layout);
            m37630a((Context) activity, viewGroup, iArr);
            RecyclerView recyclerView = (RecyclerView) viewGroup.findViewById(C4662R.id.debug_recyclerview);
            C7052d c7052d = new C7052d(f34337k);
            recyclerView.setAdapter(c7052d);
            recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
            c7052d.m37673a(new u(c7052d));
            button.setOnClickListener(new f0(viewGroup2, button));
            if (m37634a(iArr, 3)) {
                TextView textView = (TextView) viewGroup.findViewById(C4662R.id.open_the_door);
                textView.setVisibility(f34328b ? 0 : 8);
                textView.setOnClickListener(new q0());
            }
            if (m37634a(iArr, 11)) {
                m37631a(viewGroup);
            }
            f34336j = (TextView) viewGroup.findViewById(C4662R.id.hot_level);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37632a(C7246a c7246a) {
        f34329c = new WeakReference<>(c7246a);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m37634a(int[] iArr, int i10) {
        if (i10 == 0) {
            return true;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static void m37631a(ViewGroup viewGroup) {
        TextView textView = (TextView) viewGroup.findViewById(C4662R.id.voice_aidResponse);
        textView.setVisibility(f34328b ? 0 : 8);
        textView.setOnClickListener(new k());
    }
}
