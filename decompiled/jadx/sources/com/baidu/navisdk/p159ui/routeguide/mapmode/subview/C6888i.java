package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6934e;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i */
/* JADX INFO: loaded from: classes3.dex */
public class C6888i extends AbstractC6919t {

    /* JADX INFO: renamed from: H */
    private static long f32943H;

    /* JADX INFO: renamed from: A */
    private TextView f32944A;

    /* JADX INFO: renamed from: B */
    private TextView f32945B;

    /* JADX INFO: renamed from: C */
    private TextView f32946C;

    /* JADX INFO: renamed from: D */
    private String f32947D;

    /* JADX INFO: renamed from: E */
    protected C6934e f32948E;

    /* JADX INFO: renamed from: F */
    private CountDownTimer f32949F;

    /* JADX INFO: renamed from: G */
    private View.OnClickListener f32950G;

    /* JADX INFO: renamed from: x */
    private TextView f32951x;

    /* JADX INFO: renamed from: y */
    private TextView f32952y;

    /* JADX INFO: renamed from: z */
    private TextView f32953z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$a */
    public class a extends CountDownTimer {
        public a(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMCheckboxNotificationView", "onFinish!!!");
            }
            View view = C6888i.this.f33325k;
            if (view == null || view.getParent() == null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGMMCheckboxNotificationView", "onFinish!!! no execute dispose");
                }
                C6888i.super.mo23860b();
            } else {
                C6888i.this.m35841V();
                C6888i.this.mo30391a(2, (Bundle) null);
                cancel();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMCheckboxNotificationView", "onTick --> millisUntilFinished = " + j10);
            }
            long unused = C6888i.f32943H = j10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$b */
    public class b implements View.OnClickListener {
        public b(C6888i c6888i) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6934e c6934e = C6888i.this.f32948E;
            if (c6934e == null || c6934e.m36513g() == null) {
                return;
            }
            C6888i.this.f32948E.m36513g().mo34344a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$d */
    public class d implements AbstractC6919t.c {
        public d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: a */
        public void mo35845a() {
            if (C6888i.this.f32948E.m36518l()) {
                C6828x.m34987a().m35352t1();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: b */
        public void mo35846b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: c */
        public void mo35847c() {
            if (C6823s.m34780f0().m34880b(C6888i.this.f32948E)) {
                return;
            }
            C6828x.m34987a().m35204U();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: d */
        public void mo35848d() {
            C6823s.m34780f0().m34871b(C6888i.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$e */
    public class e extends CountDownTimer {
        public e(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMCheckboxNotificationView", "onFinish!!!");
            }
            View view = C6888i.this.f33325k;
            if (view == null || view.getParent() == null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGMMCheckboxNotificationView", "onFinish!!! no execute dispose");
                }
                C6888i.super.mo23860b();
            } else {
                C6888i.this.m35841V();
                C6888i.this.mo23860b();
                cancel();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMCheckboxNotificationView", "onTick --> millisUntilFinished = " + j10);
            }
            long unused = C6888i.f32943H = j10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$f */
    public class f extends AbstractRunnableC7425b {
        public f(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6888i c6888i = C6888i.this;
            if ((c6888i.m35821a(c6888i.f32944A) || (C6888i.this.f32946C != null && C6888i.this.f32946C.getVisibility() == 0)) && C6888i.this.f32951x != null) {
                C6888i.this.f32951x.setMaxLines(1);
            }
            Context contextM20959a = C4665a.m20958c().m20959a();
            int iM35144A = C6851a.m35113X1().m35144A();
            C6888i.this.m35816a(contextM20959a, iM35144A);
            C6888i.this.m35832e(iM35144A);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$g */
    public class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32959a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ k f32960b;

        public g(int i10, k kVar) {
            this.f32959a = i10;
            this.f32960b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TipTool.onCreateDebugToast(((AbstractC7059d) C6888i.this).f34374a, "点击了第一个按钮");
            C6934e c6934e = C6888i.this.f32948E;
            if (c6934e == null || c6934e.m36513g() == null) {
                return;
            }
            C6888i.this.f32948E.m36513g().mo34345a(this.f32959a, this.f32960b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$h */
    public class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32962a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ k f32963b;

        public h(int i10, k kVar) {
            this.f32962a = i10;
            this.f32963b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TipTool.onCreateDebugToast(((AbstractC7059d) C6888i.this).f34374a, "点击了第二个按钮");
            C6934e c6934e = C6888i.this.f32948E;
            if (c6934e == null || c6934e.m36513g() == null) {
                return;
            }
            C6888i.this.f32948E.m36513g().mo34345a(this.f32962a, this.f32963b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$i */
    public class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32965a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ k f32966b;

        public i(int i10, k kVar) {
            this.f32965a = i10;
            this.f32966b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TipTool.onCreateDebugToast(((AbstractC7059d) C6888i.this).f34374a, "点击了第三个按钮");
            C6934e c6934e = C6888i.this.f32948E;
            if (c6934e == null || c6934e.m36513g() == null) {
                return;
            }
            C6888i.this.f32948E.m36513g().mo34345a(this.f32965a, this.f32966b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$j */
    public class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32968a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ k f32969b;

        public j(int i10, k kVar) {
            this.f32968a = i10;
            this.f32969b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TipTool.onCreateDebugToast(((AbstractC7059d) C6888i.this).f34374a, "点击了第四个按钮");
            C6934e c6934e = C6888i.this.f32948E;
            if (c6934e == null || c6934e.m36513g() == null) {
                return;
            }
            C6888i.this.f32948E.m36513g().mo34345a(this.f32968a, this.f32969b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$l */
    public interface l {
        /* JADX INFO: renamed from: a */
        void mo34344a();

        /* JADX INFO: renamed from: a */
        void mo34345a(int i10, k kVar);

        /* JADX INFO: renamed from: b */
        void mo34346b();
    }

    public C6888i(Context context, ViewGroup viewGroup, C6934e c6934e) {
        super(context, viewGroup);
        this.f32948E = null;
        if (c6934e == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMMCheckboxNotificationView", "RGMMCheckboxNotificationView constructor model is null");
                new Throwable("model can't null!");
                return;
            }
            return;
        }
        String strValueOf = String.valueOf(hashCode());
        this.f32947D = strValueOf;
        this.f32948E = c6934e;
        c6934e.m36504b(strValueOf);
        this.f32948E.m36499a(this);
        this.f33329o = c6934e.m36496a();
        this.f33334t = c6934e.m36512f();
        m35813Y();
        m35835f(this.f33329o);
    }

    /* JADX INFO: renamed from: Y */
    private void m35813Y() {
        if (this.f33323i == null) {
            this.f33323i = (ViewGroup) C6784b.m34169g0().m34245v().m20786j().m19141e("RGXDVoiceComponent").m19123a(4444).m19126a().m19161a("resultA", (Object) null);
        }
        if (this.f34375b == null || this.f33323i == null || C4665a.m20958c().m20959a() == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMCheckboxNotificationView", "init View");
        }
        View viewInflate = JarUtils.inflate(C4665a.m20958c().m20959a(), C4662R.layout.nsdk_layout_bnav_checkbox_notification, null);
        this.f33325k = viewInflate;
        this.f32951x = (TextView) viewInflate.findViewById(C4662R.id.tv_title);
        this.f32952y = (TextView) this.f33325k.findViewById(C4662R.id.button1);
        this.f32953z = (TextView) this.f33325k.findViewById(C4662R.id.button2);
        this.f32944A = (TextView) this.f33325k.findViewById(C4662R.id.button3);
        this.f32945B = (TextView) this.f33325k.findViewById(C4662R.id.button4);
        this.f32946C = (TextView) this.f33325k.findViewById(C4662R.id.tv_second_title);
        this.f33325k.setOnClickListener(new b(this));
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            this.f32950G = new c();
            c5978bM34245v.m20786j().m19141e("RGXDVoiceComponent").m19123a(1112).m19132b("close_click_listener", this.f32950G).m19126a();
        }
        this.f33323i.addView(this.f33325k);
        m35814Z();
        this.f33331q = new d();
    }

    /* JADX INFO: renamed from: Z */
    private void m35814Z() {
        m35826b(this.f32948E.m36511e());
        m35829c(this.f32948E.m36509c());
        m35837g(this.f32948E.m36510d());
        m35820a(this.f32948E.m36506b());
        m35840U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35816a(Context context, int i10) {
        if (context != null && i10 == 2) {
            if (m35821a(this.f32952y)) {
                ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) this.f32952y.getLayoutParams();
                if (C6378a.f29433a.m31110k()) {
                    ((ViewGroup.MarginLayoutParams) c0718b).width = context.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_icar_dimens_108dp);
                } else {
                    ((ViewGroup.MarginLayoutParams) c0718b).width = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_88dp);
                }
                this.f32952y.setLayoutParams(c0718b);
            }
            if (m35821a(this.f32953z)) {
                ConstraintLayout.C0718b c0718b2 = (ConstraintLayout.C0718b) this.f32953z.getLayoutParams();
                if (C6378a.f29433a.m31110k()) {
                    ((ViewGroup.MarginLayoutParams) c0718b2).width = context.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_icar_dimens_108dp);
                } else {
                    ((ViewGroup.MarginLayoutParams) c0718b2).width = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_88dp);
                }
                this.f32953z.setLayoutParams(c0718b2);
            }
            if (m35821a(this.f32944A)) {
                ConstraintLayout.C0718b c0718b3 = (ConstraintLayout.C0718b) this.f32944A.getLayoutParams();
                if (C6378a.f29433a.m31110k()) {
                    ((ViewGroup.MarginLayoutParams) c0718b3).width = context.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_icar_dimens_108dp);
                } else {
                    ((ViewGroup.MarginLayoutParams) c0718b3).width = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_88dp);
                }
                this.f32944A.setLayoutParams(c0718b3);
            }
            if (m35821a(this.f32945B)) {
                ConstraintLayout.C0718b c0718b4 = (ConstraintLayout.C0718b) this.f32945B.getLayoutParams();
                if (C6378a.f29433a.m31110k()) {
                    ((ViewGroup.MarginLayoutParams) c0718b4).width = context.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_icar_dimens_108dp);
                } else {
                    ((ViewGroup.MarginLayoutParams) c0718b4).width = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_88dp);
                }
                this.f32945B.setLayoutParams(c0718b4);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m35824b(k kVar, int i10) {
        TextView textView = this.f32945B;
        if (textView != null) {
            textView.setVisibility(0);
            this.f32945B.setText(kVar.f32971a);
            this.f32945B.setOnClickListener(new j(i10, kVar));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m35829c(String str) {
        if (this.f32946C == null) {
            return;
        }
        boolean zM38228d = C7283p0.m38228d(str);
        TextView textView = this.f32946C;
        if (zM38228d) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            this.f32946C.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m35831d(k kVar, int i10) {
        TextView textView = this.f32944A;
        if (textView != null) {
            textView.setVisibility(0);
            this.f32944A.setText(kVar.f32971a);
            this.f32944A.setOnClickListener(new i(i10, kVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m35832e(int i10) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.f33325k;
        if (view == null || view.getLayoutParams() == null || (layoutParams = this.f33325k.getLayoutParams()) == null) {
            return;
        }
        if (i10 == 2 && C6378a.f29433a.m31110k() && this.f33325k.getHeight() < JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_icar_dimens_100dp)) {
            layoutParams.height = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_icar_dimens_100dp);
        }
        this.f33325k.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: f */
    private void m35835f(int i10) {
        if (!this.f32948E.m36515i()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMCheckboxNotificationView", "hasCountDown false");
            }
        } else if (i10 > 0) {
            this.f32949F = new a(i10, 1000L);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: K */
    public void mo30386K() {
        CountDownTimer countDownTimer;
        this.f33329o = 0;
        if (this.f32948E == null || (countDownTimer = this.f32949F) == null) {
            return;
        }
        countDownTimer.cancel();
        this.f32948E.m36497a(0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: S */
    public void mo30387S() {
        mo23955g();
        m35840U();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMCheckboxNotificationView", "recoveryView");
        }
        C6934e c6934e = this.f32948E;
        if (c6934e == null || !c6934e.m36515i()) {
            return;
        }
        long j10 = f32943H;
        if (j10 > 0) {
            m35844a(j10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: T */
    public void mo30388T() {
        C6823s.m34780f0().m34904d(this.f32948E);
        C6934e c6934e = this.f32948E;
        if (c6934e != null) {
            c6934e.m36519m();
            this.f32948E = null;
        }
    }

    /* JADX INFO: renamed from: U */
    public void m35840U() {
        C7424a.m39137c(new f("updateUI"));
    }

    /* JADX INFO: renamed from: V */
    public void m35841V() {
        C6934e c6934e = this.f32948E;
        if (c6934e == null || c6934e.m36513g() == null) {
            return;
        }
        this.f32948E.m36513g().mo34346b();
    }

    /* JADX INFO: renamed from: W */
    public int m35842W() {
        return 1;
    }

    /* JADX INFO: renamed from: X */
    public void mo27958X() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29104a(false);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        CountDownTimer countDownTimer;
        if (!C6823s.m34780f0().m34866a(this.f33334t, this.f32948E.m36516j())) {
            this.f33323i.removeView(this.f33325k);
            C6823s.m34780f0().m34871b(this);
            return false;
        }
        TextView textView = this.f32951x;
        if (textView != null && TextUtils.isEmpty(textView.getText())) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMCheckboxNotificationView", "标题都没有，不展示了");
            }
            return false;
        }
        if (C6823s.m34780f0().m34930m(146)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMMCheckboxNotificationView", "当前已经存在国际化退出导航的面板了，就不触发后续消失展示的逻辑了");
            }
            return false;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGMMCheckboxNotificationView", "show");
        }
        mo27958X();
        C4338e.m19198E().m19219a(m35842W());
        C6823s.m34780f0().m34939s();
        if (!C6823s.m34780f0().m34895c(this.f32948E)) {
            if (this.f32948E == null || !C6823s.m34780f0().m34866a(this.f33334t, this.f32948E.m36516j())) {
                LogUtil.m37974e("RGMMCheckboxNotificationView", "not allow show");
                mo35920f((Bundle) null);
            } else {
                C6823s.m34780f0().m34846a(this.f32948E);
                m36241e(true);
                super.mo23955g();
            }
        }
        C6934e c6934e = this.f32948E;
        if (c6934e != null && c6934e.m36515i() && this.f33329o > 0 && (countDownTimer = this.f32949F) != null) {
            countDownTimer.start();
        }
        return true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.i$k */
    public static class k {

        /* JADX INFO: renamed from: a */
        private String f32971a;

        /* JADX INFO: renamed from: b */
        private int f32972b;

        /* JADX INFO: renamed from: c */
        private String f32973c;

        public k(String str, String str2, String str3) {
            this.f32971a = str;
            this.f32973c = str3;
        }

        /* JADX INFO: renamed from: b */
        public String m35851b() {
            return this.f32973c;
        }

        /* JADX INFO: renamed from: c */
        public int m35852c() {
            return this.f32972b;
        }

        /* JADX INFO: renamed from: a */
        public String m35850a() {
            return this.f32971a;
        }

        public k(String str) {
            this.f32971a = str;
        }

        public k(Drawable drawable, String str, String str2) {
            this.f32971a = str2;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
        m35814Z();
    }

    /* JADX INFO: renamed from: b */
    private void m35826b(String str) {
        if (this.f32951x == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f32951x.setText(str);
        this.f32951x.setVisibility(0);
    }

    /* JADX INFO: renamed from: c */
    private void m35828c(k kVar, int i10) {
        TextView textView = this.f32953z;
        if (textView != null) {
            textView.setVisibility(0);
            this.f32953z.setText(kVar.f32971a);
            this.f32953z.setOnClickListener(new h(i10, kVar));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        m36241e(false);
        m36239d(false);
        CountDownTimer countDownTimer = this.f32949F;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f32949F = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m35837g(int i10) {
        TextView textView = this.f32951x;
        if (textView == null || i10 == 0) {
            return;
        }
        textView.setTextColor(C7080b.m37797b(i10, true));
    }

    /* JADX INFO: renamed from: a */
    public void m35844a(long j10) {
        e eVar = new e(j10, 1000L);
        this.f32949F = eVar;
        eVar.start();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: a */
    public void mo30391a(int i10, Bundle bundle) {
        CountDownTimer countDownTimer;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMCheckboxNotificationView", "hide");
        }
        if (i10 != 3 && (countDownTimer = this.f32949F) != null) {
            countDownTimer.cancel();
        }
        m36241e(false);
        super.mo30391a(i10, bundle);
        m36239d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m35821a(TextView textView) {
        return textView != null && textView.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: a */
    private void m35820a(List<k> list) {
        if (list == null) {
            return;
        }
        if (list.size() > 4) {
            new Throwable("buttonList length must be less than 4!");
            return;
        }
        if (list.size() == 1) {
            m35817a(list.get(0), 0);
            return;
        }
        if (list.size() == 2) {
            m35817a(list.get(0), 0);
            m35828c(list.get(1), 1);
            return;
        }
        if (list.size() == 3) {
            m35817a(list.get(0), 0);
            m35828c(list.get(1), 1);
            m35831d(list.get(2), 2);
        } else if (list.size() == 4) {
            m35817a(list.get(0), 0);
            m35828c(list.get(1), 1);
            m35831d(list.get(2), 2);
            m35824b(list.get(3), 3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35817a(k kVar, int i10) {
        TextView textView = this.f32952y;
        if (textView != null) {
            textView.setVisibility(0);
            this.f32952y.setText(kVar.f32971a);
            this.f32952y.setOnClickListener(new g(i10, kVar));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: a */
    public C6888i mo35843a(AbstractC6919t.e eVar) {
        this.f33332r = eVar;
        return this;
    }
}
