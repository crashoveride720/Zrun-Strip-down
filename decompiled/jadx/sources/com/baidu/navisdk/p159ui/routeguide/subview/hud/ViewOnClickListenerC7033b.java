package com.baidu.navisdk.p159ui.routeguide.subview.hud;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.TextView;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7034a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractDialogC7061f;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.hud.b */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC7033b extends AbstractDialogC7061f implements View.OnClickListener {

    /* JADX INFO: renamed from: b */
    private Activity f34231b;

    /* JADX INFO: renamed from: c */
    private RGHUDView f34232c;

    /* JADX INFO: renamed from: d */
    private boolean f34233d;

    /* JADX INFO: renamed from: e */
    private TextView f34234e;

    /* JADX INFO: renamed from: f */
    private TextView f34235f;

    /* JADX INFO: renamed from: g */
    private TextView f34236g;

    /* JADX INFO: renamed from: h */
    private TextView f34237h;

    /* JADX INFO: renamed from: i */
    private d f34238i;

    /* JADX INFO: renamed from: j */
    private boolean f34239j;

    /* JADX INFO: renamed from: k */
    private Animation.AnimationListener f34240k;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.hud.b$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && !ViewOnClickListenerC7033b.this.f34233d) {
                if (ViewOnClickListenerC7033b.this.f34239j) {
                    return true;
                }
                if (ViewOnClickListenerC7033b.this.f34234e.getVisibility() == 0) {
                    ViewOnClickListenerC7033b.this.m37465c();
                } else {
                    C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410287", "410287");
                    ViewOnClickListenerC7033b.this.m37472f();
                    ViewOnClickListenerC7033b.this.f34238i.sendEmptyMessage(3);
                }
                return true;
            }
            if (motionEvent.getAction() != 0 || !ViewOnClickListenerC7033b.this.f34233d) {
                return false;
            }
            if (ViewOnClickListenerC7033b.this.f34239j) {
                return true;
            }
            if (ViewOnClickListenerC7033b.this.f34237h.getVisibility() == 0) {
                ViewOnClickListenerC7033b.this.m37467d();
                return false;
            }
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410287", "410287");
            ViewOnClickListenerC7033b.this.m37473g();
            ViewOnClickListenerC7033b.this.f34238i.sendEmptyMessage(1);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.hud.b$b */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ViewOnClickListenerC7033b.this.f34239j = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ViewOnClickListenerC7033b.this.f34239j = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.hud.b$c */
    public class c implements C7034a.a {
        public c() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.hud.b$d */
    public static class d extends Handler {

        /* JADX INFO: renamed from: a */
        private WeakReference<ViewOnClickListenerC7033b> f34244a;

        /* JADX INFO: renamed from: b */
        private int f34245b;

        /* JADX INFO: renamed from: c */
        private final AbstractC7421f<String, String> f34246c = new a("FadeTask", null);

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.hud.b$d$a */
        public class a extends AbstractC7421f<String, String> {
            public a(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                ViewOnClickListenerC7033b viewOnClickListenerC7033b = (ViewOnClickListenerC7033b) d.this.f34244a.get();
                if (viewOnClickListenerC7033b == null) {
                    return null;
                }
                if (d.this.f34245b == 1) {
                    viewOnClickListenerC7033b.m37467d();
                } else {
                    viewOnClickListenerC7033b.m37465c();
                }
                return null;
            }
        }

        public d(ViewOnClickListenerC7033b viewOnClickListenerC7033b) {
            this.f34244a = new WeakReference<>(viewOnClickListenerC7033b);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f34244a.get() == null) {
                return;
            }
            this.f34245b = message.what;
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34246c, false);
            C7418c.m39119a().mo39124a(this.f34246c, new C7420e(2, 0), 5000L);
        }
    }

    public ViewOnClickListenerC7033b(Activity activity, int i10, boolean z10) {
        super(activity, i10);
        this.f34233d = false;
        this.f34238i = null;
        this.f34239j = false;
        this.f34231b = activity;
        try {
            requestWindowFeature(1);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        m37469e();
        this.f34238i = new d(this);
        this.f34240k = new b();
        m37476h(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m37465c() {
        Animation animationLoadAnimation = JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_fade_out);
        animationLoadAnimation.setAnimationListener(this.f34240k);
        this.f34234e.setAnimation(animationLoadAnimation);
        this.f34236g.setAnimation(animationLoadAnimation);
        this.f34234e.setVisibility(4);
        this.f34236g.setVisibility(4);
        this.f34236g.setClickable(false);
        this.f34234e.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m37467d() {
        this.f34235f.setVisibility(8);
        this.f34235f.setClickable(false);
        this.f34237h.setVisibility(8);
        this.f34237h.setClickable(false);
    }

    /* JADX INFO: renamed from: e */
    private void m37469e() {
        setContentView(JarUtils.inflate(this.f34231b, C4662R.layout.nsdk_layout_rg_hud_dialog, null));
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        getWindow().setAttributes(attributes);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        this.f34232c = (RGHUDView) findViewById(C4662R.id.bnav_rg_hud_dialog_main);
        this.f34234e = (TextView) findViewById(C4662R.id.bnav_rg_btn_hud);
        this.f34235f = (TextView) findViewById(C4662R.id.bnav_rg_btn_hud_mirror);
        this.f34237h = (TextView) findViewById(C4662R.id.bnav_rg_btn_hud_mirror_back);
        this.f34236g = (TextView) findViewById(C4662R.id.bnav_rg_btn_hud_back);
        this.f34235f.setOnClickListener(this);
        this.f34237h.setOnClickListener(this);
        this.f34236g.setOnClickListener(this);
        this.f34234e.setOnClickListener(this);
        this.f34232c.setOnTouchListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m37472f() {
        Animation animationLoadAnimation = JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_fade_in);
        animationLoadAnimation.setAnimationListener(this.f34240k);
        this.f34234e.setAnimation(animationLoadAnimation);
        this.f34236g.setAnimation(animationLoadAnimation);
        this.f34234e.setVisibility(0);
        this.f34236g.setVisibility(0);
        this.f34236g.setClickable(true);
        this.f34234e.setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m37473g() {
        this.f34235f.setVisibility(0);
        this.f34235f.setClickable(true);
        this.f34237h.setVisibility(0);
        this.f34237h.setClickable(true);
    }

    /* JADX INFO: renamed from: h */
    private void m37476h(boolean z10) {
        RGHUDView rGHUDView = this.f34232c;
        if (z10) {
            rGHUDView.setMirror(true);
            this.f34232c.invalidate();
            m37465c();
            m37473g();
            return;
        }
        rGHUDView.setMirror(false);
        this.f34232c.invalidate();
        m37472f();
        m37467d();
    }

    /* JADX INFO: renamed from: a */
    public void m37478a() {
        RGHUDView rGHUDView = this.f34232c;
        if (rGHUDView != null) {
            rGHUDView.m37442b();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37484b(int i10) {
        this.f34232c.setNormalTurnIcon(i10);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        dismiss();
        C6741d.m33915k().m33932h();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C4662R.id.bnav_rg_btn_hud_back) {
            C7411b.m39083r().m39089b("3.8.2");
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410289", "410289");
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
            C7034a.m37500a(new c());
            return;
        }
        if (view.getId() == C4662R.id.bnav_rg_btn_hud) {
            C7411b.m39083r().m39089b("3.8.1");
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410291", "410291");
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_HUD_GOTO_MIRROR);
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_hud_mirror"));
            return;
        }
        if (view.getId() == C4662R.id.bnav_rg_btn_hud_mirror) {
            C7411b.m39083r().m39089b("3.8.1");
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410291", "410291");
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_MIRROR_GOTO_HUD);
        } else if (view.getId() == C4662R.id.bnav_rg_btn_hud_mirror_back) {
            C7411b.m39083r().m39089b("3.8.2");
            if (this.f34233d) {
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410289", "410289");
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_hud_quit"));
            }
        }
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
        m37476h(this.f34233d);
        boolean z10 = this.f34233d;
        d dVar = this.f34238i;
        if (z10) {
            dVar.sendEmptyMessage(1);
        } else {
            dVar.sendEmptyMessage(3);
        }
        m37478a();
    }

    /* JADX INFO: renamed from: b */
    public void m37485b(String str) {
        this.f34232c.setDirectCurrentRoad(str);
    }

    /* JADX INFO: renamed from: b */
    public void m37486b(boolean z10) {
        this.f34232c.m37445c(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m37483b() {
        this.f34232c.m37444c();
    }

    /* JADX INFO: renamed from: a */
    public void m37481a(String str) {
        this.f34232c.setDirectDistance(str);
    }

    /* JADX INFO: renamed from: a */
    public void m37479a(int i10) {
        this.f34232c.setHighWayTurnIcon(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m37482a(boolean z10) {
        this.f34232c.m37441a(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m37480a(C5618y.b bVar) {
        this.f34232c.m37440a(bVar);
    }

    /* JADX INFO: renamed from: g */
    public void m37495g(String str) {
        this.f34232c.setNormalGoMeters(str);
    }

    /* JADX INFO: renamed from: d */
    public void m37490d(boolean z10) {
        this.f34233d = z10;
    }

    /* JADX INFO: renamed from: g */
    public void m37496g(boolean z10) {
        this.f34232c.m37447e(z10);
    }

    /* JADX INFO: renamed from: d */
    public void m37489d(String str) {
        this.f34232c.setHighWayExitCode(str);
    }

    /* JADX INFO: renamed from: h */
    public void m37497h(String str) {
        this.f34232c.setNormalCurrentRoad(str);
    }

    /* JADX INFO: renamed from: c */
    public void m37487c(String str) {
        this.f34232c.setDirection(str);
    }

    /* JADX INFO: renamed from: f */
    public void m37493f(String str) {
        this.f34232c.setHighWayRemainDistance(str);
    }

    /* JADX INFO: renamed from: c */
    public void m37488c(boolean z10) {
        this.f34232c.m37448f(z10);
    }

    /* JADX INFO: renamed from: f */
    public void m37494f(boolean z10) {
        this.f34232c.m37446d(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m37491e(String str) {
        this.f34232c.setHighWayExitRoad(str);
    }

    /* JADX INFO: renamed from: e */
    public void m37492e(boolean z10) {
        this.f34232c.m37443b(z10);
    }
}
