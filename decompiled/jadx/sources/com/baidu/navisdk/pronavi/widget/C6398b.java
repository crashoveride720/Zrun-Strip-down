package com.baidu.navisdk.pronavi.widget;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6955z;
import com.baidu.navisdk.p159ui.routeguide.subview.widget.BNAudioPlayView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6084a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20232n;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6398b {

    /* JADX INFO: renamed from: a */
    private final C5978b f29521a;

    /* JADX INFO: renamed from: b */
    private final int f29522b;

    /* JADX INFO: renamed from: c */
    private final boolean f29523c;

    /* JADX INFO: renamed from: d */
    private View f29524d;

    /* JADX INFO: renamed from: e */
    private BNAudioPlayView f29525e;

    /* JADX INFO: renamed from: f */
    private TextView f29526f;

    /* JADX INFO: renamed from: g */
    private boolean f29527g;

    /* JADX INFO: renamed from: h */
    private boolean f29528h;

    /* JADX INFO: renamed from: i */
    private long f29529i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f29530j;

    /* JADX INFO: renamed from: k */
    private boolean f29531k;

    /* JADX INFO: renamed from: l */
    private int f29532l;

    /* JADX INFO: renamed from: m */
    private final TTSPlayerControl.InterfaceC4615d f29533m;

    /* JADX INFO: renamed from: n */
    private final AbstractC7421f<String, String> f29534n;

    /* JADX INFO: renamed from: o */
    private final TTSPlayerControl.InterfaceC4617f f29535o;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.b$b */
    public static final class b extends AbstractC7421f<String, String> {
        public b() {
            super("scenic_cast_prepare", null);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "scenic_cast_prepare timeout");
            }
            C6398b.this.f29531k = false;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.b$d */
    public static final class d extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f29538a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Runnable runnable) {
            super(str, null);
            this.f29538a = runnable;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            this.f29538a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.b$e */
    public static final class e extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f29539a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Runnable runnable) {
            super(str, null);
            this.f29539a = runnable;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            this.f29539a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.b$f */
    public static final class f extends C6920u.l {
        public f() {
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
            C6398b.this.f29527g = false;
            C6398b.this.m31221f();
        }
    }

    static {
        new a(null);
    }

    public C6398b(C5978b c5978b, int i10, boolean z10, ArrayList<C6083a> arrayList) {
        c5978b.getClass();
        this.f29521a = c5978b;
        this.f29522b = i10;
        this.f29523c = z10;
        this.f29527g = true;
        this.f29533m = new TTSPlayerControl.InterfaceC4615d() { // from class: com.baidu.navisdk.pronavi.widget.k
            @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4615d
            /* JADX INFO: renamed from: a */
            public final boolean mo20692a(C4621c c4621c) {
                return C6398b.m31209a(this.f29548a, c4621c);
            }
        };
        this.f29534n = new b();
        this.f29535o = new c();
    }

    /* JADX INFO: renamed from: b */
    private final C20232n<Integer, Integer> m31211b(int i10) {
        return this.f29523c ? C6084a.f28503d.m29620a(i10, this.f29521a.m26182G()) : RGImageTextBtn.f29492c.m31178a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m31220e(final C6398b c6398b, boolean z10) {
        c6398b.getClass();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGScenicBroadcastBtn", "doStopBroadcast, stop broadcast" + c6398b.f29528h + ", " + z10);
        }
        if (c6398b.f29528h) {
            int i10 = 0;
            c6398b.f29528h = false;
            TTSPlayerControl.setEnableTimeOut(true);
            TTSPlayerControl.removeTTSPlayStateListener(c6398b.f29535o);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - c6398b.f29529i;
            if (jElapsedRealtime > 30000) {
                i10 = jElapsedRealtime <= 60000 ? 1 : 2;
            }
            C7411b.m39083r().m39087a("3.p.4.2", i10 + "", null, null);
            BNAudioPlayView bNAudioPlayView = c6398b.f29525e;
            bNAudioPlayView.getClass();
            bNAudioPlayView.m37510c();
            TextView textView = c6398b.f29526f;
            textView.getClass();
            textView.setText("景区介绍");
            if (z10) {
                c6398b.m31207a("scenic_broadcast_stop", new Runnable() { // from class: com.baidu.navisdk.pronavi.widget.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6398b.m31219e(this.f29545a);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m31221f() {
        this.f29531k = true;
        C7418c.m39119a().mo39125b(this.f29534n, new C7420e(2, 0), 3000L);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGScenicBroadcastBtn", "play broadcast");
        }
        if (this.f29530j) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGScenicBroadcastBtn", "stopping, not play");
            }
        } else {
            TTSPlayerControl.stopVoiceTTSOutput();
            TTSPlayerControl.removeTTSPlayStateListener(this.f29535o);
            TTSPlayerControl.addTTSPlayStateListener(this.f29535o);
            TTSPlayerControl.playXDTTSTextForResult(C6955z.m36894c(), 1, "scenic_broadcast");
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m31223g() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("scenic_broadcast", "showConfirmView");
        }
        if (!C6938i.m36542u().m36568l() && C6823s.m34780f0().m34878b(115)) {
            C6828x.m34987a().m35285f(115).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_scenic_broadcast)).m36311o(100).m36290e(20000).m36277a("播报景区简介将暂停导航播报，仅播提示音").m36303k(2).m36282b((CharSequence) "点击播放开始播报终点景区介绍").m36287c("开始播放").m36283b("取消").m36276a(new f()).mo23955g();
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("scenic_broadcast", "isShowEnlargeRoadMap or not allow, return");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31227a(int i10) {
        View view = this.f29524d;
        if (view == null || i10 == this.f29532l) {
            return;
        }
        this.f29532l = i10;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            C20232n<Integer, Integer> c20232nM31211b = m31211b(i10);
            int iIntValue = c20232nM31211b.m95606a().intValue();
            int iIntValue2 = c20232nM31211b.m95607b().intValue();
            if (layoutParams.width != iIntValue || layoutParams.height != iIntValue2) {
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
            }
        }
        BNAudioPlayView bNAudioPlayView = this.f29525e;
        bNAudioPlayView.getClass();
        ViewGroup.LayoutParams layoutParams2 = bNAudioPlayView.getLayoutParams();
        if (layoutParams2 != null) {
            C20232n<Integer, Integer> c20232nM31179b = RGImageTextBtn.f29492c.m31179b(i10);
            int iIntValue3 = c20232nM31179b.m95606a().intValue();
            int iIntValue4 = c20232nM31179b.m95607b().intValue();
            if (layoutParams2.width != iIntValue3 || layoutParams2.height != iIntValue4) {
                layoutParams2.width = iIntValue3;
                layoutParams2.height = iIntValue4;
            }
        }
        TextView textView = this.f29526f;
        textView.getClass();
        textView.setTextSize(0, RGImageTextBtn.f29492c.m31180c(i10));
    }

    /* JADX INFO: renamed from: d */
    public final void m31230d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScenicBroadcastBtn", "onDestroy: ");
        }
        this.f29531k = false;
        if (this.f29528h) {
            m31208a(true);
        }
        TTSPlayerControl.removeTTSPlayStateListener(this.f29535o);
        BNAudioPlayView bNAudioPlayView = this.f29525e;
        if (bNAudioPlayView != null) {
            bNAudioPlayView.m37508a();
        }
        TTSPlayerControl.removeTTSBreakListener(this.f29533m);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31229c() {
        return this.f29531k;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31228b() {
        return this.f29528h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m31213b(String str, Runnable runnable) {
        C7418c.m39119a().mo18732a((AbstractC7421f) new e(str, runnable), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.b$c */
    public static final class c extends TTSPlayerControl.C4618g {
        public c() {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            str.getClass();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGScenicBroadcastBtn", "onPlayStart " + str);
            }
            if (TextUtils.equals("scenic_broadcast", str)) {
                C6398b.this.f29531k = false;
                C7418c.m39119a().mo18733a((AbstractCallableC7422g) C6398b.this.f29534n, true);
                final C6398b c6398b = C6398b.this;
                c6398b.m31213b("scenic_play_start", new Runnable() { // from class: com.baidu.navisdk.pronavi.widget.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6398b.c.m31232a(c6398b);
                    }
                });
            }
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            str.getClass();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGScenicBroadcastBtn", "onPlayEnd " + str);
            }
            if (TextUtils.equals("scenic_broadcast", str) && C6398b.this.m31228b()) {
                C6398b.this.m31208a(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m31232a(C6398b c6398b) {
            c6398b.getClass();
            c6398b.f29528h = true;
            c6398b.f29529i = SystemClock.elapsedRealtime();
            TTSPlayerControl.setEnableTimeOut(false);
            BNAudioPlayView bNAudioPlayView = c6398b.f29525e;
            bNAudioPlayView.getClass();
            bNAudioPlayView.m37509b();
            TextView textView = c6398b.f29526f;
            textView.getClass();
            textView.setText("停止播放");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m31209a(C6398b c6398b, C4621c c4621c) {
        c6398b.getClass();
        if (TTSPlayerControl.isContainWarningVoice(c4621c.m20717d()) || C15526s.m79938b("BNDiySpeakPreviewId", c4621c.m20719e()) || TextUtils.equals(c4621c.m20719e(), "scenic_broadcast") || (!c6398b.f29528h && !c6398b.f29531k)) {
            return false;
        }
        if (!LogUtil.LOGGABLE) {
            return true;
        }
        LogUtil.m37974e("RGScenicBroadcastBtn", "scenic_broadcast_playing, return");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m31226a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScenicBroadcastBtn", "handleOnClick: " + this.f29528h + ", " + this.f29527g);
        }
        if (this.f29528h) {
            m31231e();
            C7411b.m39083r().m39089b("3.p.4.3");
        } else if (this.f29527g) {
            m31223g();
        } else {
            m31221f();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m31231e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScenicBroadcastBtn", "stopBroadcast: " + this.f29528h);
        }
        if (this.f29528h) {
            m31208a(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public final View m31225a(ViewGroup viewGroup, int i10, Context context) {
        viewGroup.getClass();
        context.getClass();
        if (this.f29524d == null) {
            View viewM37783a = C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_scenic_broadcast, viewGroup, false);
            C7080b.m37787a(viewM37783a, this.f29522b);
            this.f29524d = viewM37783a;
            this.f29525e = (BNAudioPlayView) viewM37783a.findViewById(C4662R.id.bnav_rg_iv_scenic);
            this.f29526f = (TextView) viewM37783a.findViewById(C4662R.id.bnav_rg_tv_scenic);
        }
        m31227a(i10);
        View view = this.f29524d;
        view.getClass();
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m31219e(C6398b c6398b) {
        c6398b.getClass();
        c6398b.f29530j = true;
        TTSPlayerControl.stopVoiceTTSOutput();
        c6398b.f29530j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m31208a(final boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScenicBroadcastBtn", "doStopBroadcast: " + z10);
        }
        m31213b("doStopBroadcast", new Runnable() { // from class: com.baidu.navisdk.pronavi.widget.j
            @Override // java.lang.Runnable
            public final void run() {
                C6398b.m31220e(this.f29546a, z10);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private final void m31207a(String str, Runnable runnable) {
        C7418c.m39119a().mo39126c(new d(str, runnable), new C7420e(2, 0));
    }
}
