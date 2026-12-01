package com.baidu.platform.comapi.walknavi.widget.p204d;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p199k.C7759b;
import com.baidu.platform.comapi.walknavi.p199k.C7760c;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.p223p.AbstractViewOnClickListenerC7862m;
import com.baidu.platform.comapi.wnplatform.p223p.C7857h;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7783b {

    /* JADX INFO: renamed from: a */
    public static int f37917a;

    /* JADX INFO: renamed from: A */
    private TextView f37918A;

    /* JADX INFO: renamed from: B */
    private ImageView f37919B;

    /* JADX INFO: renamed from: E */
    n f37922E;

    /* JADX INFO: renamed from: b */
    private Context f37924b;

    /* JADX INFO: renamed from: c */
    private C7759b f37925c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f37926d;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f37928f;

    /* JADX INFO: renamed from: g */
    private View f37929g;

    /* JADX INFO: renamed from: h */
    private View f37930h;

    /* JADX INFO: renamed from: i */
    private RelativeLayout f37931i;

    /* JADX INFO: renamed from: j */
    private LinearLayout f37932j;

    /* JADX INFO: renamed from: k */
    private View f37933k;

    /* JADX INFO: renamed from: l */
    private View f37934l;

    /* JADX INFO: renamed from: m */
    private TextView f37935m;

    /* JADX INFO: renamed from: n */
    private TextView f37936n;

    /* JADX INFO: renamed from: o */
    private LinearLayout f37937o;

    /* JADX INFO: renamed from: p */
    private ViewGroup f37938p;

    /* JADX INFO: renamed from: s */
    private TextView f37941s;

    /* JADX INFO: renamed from: t */
    private final C7760c f37942t;

    /* JADX INFO: renamed from: u */
    private LinearLayout f37943u;

    /* JADX INFO: renamed from: v */
    private RelativeLayout f37944v;

    /* JADX INFO: renamed from: w */
    private RelativeLayout f37945w;

    /* JADX INFO: renamed from: x */
    private TextView f37946x;

    /* JADX INFO: renamed from: y */
    private RelativeLayout f37947y;

    /* JADX INFO: renamed from: z */
    private ImageView f37948z;

    /* JADX INFO: renamed from: e */
    private boolean f37927e = true;

    /* JADX INFO: renamed from: q */
    private View f37939q = null;

    /* JADX INFO: renamed from: r */
    private View f37940r = null;

    /* JADX INFO: renamed from: C */
    private int f37920C = -1;

    /* JADX INFO: renamed from: D */
    private int f37921D = 0;

    /* JADX INFO: renamed from: F */
    private int f37923F = 0;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC21544a implements View.OnClickListener {
            public ViewOnClickListenerC21544a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7783b.this.m41854f();
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RelativeLayout relativeLayout = C7783b.this.f37944v;
            C7783b c7783b = C7783b.this;
            if (relativeLayout != null) {
                if (c7783b.f37944v.getParent() != null) {
                    C7783b.this.f37926d.removeView(C7783b.this.f37944v);
                }
                C7783b.this.f37926d.addView(C7783b.this.f37944v);
                return;
            }
            c7783b.f37944v = (RelativeLayout) LayoutInflater.from(c7783b.f37924b).inflate(C3594R.layout.wsdk_layout_indoor_poi_panel, (ViewGroup) null);
            C7783b.this.f37944v.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            C7783b.this.f37926d.addView(C7783b.this.f37944v);
            C7783b.this.f37944v.setOnClickListener(new ViewOnClickListenerC21544a());
            RelativeLayout relativeLayout2 = (RelativeLayout) C7783b.this.f37944v.findViewById(C3594R.id.ar_indoor_poi_skin_switch_panel);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C7857h.m42333a(C7783b.this.f37924b, 270));
            layoutParams.setMargins(C7857h.m42333a(C7783b.this.f37924b, 7), 0, C7857h.m42333a(C7783b.this.f37924b, 7), ((int) (((double) C7857h.m42334b(C7783b.this.f37924b)) * 0.5d)) - ((int) (((double) C7857h.m42333a(C7783b.this.f37924b, 270)) * 0.5d)));
            layoutParams.addRule(12);
            relativeLayout2.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$b */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C7783b.this.f37930h.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$c */
    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C7783b.this.f37934l.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$d */
    public class d implements Animation.AnimationListener {
        public d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C7783b.this.f37929g.setVisibility(8);
            n nVar = C7783b.this.f37922E;
            if (nVar != null) {
                nVar.mo17250a();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$e */
    public class e implements Animation.AnimationListener {
        public e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C7783b.this.f37933k.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7783b.this.f37925c != null) {
                C7783b.this.f37925c.mo40284q();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$g */
    public class g implements View.OnTouchListener {
        public g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                C7783b.this.m41850c();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$h */
    public class h implements View.OnTouchListener {
        public h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                C7783b.this.m41848b();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$i */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7783b.this.f37925c != null) {
                C7783b.this.f37925c.mo40284q();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$j */
    public class j implements View.OnTouchListener {
        public j() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$k */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7783b.this.f37925c != null) {
                C7783b.this.f37945w.clearAnimation();
                C7783b.this.f37945w.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$l */
    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7783b.this.f37945w.clearAnimation();
            C7783b.this.f37945w.setVisibility(8);
            try {
                JSONObject jSONObject = new JSONObject();
                if (C7783b.this.f37920C == 0) {
                    jSONObject.put("status", "routeLoading");
                    return;
                }
                if (C7783b.this.f37920C == 1) {
                    jSONObject.put("status", "routeSuc");
                } else if (C7783b.this.f37920C == 2) {
                    jSONObject.put("status", "routeFail");
                } else if (C7783b.this.f37920C == 4) {
                    jSONObject.put("status", "poiLoading");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$m */
    public class m implements Animation.AnimationListener {
        public m() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C7783b.this.f37944v.setVisibility(8);
            C7783b.this.f37926d.removeView(C7783b.this.f37944v);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$n */
    public interface n {
        /* JADX INFO: renamed from: a */
        void mo17250a();

        /* JADX INFO: renamed from: b */
        void mo17251b();
    }

    public C7783b(Context context, ViewGroup viewGroup, C7759b c7759b, C7760c c7760c) {
        this.f37924b = context;
        this.f37926d = viewGroup;
        this.f37925c = c7759b;
        this.f37942t = c7760c;
        m41860i();
        m41856g();
        f37917a = 0;
    }

    /* JADX INFO: renamed from: a */
    private void m41846a(boolean z10) {
        ViewGroup viewGroup = this.f37926d;
        if (z10) {
            RelativeLayout relativeLayout = (RelativeLayout) viewGroup.findViewById(C3594R.id.user_npc);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.bottomMargin = (int) (((double) C7857h.m42334b(this.f37924b)) * 0.1d);
            layoutParams.topMargin = -((int) (((double) C7857h.m42334b(this.f37924b)) * 0.1d));
            relativeLayout.setLayoutParams(layoutParams);
            C7699b.m41013m().m41117s().m42428a(C7699b.m41013m().m41117s().m42439d());
            return;
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) viewGroup.findViewById(C3594R.id.user_npc);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout2.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.bottomMargin = 0;
        relativeLayout2.setLayoutParams(layoutParams2);
        C7699b.m41013m().m41117s().m42428a(C7699b.m41013m().m41117s().m42439d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m41848b() {
        f37917a++;
        m41846a(false);
        this.f37930h.setVisibility(8);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f37924b, C3594R.anim.wsdk_anim_small_map_out);
        animationLoadAnimation.setDuration(400L);
        this.f37929g.setAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new d());
        this.f37929g.startAnimation(animationLoadAnimation);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f37924b, C3594R.anim.wsdk_anim_comeout);
        this.f37934l.setVisibility(0);
        this.f37934l.setAnimation(animationLoadAnimation2);
        this.f37934l.startAnimation(animationLoadAnimation2);
        Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(this.f37924b, C3594R.anim.wsdk_anim_small_map_out);
        animationLoadAnimation3.setDuration(400L);
        this.f37933k.setAnimation(animationLoadAnimation3);
        this.f37933k.startAnimation(animationLoadAnimation3);
        animationLoadAnimation3.setAnimationListener(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m41850c() {
        m41846a(true);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f37924b, C3594R.anim.wsdk_anim_small_map_in);
        animationLoadAnimation.setDuration(400L);
        this.f37929g.setAnimation(animationLoadAnimation);
        this.f37929g.setVisibility(0);
        this.f37929g.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new b());
        n nVar = this.f37922E;
        if (nVar != null) {
            nVar.mo17251b();
        }
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f37924b, C3594R.anim.wsdk_anim_small_map_in);
        animationLoadAnimation2.setDuration(400L);
        this.f37933k.setVisibility(0);
        this.f37933k.setAnimation(animationLoadAnimation2);
        this.f37933k.startAnimation(animationLoadAnimation2);
        Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(this.f37924b, C3594R.anim.wsdk_anim_fadeaway);
        this.f37934l.setAnimation(animationLoadAnimation3);
        this.f37934l.startAnimation(animationLoadAnimation3);
        animationLoadAnimation3.setAnimationListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m41854f() {
        if (this.f37924b == null) {
            return;
        }
        this.f37944v.clearAnimation();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f37924b, C3594R.anim.wsdk_anim_rg_right_out);
        animationLoadAnimation.setFillAfter(true);
        this.f37944v.setAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new m());
    }

    /* JADX INFO: renamed from: g */
    private void m41856g() {
        ViewGroup viewGroup = (ViewGroup) this.f37926d.findViewById(C3594R.id.bnav_ar_bar_layout);
        this.f37938p = viewGroup;
        ((TextView) viewGroup.findViewById(C3594R.id.ar_close_tv)).setText(C7865a.m42379b(this.f37924b, this.f37942t.m42260H()));
        ((TextView) this.f37938p.findViewById(C3594R.id.tvMapFlag)).setText(C7865a.m42379b(this.f37924b, this.f37942t.m42255C()));
        ((TextView) this.f37938p.findViewById(C3594R.id.tvPeriphery)).setText(C7865a.m42379b(this.f37924b, this.f37942t.m42259G()));
        ((TextView) this.f37938p.findViewById(C3594R.id.vps_btn_txt)).setText(C7865a.m42379b(this.f37924b, this.f37942t.m42254B()));
        ((TextView) this.f37938p.findViewById(C3594R.id.normal_close_tv)).setText(C7865a.m42379b(this.f37924b, this.f37942t.m42260H()));
        ((TextView) this.f37938p.findViewById(C3594R.id.tvMapFlag1)).setText(C7865a.m42379b(this.f37924b, this.f37942t.m42255C()));
        ((TextView) this.f37938p.findViewById(C3594R.id.normal_nav_btn_tip)).setText(C7865a.m42379b(this.f37924b, this.f37942t.m41629W0()));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f37938p.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (int) (((double) C7857h.m42334b(this.f37924b)) * 0.55d);
        layoutParams.addRule(12);
        this.f37938p.setLayoutParams(layoutParams);
        LinearLayout linearLayout = (LinearLayout) this.f37926d.findViewById(C3594R.id.ar_search_poi);
        this.f37943u = linearLayout;
        linearLayout.setOnClickListener(new a());
        this.f37933k = this.f37926d.findViewById(C3594R.id.small_map_open_bottom_bar);
        this.f37934l = this.f37926d.findViewById(C3594R.id.small_map_close_bottom_bar);
        this.f37928f = (RelativeLayout) this.f37926d.findViewById(C3594R.id.small_map_container);
        this.f37929g = this.f37926d.findViewById(C3594R.id.small_map_arc_layout);
        this.f37930h = this.f37926d.findViewById(C3594R.id.small_map_shadow);
        this.f37939q = this.f37926d.findViewById(C3594R.id.ar_normal_nav_small_map_open);
        this.f37940r = this.f37926d.findViewById(C3594R.id.ar_normal_nav_small_map_close);
        a aVar = null;
        this.f37939q.setOnClickListener(new o(this, aVar));
        this.f37940r.setOnClickListener(new o(this, aVar));
        m41857h();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f37929g.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = (int) (((double) C7857h.m42334b(this.f37924b)) * 0.34d);
        layoutParams2.addRule(12);
        this.f37929g.setLayoutParams(layoutParams2);
        this.f37931i = (RelativeLayout) this.f37926d.findViewById(C3594R.id.small_map_down_arrow);
        this.f37932j = (LinearLayout) this.f37926d.findViewById(C3594R.id.small_map_up_arrow);
        this.f37935m = (TextView) this.f37926d.findViewById(C3594R.id.remain_time_small_map_open);
        this.f37936n = (TextView) this.f37926d.findViewById(C3594R.id.remain_time_small_map_close);
        this.f37926d.findViewById(C3594R.id.ar_close_small_map_open).setOnClickListener(new f());
        this.f37932j.setOnTouchListener(new g());
        this.f37931i.setOnTouchListener(new h());
        LinearLayout linearLayout2 = (LinearLayout) this.f37926d.findViewById(C3594R.id.ar_close);
        this.f37937o = linearLayout2;
        linearLayout2.setOnClickListener(new i());
        TextView textView = (TextView) this.f37926d.findViewById(C3594R.id.normal_nav_btn_tip);
        this.f37941s = textView;
        textView.setVisibility(8);
    }

    /* JADX INFO: renamed from: h */
    private void m41857h() {
        RelativeLayout relativeLayout = (RelativeLayout) this.f37926d.findViewById(C3594R.id.ar_status_bar);
        this.f37945w = relativeLayout;
        relativeLayout.setOnTouchListener(new j());
        TextView textView = (TextView) this.f37926d.findViewById(C3594R.id.clear_poi);
        this.f37946x = textView;
        textView.setOnClickListener(new k());
        this.f37947y = (RelativeLayout) this.f37926d.findViewById(C3594R.id.net_status_bar);
        this.f37948z = (ImageView) this.f37926d.findViewById(C3594R.id.status_icon);
        this.f37918A = (TextView) this.f37926d.findViewById(C3594R.id.status_text);
        ImageView imageView = (ImageView) this.f37926d.findViewById(C3594R.id.status_close);
        this.f37919B = imageView;
        imageView.setOnClickListener(new l());
    }

    /* JADX INFO: renamed from: i */
    private void m41860i() {
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        if (walkNaviDisplayOptionM41022I == null || !walkNaviDisplayOptionM41022I.getIsCustomWNaviRgBarLayout()) {
            if (walkNaviDisplayOptionM41022I == null || walkNaviDisplayOptionM41022I.getIsShowBottomSmallMapUI()) {
                this.f37927e = true;
            } else {
                this.f37927e = false;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public TextView m41869d() {
        return this.f37936n;
    }

    /* JADX INFO: renamed from: e */
    public TextView m41870e() {
        return this.f37935m;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.b$o */
    public class o extends AbstractViewOnClickListenerC7862m {
        private o() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p223p.AbstractViewOnClickListenerC7862m
        /* JADX INFO: renamed from: a */
        public void mo41750a(View view) {
            C7783b.this.m41866a();
            if (C7783b.this.f37925c != null) {
                C7783b.this.f37925c.m41599f(0);
            }
        }

        public /* synthetic */ o(C7783b c7783b, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m41868b(int i10) {
        if (WorkModeConfig.m41893b().m41900d()) {
            this.f37938p.setVisibility(0);
            if (this.f37927e) {
                m41850c();
            } else {
                m41848b();
            }
            if (WorkModeConfig.m41893b().m41902f()) {
                return;
            }
            this.f37943u.setVisibility(8);
            return;
        }
        m41848b();
        m41846a(false);
        View view = this.f37934l;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    public RelativeLayout m41865a(n nVar) {
        this.f37922E = nVar;
        return this.f37928f;
    }

    /* JADX INFO: renamed from: a */
    public void m41867a(int i10) {
        this.f37923F = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m41866a() {
        this.f37938p.setVisibility(8);
        C7699b.m41013m().m41045a((WorkModeConfig.m41893b().m41894a() & (-3)) | 1, false);
        C7699b.m41013m().m41121w().m42363b("normal_nav_btn_has_click", true);
    }
}
