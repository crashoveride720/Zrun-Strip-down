package com.baidu.navisdk.module.newguide.settings;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.AbstractC1259a;
import androidx.viewpager.widget.ViewPager;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.commontool.InterfaceC4548b;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4693i;
import com.baidu.navisdk.framework.interfaces.InterfaceC4707m;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4716d;
import com.baidu.navisdk.module.asr.C4965a;
import com.baidu.navisdk.module.newguide.settings.customguideui.C5136a;
import com.baidu.navisdk.module.newguide.settings.customguideui.C5137b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNCommonTitleBar;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.base.MsgField;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC5138d implements InterfaceC4716d, InterfaceC4693i, View.OnClickListener {

    /* JADX INFO: renamed from: A */
    private C5136a f24754A;

    /* JADX INFO: renamed from: B */
    private View f24755B;

    /* JADX INFO: renamed from: C */
    private View f24756C;

    /* JADX INFO: renamed from: D */
    private RadioGroup f24757D;

    /* JADX INFO: renamed from: E */
    private RadioButton f24758E;

    /* JADX INFO: renamed from: F */
    private RadioButton f24759F;

    /* JADX INFO: renamed from: G */
    private RadioGroup f24760G;

    /* JADX INFO: renamed from: H */
    private RadioButton f24761H;

    /* JADX INFO: renamed from: I */
    private RadioButton f24762I;

    /* JADX INFO: renamed from: J */
    private RadioButton f24763J;

    /* JADX INFO: renamed from: K */
    private LinearLayoutManager f24764K;

    /* JADX INFO: renamed from: L */
    private Context f24765L;

    /* JADX INFO: renamed from: M */
    private InterfaceC4548b f24766M;

    /* JADX INFO: renamed from: a */
    private View f24767a;

    /* JADX INFO: renamed from: b */
    private BNCommonTitleBar f24768b;

    /* JADX INFO: renamed from: c */
    private ConstraintLayout f24769c;

    /* JADX INFO: renamed from: d */
    private ScrollView f24770d;

    /* JADX INFO: renamed from: e */
    private View f24771e;

    /* JADX INFO: renamed from: f */
    private View f24772f;

    /* JADX INFO: renamed from: g */
    private View f24773g;

    /* JADX INFO: renamed from: h */
    private View f24774h;

    /* JADX INFO: renamed from: i */
    private View f24775i;

    /* JADX INFO: renamed from: j */
    private ImageView f24776j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f24777k;

    /* JADX INFO: renamed from: l */
    private View f24778l;

    /* JADX INFO: renamed from: m */
    private View f24779m;

    /* JADX INFO: renamed from: n */
    private View f24780n;

    /* JADX INFO: renamed from: o */
    private TextView f24781o;

    /* JADX INFO: renamed from: p */
    private ImageView f24782p;

    /* JADX INFO: renamed from: q */
    private ImageView f24783q;

    /* JADX INFO: renamed from: r */
    private View f24784r;

    /* JADX INFO: renamed from: s */
    private TextView f24785s;

    /* JADX INFO: renamed from: t */
    private TextView f24786t;

    /* JADX INFO: renamed from: u */
    private TextView f24787u;

    /* JADX INFO: renamed from: v */
    private ViewPager f24788v;

    /* JADX INFO: renamed from: w */
    private AbstractC1259a f24789w;

    /* JADX INFO: renamed from: x */
    private ArrayList<View> f24790x = new ArrayList<>();

    /* JADX INFO: renamed from: y */
    private ArrayList<C5137b> f24791y = new ArrayList<>();

    /* JADX INFO: renamed from: z */
    private RecyclerView f24792z;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$a */
    public class a implements C5137b.a {
        public a() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5137b.a
        /* JADX INFO: renamed from: a */
        public void mo23907a(int i10, boolean z10) {
            ViewOnClickListenerC5138d.this.f24770d.fullScroll(33);
            ViewOnClickListenerC5138d viewOnClickListenerC5138d = ViewOnClickListenerC5138d.this;
            if (z10) {
                viewOnClickListenerC5138d.f24777k.setVisibility(0);
            } else {
                viewOnClickListenerC5138d.f24777k.setVisibility(4);
            }
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23902a(z10);
            BNCommSettingManager.getInstance().putIsShowLaneLine(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$b */
    public class b implements C5137b.a {
        public b() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5137b.a
        /* JADX INFO: renamed from: a */
        public void mo23907a(int i10, boolean z10) {
            ViewOnClickListenerC5138d.this.f24770d.fullScroll(33);
            ViewOnClickListenerC5138d viewOnClickListenerC5138d = ViewOnClickListenerC5138d.this;
            if (z10) {
                viewOnClickListenerC5138d.f24778l.setVisibility(0);
            } else {
                viewOnClickListenerC5138d.f24778l.setVisibility(4);
            }
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23902a(z10);
            BNCommSettingManager.getInstance().putIsShowSpeedClock(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$c */
    public class c implements C5137b.a {
        public c() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5137b.a
        /* JADX INFO: renamed from: a */
        public void mo23907a(int i10, boolean z10) {
            ViewOnClickListenerC5138d.this.f24770d.fullScroll(33);
            ViewOnClickListenerC5138d viewOnClickListenerC5138d = ViewOnClickListenerC5138d.this;
            if (z10) {
                viewOnClickListenerC5138d.f24780n.setVisibility(0);
            } else {
                viewOnClickListenerC5138d.f24780n.setVisibility(4);
            }
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23902a(z10);
            BNCommSettingManager.getInstance().putIsShowHighSpeedPanel(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$d */
    public class d implements C5137b.a {
        public d() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5137b.a
        /* JADX INFO: renamed from: a */
        public void mo23907a(int i10, boolean z10) {
            ViewOnClickListenerC5138d.this.f24770d.smoothScrollTo((int) ViewOnClickListenerC5138d.this.f24781o.getX(), (int) ViewOnClickListenerC5138d.this.f24781o.getY());
            ViewOnClickListenerC5138d viewOnClickListenerC5138d = ViewOnClickListenerC5138d.this;
            if (z10) {
                viewOnClickListenerC5138d.f24781o.setVisibility(0);
            } else {
                viewOnClickListenerC5138d.f24781o.setVisibility(4);
            }
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23902a(z10);
            BNCommSettingManager.getInstance().putIsShowCurrentRoad(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$e */
    public class e implements C5137b.a {
        public e() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5137b.a
        /* JADX INFO: renamed from: a */
        public void mo23907a(int i10, boolean z10) {
            ViewOnClickListenerC5138d.this.f24770d.smoothScrollTo((int) ViewOnClickListenerC5138d.this.f24782p.getX(), (int) ViewOnClickListenerC5138d.this.f24782p.getY());
            ViewOnClickListenerC5138d viewOnClickListenerC5138d = ViewOnClickListenerC5138d.this;
            if (z10) {
                viewOnClickListenerC5138d.f24782p.setVisibility(0);
            } else {
                viewOnClickListenerC5138d.f24782p.setVisibility(4);
            }
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23902a(z10);
            BNCommSettingManager.getInstance().putIsShowCarDirCompass(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$f */
    public class f implements C5137b.a {
        public f() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5137b.a
        /* JADX INFO: renamed from: a */
        public void mo23907a(int i10, boolean z10) {
            ViewOnClickListenerC5138d.this.f24770d.smoothScrollTo((int) ViewOnClickListenerC5138d.this.f24779m.getX(), (int) ViewOnClickListenerC5138d.this.f24779m.getY());
            ViewOnClickListenerC5138d viewOnClickListenerC5138d = ViewOnClickListenerC5138d.this;
            if (z10) {
                viewOnClickListenerC5138d.f24779m.setVisibility(0);
            } else {
                viewOnClickListenerC5138d.f24779m.setVisibility(4);
            }
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23902a(z10);
            BNCommSettingManager.getInstance().setShowCarLogoToEnd(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$g */
    public class g implements C5137b.a {
        public g() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5137b.a
        /* JADX INFO: renamed from: a */
        public void mo23907a(int i10, boolean z10) {
            ViewOnClickListenerC5138d.this.f24770d.fullScroll(33);
            ViewOnClickListenerC5138d viewOnClickListenerC5138d = ViewOnClickListenerC5138d.this;
            if (z10) {
                viewOnClickListenerC5138d.f24783q.setVisibility(0);
            } else {
                viewOnClickListenerC5138d.f24783q.setVisibility(4);
            }
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23902a(z10);
            BNCommSettingManager.getInstance().putIsShowXiaoDu(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$h */
    public class h implements InterfaceC4548b {
        public h() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (i10 == 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                return;
                            }
                        }
                    }
                    ViewOnClickListenerC5138d.this.m23933p(false);
                    return;
                }
                ViewOnClickListenerC5138d.this.m23933p(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$i */
    public class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f24801a;

        public i(Context context) {
            this.f24801a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = this.f24801a;
            if (context instanceof Activity) {
                ((Activity) context).onBackPressed();
            } else {
                ViewOnClickListenerC5138d.this.onBackPressed();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$j */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC5138d.this.f24779m.setPivotX(ViewOnClickListenerC5138d.this.f24779m.getWidth());
            ViewOnClickListenerC5138d.this.f24779m.setPivotY(LlmConfig.TEMPERATURE_MIN);
            ViewOnClickListenerC5138d.this.f24779m.setRotation(38.0f);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$k */
    public class k implements RadioGroup.OnCheckedChangeListener {
        public k() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            int i11 = 0;
            if (i10 == C4662R.id.nav_default_mode_rb) {
                ViewOnClickListenerC5138d.this.f24770d.fullScroll(33);
                ViewOnClickListenerC5138d.this.f24772f.setVisibility(4);
                ViewOnClickListenerC5138d.this.f24771e.setVisibility(0);
                ViewOnClickListenerC5138d.this.m23935z0();
                BNCommSettingManager.getInstance().setSimpleGuideMode(0);
                C7411b.m39083r().m39087a("3.5.k", "1", null, null);
            } else if (i10 == C4662R.id.nav_simple_mode_rb) {
                ViewOnClickListenerC5138d.this.f24770d.fullScroll(33);
                ViewOnClickListenerC5138d.this.f24772f.setVisibility(0);
                ViewOnClickListenerC5138d.this.f24771e.setVisibility(4);
                ViewOnClickListenerC5138d.this.m23908A0();
                i11 = 1;
                BNCommSettingManager.getInstance().setSimpleGuideMode(1);
                C7411b.m39083r().m39087a("3.5.k", "0", null, null);
            }
            C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
            if (c5758aM34233j != null) {
                c5758aM34233j.m20786j().m19141e("RGGuidePanelModelService").m19123a(MsgField.IMSG_DEVICE_NOT_SUPPORT).m19124a(Integer.valueOf(i11)).m19126a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$l */
    public class l implements C5136a.b {
        public l() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5136a.b
        /* JADX INFO: renamed from: a */
        public void mo23901a(int i10, boolean z10) {
            if (ViewOnClickListenerC5138d.this.f24791y == null || ViewOnClickListenerC5138d.this.f24791y.isEmpty()) {
                return;
            }
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23906d().mo23907a(i10, z10);
            C7411b.m39083r().m39087a("3.5.t", String.valueOf(i10 + 1), String.valueOf(z10 ? 1 : 0), null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$m */
    public class m extends AbstractC1259a {
        public m() {
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
            viewGroup.removeView(ViewOnClickListenerC5138d.this.m23936B().get(i10));
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public int getCount() {
            return ViewOnClickListenerC5138d.this.m23936B().size();
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public Object instantiateItem(ViewGroup viewGroup, int i10) {
            viewGroup.removeView(ViewOnClickListenerC5138d.this.m23936B().get(i10));
            viewGroup.addView(ViewOnClickListenerC5138d.this.m23936B().get(i10));
            return ViewOnClickListenerC5138d.this.m23936B().get(i10);
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$n */
    public class n implements ViewPager.InterfaceC1254j {
        public n() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageSelected(int i10) {
            if (i10 == 0) {
                ViewOnClickListenerC5138d.this.m23938y0();
            } else {
                if (i10 != 1) {
                    return;
                }
                ViewOnClickListenerC5138d.this.m23937c0();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$o */
    public class o implements RadioGroup.OnCheckedChangeListener {
        public o() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            if (i10 == C4662R.id.nav_overview_thumbnail_rb) {
                ViewOnClickListenerC5138d.this.f24770d.smoothScrollTo((int) ViewOnClickListenerC5138d.this.f24776j.getX(), (int) ViewOnClickListenerC5138d.this.f24776j.getY());
                ViewOnClickListenerC5138d.this.f24776j.setVisibility(0);
                ViewOnClickListenerC5138d.this.f24773g.setVisibility(4);
                ViewOnClickListenerC5138d.this.f24774h.setVisibility(4);
                ViewOnClickListenerC5138d.this.f24775i.setBackgroundResource(C4662R.drawable.bnav_rg_custom_setting_bottom_bg);
                BNCommSettingManager.getInstance().setIsShowMapSwitch(0);
                C7411b.m39083r().m39087a("3.5.p.1", null, null, "1");
                return;
            }
            if (i10 == C4662R.id.nav_overview_road_condition_rb) {
                ViewOnClickListenerC5138d.this.f24770d.smoothScrollTo((int) ViewOnClickListenerC5138d.this.f24773g.getX(), (int) ViewOnClickListenerC5138d.this.f24773g.getY());
                ViewOnClickListenerC5138d.this.f24776j.setVisibility(4);
                ViewOnClickListenerC5138d.this.f24773g.setVisibility(0);
                ViewOnClickListenerC5138d.this.f24774h.setVisibility(0);
                ViewOnClickListenerC5138d.this.f24775i.setBackgroundResource(C4662R.drawable.bnav_rg_custom_setting_bottom_bg);
                BNCommSettingManager.getInstance().setIsShowMapSwitch(1);
                C7411b.m39083r().m39087a("3.5.p.2", null, null, "1");
                return;
            }
            if (i10 == C4662R.id.nav_overview_arc_condition_rb) {
                ViewOnClickListenerC5138d.this.f24770d.smoothScrollTo((int) ViewOnClickListenerC5138d.this.f24773g.getX(), (int) ViewOnClickListenerC5138d.this.f24773g.getY());
                ViewOnClickListenerC5138d.this.f24776j.setVisibility(4);
                ViewOnClickListenerC5138d.this.f24773g.setVisibility(4);
                ViewOnClickListenerC5138d.this.f24774h.setVisibility(4);
                ViewOnClickListenerC5138d.this.f24775i.setBackgroundResource(C4662R.drawable.bnav_rg_custom_setting_bottom_road_bg);
                BNCommSettingManager.getInstance().setIsShowMapSwitch(3);
                C7411b.m39083r().m39087a("35.0.1.1427", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.d$p */
    public class p implements C5137b.a {
        public p() {
        }

        @Override // com.baidu.navisdk.module.newguide.settings.customguideui.C5137b.a
        /* JADX INFO: renamed from: a */
        public void mo23907a(int i10, boolean z10) {
            ((C5137b) ViewOnClickListenerC5138d.this.f24791y.get(i10)).m23902a(z10);
            BNCommSettingManager.getInstance().setPrefRealEnlargementNavi(z10);
            if (z10) {
                C7411b.m39083r().m39087a("3.5.r", "1", null, "1");
            } else {
                C7411b.m39083r().m39087a("3.5.r", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public void m23908A0() {
        if (this.f24777k != null) {
            C0724d c0724d = new C0724d();
            c0724d.m3609o(this.f24769c);
            c0724d.m3612r(this.f24777k.getId(), 3, this.f24772f.getId(), 3);
            c0724d.m3604i(this.f24769c);
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) this.f24777k.getLayoutParams();
            c0718b.setMarginStart(0);
            c0718b.setMargins(0, 0, 0, 0);
            this.f24777k.setLayoutParams(c0718b);
        }
    }

    /* JADX INFO: renamed from: B0 */
    private void m23909B0() {
        if (this.f24766M == null) {
            this.f24766M = new h();
        }
    }

    /* JADX INFO: renamed from: C0 */
    private void m23910C0() {
        RadioGroup radioGroup = this.f24760G;
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(new o());
        }
    }

    /* JADX INFO: renamed from: D0 */
    private void m23911D0() {
        if (!m23936B().isEmpty()) {
            m23936B().clear();
        }
        m23936B().add(this.f24756C);
        m23936B().add(this.f24792z);
    }

    /* JADX INFO: renamed from: E0 */
    private void m23912E0() {
        int simpleGuideMode = BNCommSettingManager.getInstance().getSimpleGuideMode();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CustomGuideUIView", "获取的面板模式为：" + simpleGuideMode + "（0：经典模式 1：简约模式）");
        }
        if (simpleGuideMode == 0) {
            this.f24759F.setChecked(true);
        } else if (simpleGuideMode == 1) {
            this.f24758E.setChecked(true);
        }
        int isShowMapSwitch = BNCommSettingManager.getInstance().getIsShowMapSwitch();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CustomGuideUIView", "获取的缩略图模式为：" + simpleGuideMode + "（0x0：缩略图 0x1：路况条）");
        }
        if (isShowMapSwitch == 0) {
            this.f24776j.setVisibility(0);
            this.f24773g.setVisibility(4);
            this.f24774h.setVisibility(4);
            this.f24775i.setBackgroundResource(C4662R.drawable.bnav_rg_custom_setting_bottom_bg);
            this.f24761H.setChecked(true);
        } else if (isShowMapSwitch == 1) {
            this.f24776j.setVisibility(4);
            this.f24773g.setVisibility(0);
            this.f24774h.setVisibility(0);
            this.f24775i.setBackgroundResource(C4662R.drawable.bnav_rg_custom_setting_bottom_bg);
            this.f24762I.setChecked(true);
        } else if (isShowMapSwitch == 3) {
            this.f24776j.setVisibility(4);
            this.f24773g.setVisibility(4);
            this.f24774h.setVisibility(4);
            this.f24775i.setBackgroundResource(C4662R.drawable.bnav_rg_custom_setting_bottom_road_bg);
            this.f24763J.setChecked(true);
        }
        boolean zIsShowSpeedClock = BNCommSettingManager.getInstance().isShowSpeedClock();
        View view = this.f24778l;
        if (zIsShowSpeedClock) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
        boolean zIsShowLaneLine = BNCommSettingManager.getInstance().isShowLaneLine();
        LinearLayout linearLayout = this.f24777k;
        if (zIsShowLaneLine) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(4);
        }
        boolean zIsShowHighSpeedPanel = BNCommSettingManager.getInstance().isShowHighSpeedPanel();
        View view2 = this.f24780n;
        if (zIsShowHighSpeedPanel) {
            view2.setVisibility(0);
        } else {
            view2.setVisibility(4);
        }
        boolean zIsShowCarDirCompass = BNCommSettingManager.getInstance().isShowCarDirCompass();
        ImageView imageView = this.f24782p;
        if (zIsShowCarDirCompass) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        boolean showCarLogoToEnd = BNCommSettingManager.getInstance().getShowCarLogoToEnd();
        View view3 = this.f24779m;
        if (showCarLogoToEnd) {
            view3.setVisibility(0);
        } else {
            view3.setVisibility(4);
        }
        boolean zIsShowCurrentRoad = BNCommSettingManager.getInstance().isShowCurrentRoad();
        TextView textView = this.f24781o;
        if (zIsShowCurrentRoad) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m23913F0() {
        if (!this.f24791y.isEmpty()) {
            this.f24791y.clear();
        }
        this.f24791y.add(new C5137b(C4662R.drawable.nsdk_custom_guide_road_enlarge, "路口放大图", new p(), BNCommSettingManager.getInstance().getPrefRealEnlargementNavi()));
        this.f24791y.add(new C5137b(C4662R.drawable.nsdk_custom_guide_lane_line, "路口车道线", new a(), BNCommSettingManager.getInstance().isShowLaneLine()));
        this.f24791y.add(new C5137b(C4662R.drawable.nsdk_custom_guide_speed_clock, "速度码表", new b(), BNCommSettingManager.getInstance().isShowSpeedClock()));
        this.f24791y.add(new C5137b(C4662R.drawable.nsdk_custom_guide_highway_info, "高速信息", new c(), BNCommSettingManager.getInstance().isShowHighSpeedPanel()));
        this.f24791y.add(new C5137b(C4662R.drawable.nsdk_custom_guide_road_name, "当前路名", new d(), BNCommSettingManager.getInstance().isShowCurrentRoad()));
        this.f24791y.add(new C5137b(C4662R.drawable.nsdk_custom_guide_compass, "方向罗盘", new e(), BNCommSettingManager.getInstance().isShowCarDirCompass()));
        this.f24791y.add(new C5137b(C4662R.drawable.nsdk_custom_guide_red_line, "终点连线", new f(), BNCommSettingManager.getInstance().getShowCarLogoToEnd()));
        if (C4820j.m21710e()) {
            this.f24791y.add(new C5137b(C4662R.drawable.nsdk_custom_guide_xiaodu, "小度语音", new g(), BNCommSettingManager.getInstance().isShowXiaoDu()));
        }
    }

    /* JADX INFO: renamed from: a */
    private View m23914a(Context context, View view) {
        View viewM37783a = C7080b.m37783a(context, C4662R.layout.nsdk_layout_custom_guide, (ViewGroup) view, false);
        if (viewM37783a == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("CustomGuideUIView", "onCreateView view == null");
            }
            if (!enumC7268i.m38114b()) {
                return null;
            }
            enumC7268i.m38108a("CustomGuideUIView", new Exception("view == null"));
            return null;
        }
        viewM37783a.setOnClickListener(this);
        this.f24767a = viewM37783a.findViewById(C4662R.id.ugc_map_report_statusbar_view);
        BNCommonTitleBar bNCommonTitleBar = (BNCommonTitleBar) viewM37783a.findViewById(C4662R.id.custom_navi_title_bar);
        this.f24768b = bNCommonTitleBar;
        bNCommonTitleBar.setLeftOnClickedListener(new i(context));
        this.f24769c = (ConstraintLayout) viewM37783a.findViewById(C4662R.id.custom_navi_base_page);
        this.f24770d = (ScrollView) viewM37783a.findViewById(C4662R.id.panel);
        this.f24771e = viewM37783a.findViewById(C4662R.id.top_panel);
        this.f24772f = viewM37783a.findViewById(C4662R.id.simple_top_panel);
        this.f24773g = viewM37783a.findViewById(C4662R.id.road_condition);
        this.f24774h = viewM37783a.findViewById(C4662R.id.road_condition_logo);
        this.f24776j = (ImageView) viewM37783a.findViewById(C4662R.id.custom_navi_thumbnail);
        this.f24775i = viewM37783a.findViewById(C4662R.id.road_new_prediction_info);
        this.f24778l = viewM37783a.findViewById(C4662R.id.speed_clock);
        this.f24783q = (ImageView) viewM37783a.findViewById(C4662R.id.xd_voice_btn);
        this.f24777k = (LinearLayout) viewM37783a.findViewById(C4662R.id.custom_lane_line);
        this.f24781o = (TextView) viewM37783a.findViewById(C4662R.id.road_name);
        this.f24782p = (ImageView) viewM37783a.findViewById(C4662R.id.compass);
        this.f24780n = viewM37783a.findViewById(C4662R.id.highway_info);
        View viewFindViewById = viewM37783a.findViewById(C4662R.id.red_line);
        this.f24779m = viewFindViewById;
        viewFindViewById.post(new j());
        this.f24785s = (TextView) viewM37783a.findViewById(C4662R.id.con_board);
        this.f24786t = (TextView) viewM37783a.findViewById(C4662R.id.con_image);
        this.f24787u = (TextView) viewM37783a.findViewById(C4662R.id.con_road);
        this.f24785s.setOnClickListener(this);
        this.f24786t.setOnClickListener(this);
        this.f24787u.setOnClickListener(this);
        this.f24784r = viewM37783a.findViewById(C4662R.id.cur_line);
        this.f24788v = (ViewPager) viewM37783a.findViewById(C4662R.id.custom_pager);
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("CustomGuideUIView", "initView(),mPager.getCurrentItem():" + this.f24788v.getCurrentItem());
        }
        View viewM37783a2 = C7080b.m37783a(context, C4662R.layout.nsdk_layout_custom_board, this.f24788v, false);
        this.f24755B = viewM37783a2;
        RadioGroup radioGroup = (RadioGroup) viewM37783a2.findViewById(C4662R.id.nav_simple_guide_mode_selector_rg);
        this.f24757D = radioGroup;
        radioGroup.setOnCheckedChangeListener(new k());
        this.f24759F = (RadioButton) this.f24755B.findViewById(C4662R.id.nav_default_mode_rb);
        this.f24758E = (RadioButton) this.f24755B.findViewById(C4662R.id.nav_simple_mode_rb);
        View viewM37783a3 = C7080b.m37783a(context, C4662R.layout.nsdk_layout_custom_road, this.f24788v, false);
        this.f24756C = viewM37783a3;
        this.f24760G = (RadioGroup) viewM37783a3.findViewById(C4662R.id.nav_view_overview_selector_rg);
        this.f24761H = (RadioButton) this.f24756C.findViewById(C4662R.id.nav_overview_thumbnail_rb);
        this.f24762I = (RadioButton) this.f24756C.findViewById(C4662R.id.nav_overview_road_condition_rb);
        this.f24763J = (RadioButton) this.f24756C.findViewById(C4662R.id.nav_overview_arc_condition_rb);
        this.f24792z = new RecyclerView(context);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.f24764K = linearLayoutManager;
        this.f24792z.setLayoutManager(linearLayoutManager);
        C5136a c5136a = new C5136a(this.f24791y, context);
        this.f24754A = c5136a;
        c5136a.m23898a(new l());
        this.f24792z.setAdapter(this.f24754A);
        m23911D0();
        this.f24789w = new m();
        this.f24788v.addOnPageChangeListener(new n());
        this.f24788v.setAdapter(this.f24789w);
        m23933p(C7080b.m37800b());
        return viewM37783a;
    }

    /* JADX INFO: renamed from: b */
    private View m23917b(Context context, View view) {
        this.f24765L = context;
        View viewM23914a = m23914a(context, view);
        if (viewM23914a == null) {
            return null;
        }
        m23913F0();
        m23912E0();
        m23910C0();
        return viewM23914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m23933p(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CustomGuideUIView", "onDayNightChanged: " + z10);
        }
        BNCommonTitleBar bNCommonTitleBar = this.f24768b;
        if (bNCommonTitleBar != null) {
            if (z10) {
                bNCommonTitleBar.setLeftImageViewSrc(C7080b.m37806f(C4662R.drawable.bnav_common_titlebar_ic_back_new));
            } else {
                bNCommonTitleBar.setLeftImageViewSrc(C7080b.m37802c(C4662R.drawable.bnav_titlebar_ic_back_normal, false));
            }
            this.f24768b.setTitleBarBackgroundColor(C7080b.m37778a(C4662R.color.nsdk_rg_custom_default_white, z10));
            this.f24768b.setMiddleTextColor(C7080b.m37778a(C4662R.color.nsdk_rg_custom_title_color, z10));
            this.f24768b.setTitleBarDivideLineBackgroudColor(C7080b.m37778a(C4662R.color.nsdk_rg_custom_divide_line_color, z10));
        }
        View view = this.f24767a;
        if (view != null) {
            view.setBackgroundColor(C7080b.m37778a(C4662R.color.nsdk_rg_custom_default_white, z10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public void m23935z0() {
        if (this.f24777k != null) {
            C0724d c0724d = new C0724d();
            c0724d.m3609o(this.f24769c);
            c0724d.m3612r(this.f24777k.getId(), 3, this.f24771e.getId(), 4);
            c0724d.m3604i(this.f24769c);
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) this.f24777k.getLayoutParams();
            c0718b.setMargins(0, 15, 0, 0);
            this.f24777k.setLayoutParams(c0718b);
        }
    }

    /* JADX INFO: renamed from: B */
    public ArrayList<View> m23936B() {
        return this.f24790x;
    }

    /* JADX INFO: renamed from: c0 */
    public void m23937c0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CustomGuideUIView", "curline移动前的translationX为：" + this.f24784r.getTranslationX());
        }
        View view = this.f24784r;
        ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), this.f24786t.getX()).setDuration(250L).start();
        this.f24785s.setTypeface(Typeface.defaultFromStyle(0));
        this.f24787u.setTypeface(Typeface.defaultFromStyle(0));
        this.f24786t.setTypeface(Typeface.defaultFromStyle(1));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CustomGuideUIView", "curline移动后的translationX为：" + this.f24784r.getTranslationX());
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onActivityResult(int i10, int i11, Intent intent) {
    }

    public boolean onBackPressed() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onBackground() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C4662R.id.con_road) {
            this.f24788v.setCurrentItem(0);
            if (this.f24784r.getTranslationX() != this.f24787u.getX()) {
                m23938y0();
            }
        }
        if (view.getId() == C4662R.id.con_image) {
            this.f24788v.setCurrentItem(1);
            if (this.f24784r.getTranslationX() != this.f24786t.getX()) {
                m23937c0();
            }
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onDestroy() {
        if (C4820j.m21710e()) {
            C4965a.m22720b().m22722a(true);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onForeground() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onPause() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onResume() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStart() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStop() {
    }

    /* JADX INFO: renamed from: y0 */
    public void m23938y0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CustomGuideUIView", "curline移动前的translationX为：" + this.f24784r.getTranslationX());
        }
        View view = this.f24784r;
        ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), this.f24787u.getX()).setDuration(250L).start();
        this.f24785s.setTypeface(Typeface.defaultFromStyle(0));
        this.f24787u.setTypeface(Typeface.defaultFromStyle(1));
        this.f24786t.setTypeface(Typeface.defaultFromStyle(0));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CustomGuideUIView", "curline移动后的translationX为：" + this.f24784r.getTranslationX());
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public void mo21221a(Context context, Bundle bundle) {
        m23909B0();
        if (C4820j.m21710e()) {
            C4965a.m22720b().m22722a(false);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public View mo21220a(Activity activity, Bundle bundle, View view) {
        if (this.f24788v != null) {
            EnumC7268i.PRO_NAV.m38122e("CustomGuideUIView", "onCreateView(),mPager.getCurrentItem():" + this.f24788v.getCurrentItem());
        }
        return m23917b(activity, view);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4716d
    /* JADX INFO: renamed from: a */
    public void mo21253a(InterfaceC4707m interfaceC4707m) {
    }
}
