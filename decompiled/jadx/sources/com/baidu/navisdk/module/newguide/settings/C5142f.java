package com.baidu.navisdk.module.newguide.settings;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RadioGroup;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.newguide.settings.drag.C5139a;
import com.baidu.navisdk.module.newguide.settings.model.C5152e;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.newguide.widgets.AbstractC5196b;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.pronavi.jmode.p144ui.DialogC5717a;
import com.baidu.navisdk.util.common.C7278n;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5142f extends AbstractC5196b implements C5139a.b, InterfaceC5146a {

    /* JADX INFO: renamed from: A */
    private final AbstractRunnableC7425b f24823A;

    /* JADX INFO: renamed from: l */
    private FrameLayout f24824l;

    /* JADX INFO: renamed from: m */
    private C5173a f24825m;

    /* JADX INFO: renamed from: n */
    private RecyclerView f24826n;

    /* JADX INFO: renamed from: o */
    private FrameLayout f24827o;

    /* JADX INFO: renamed from: p */
    private C5144h f24828p;

    /* JADX INFO: renamed from: q */
    private ArrayList<C5152e> f24829q;

    /* JADX INFO: renamed from: r */
    private int f24830r;

    /* JADX INFO: renamed from: s */
    private BNSettingExplainSwitchItem.InterfaceC5373c f24831s;

    /* JADX INFO: renamed from: t */
    private View.OnClickListener f24832t;

    /* JADX INFO: renamed from: u */
    private C5144h.a f24833u;

    /* JADX INFO: renamed from: v */
    private BNSettingNewTextRadioGroup.InterfaceC5374a f24834v;

    /* JADX INFO: renamed from: w */
    private boolean f24835w;

    /* JADX INFO: renamed from: x */
    private int f24836x;

    /* JADX INFO: renamed from: y */
    private boolean f24837y;

    /* JADX INFO: renamed from: z */
    private boolean f24838z;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f$a */
    public class a implements BNSettingExplainSwitchItem.InterfaceC5373c {
        public a() {
        }

        @Override // com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem.InterfaceC5373c
        public boolean onChecked(int i10, boolean z10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingPageView", "onChecked: " + i10 + ", isChecked:" + z10);
            }
            if (C5142f.this.f24825m == null) {
                if (!enumC7268i.m38117c()) {
                    return false;
                }
                enumC7268i.m38116c("RGSettingPageView", "onChecked viewmodel == null");
                return false;
            }
            if (i10 == C4662R.id.nav_license_plates_limit_layout) {
                return C5142f.this.f24825m.m24263a(5, z10);
            }
            if (i10 == C4662R.id.nav_license_weight_limit_layout) {
                return C5142f.this.f24825m.m24263a(122661, z10);
            }
            if (i10 == C4662R.id.nav_scale_layout) {
                return C5142f.this.f24825m.m24263a(9, z10);
            }
            if (i10 == C4662R.id.nav_calling_play_layout) {
                return C5142f.this.f24825m.m24263a(14, z10);
            }
            if (i10 == C4662R.id.nav_scenic_setting_layout) {
                return C5142f.this.f24825m.m24263a(16, z10);
            }
            if (i10 == C4662R.id.nav_power_saver_setting_layout) {
                return C5142f.this.f24825m.m24263a(17, z10);
            }
            if (i10 == C4662R.id.nav_new_road_condition_item) {
                return C5142f.this.f24825m.m24263a(32, z10);
            }
            if (i10 == C4662R.id.nav_save_parking_setting_layout) {
                return C5142f.this.f24825m.m24263a(34, z10);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f$b */
    public class b implements BNSettingNewTextRadioGroup.InterfaceC5374a {
        public b() {
        }

        @Override // com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup.InterfaceC5374a
        /* JADX INFO: renamed from: a */
        public void mo23981a(RadioGroup radioGroup, int i10, CharSequence charSequence, int i11) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingPageView", "onCheckedChanged: " + i10 + ", content:" + ((Object) charSequence) + ",position: " + i11);
            }
            int id2 = radioGroup.getId();
            if (id2 == C4662R.id.nsdk_rg_nav_guide_angle_radio_group) {
                C5142f.this.f24825m.m24260a(6, i11);
                return;
            }
            if (id2 == C4662R.id.nav_view_night_mode_selector_rg) {
                C5142f.this.f24825m.m24260a(7, i11);
                return;
            }
            if (id2 == C4662R.id.bn_rg_setting_screen_orientation_group) {
                C5142f.this.f24825m.m24260a(8, i11);
                return;
            }
            if (id2 == C4662R.id.bn_rg_setting_map_state_group) {
                C5142f.this.f24825m.m24260a(35, i11);
                return;
            }
            if (id2 == C4662R.id.nav_view_voice_selector_rg) {
                C5142f.this.f24825m.m24260a(10, i11);
                return;
            }
            if (id2 == C4662R.id.bn_rg_setting_bluetooth_setting_ly) {
                C5142f.this.f24825m.m24260a(12, i11);
                return;
            }
            if (id2 == C4662R.id.nav_view_music_volume_selector_rg) {
                C5142f.this.f24825m.m24260a(13, i11);
            } else if (id2 == C4662R.id.nav_bg_float_setting_selector_rg) {
                C5142f.this.f24825m.m24260a(24, i11);
            } else if (id2 == C4662R.id.style_choose_view) {
                C5142f.this.f24825m.m24260a(30, i11);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f$c */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f$c$a */
        public class a implements DialogInterface.OnDismissListener {
            public a(c cVar) {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
            }
        }

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingPageView", "onClick: " + view);
            }
            int id2 = view.getId();
            if (id2 == C4662R.id.bnav_rg_menu_broadcast_content_select_layout) {
                if (C5142f.this.f24825m != null) {
                    C5142f.this.f24825m.m24276e(11);
                    return;
                }
                return;
            }
            if (id2 == C4662R.id.nav_float_setting_cb) {
                if (C5142f.this.f24825m != null) {
                    C5142f.this.f24825m.m24263a(22, !view.isSelected());
                    return;
                }
                return;
            }
            if (id2 == C4662R.id.bn_rg_menu_cur_super_voice_layout) {
                if (C5142f.this.f24825m != null) {
                    C5142f.this.f24825m.m24276e(25);
                }
            } else {
                if (id2 == C4662R.id.ai_human_setting_view) {
                    DialogC5717a dialogC5717a = new DialogC5717a(((AbstractC7059d) C5142f.this).f34374a);
                    dialogC5717a.setOnDismissListener(new a(this));
                    dialogC5717a.show();
                    C7411b.m39083r().mo21702a("20.0.2.1388", "1");
                    return;
                }
                if (id2 != C4662R.id.ai_continuous_communicate || C5142f.this.f24825m == null) {
                    return;
                }
                C5142f.this.f24825m.m24276e(29);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f$d */
    public class d implements InterfaceC1017b0<ArrayList<C5152e>> {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<C5152e> arrayList) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingPageView", "onChanged: " + arrayList);
            }
            if (C5142f.this.f24829q == null || !C5142f.this.f24829q.equals(arrayList)) {
                C5142f.this.f24829q = arrayList;
                if (C5142f.this.f24828p != null) {
                    C5142f.this.f24828p.m24002a(arrayList);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f$e */
    public class e implements InterfaceC1017b0<Integer> {
        public e(C5142f c5142f) {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingPageView", "onChanged: " + num);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f$f */
    public class f extends AbstractRunnableC7425b {
        public f(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (C5142f.this.f24826n != null) {
                C5142f.this.f24826n.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.f$g */
    public interface g {
    }

    public C5142f(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, FrameLayout frameLayout, int i10, int i11) {
        super(context, viewGroup, interfaceC7030a);
        this.f24835w = true;
        this.f24836x = 0;
        this.f24837y = false;
        this.f24838z = false;
        this.f24823A = new f("BNHideSetting");
        this.f24836x = i11;
        m23963a(i10, frameLayout);
    }

    /* JADX INFO: renamed from: V */
    private void m23956V() {
        if (this.f24825m != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingPageView", "addObserver: mPageViewModel != null");
                return;
            }
            return;
        }
        C5173a c5173a = (C5173a) m24588R().m5379a(C5173a.class);
        this.f24825m = c5173a;
        c5173a.m24261a(this.f34376c);
        this.f24825m.m24269c().observe(this, new d());
        this.f24825m.m24270c(20).observe(this, new e(this));
    }

    /* JADX INFO: renamed from: W */
    private void m23957W() {
        if (this.f24835w) {
            C7424a.m39130a(this.f24823A);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m23958X() {
        this.f24831s = new a();
        this.f24834v = new b();
        this.f24832t = new c();
    }

    /* JADX INFO: renamed from: Y */
    private void m23959Y() {
        if (this.f24827o == null) {
            this.f24827o = (FrameLayout) this.f24824l.findViewById(C4662R.id.bn_rg_setting_page_recycle_container);
            m23972a(this.f24830r, this.f24836x);
            m23978e(this.f24836x);
        }
        if (this.f24826n == null) {
            RecyclerView recyclerView = (RecyclerView) this.f24824l.findViewById(C4662R.id.bn_rg_setting_page_recycle);
            this.f24826n = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f34374a));
            this.f24826n.setFocusableInTouchMode(false);
            boolean zM23105a = C5032a.m23099b().m23105a("setting_opt_perf", true);
            this.f24835w = zM23105a;
            if (zM23105a) {
                this.f24826n.setVisibility(8);
                this.f24826n.setHasFixedSize(true);
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m23960Z() {
        if (!this.f24835w) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingPageView", "optimizePerf = false");
                return;
            }
            return;
        }
        this.f24838z = false;
        if (this.f24837y) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGSettingPageView", "readyToHide in iCar");
            }
            C7424a.m39137c(this.f24823A);
            return;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGSettingPageView", "readyToHide in normal");
        }
        C7424a.m39134a(this.f24823A, 3000L);
    }

    /* JADX INFO: renamed from: a0 */
    private void m23964a0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingPageView", "startShow");
        }
        if (this.f24835w) {
            m23957W();
            RecyclerView recyclerView = this.f24826n;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
                this.f24838z = true;
            }
        }
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.b
    /* JADX INFO: renamed from: B */
    public void mo23944B() {
    }

    /* JADX INFO: renamed from: S */
    public void m23969S() {
        RecyclerView recyclerView = this.f24826n;
        if (recyclerView == null || !recyclerView.canScrollVertically(-1)) {
            return;
        }
        this.f24826n.scrollToPosition(0);
    }

    /* JADX INFO: renamed from: T */
    public boolean m23970T() {
        return false;
    }

    /* JADX INFO: renamed from: U */
    public void m23971U() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingPageView", "onNavPageToTop: ");
        }
        C5173a c5173a = this.f24825m;
        if (c5173a != null) {
            c5173a.m24297u();
            this.f24825m.m24290n();
            this.f24825m.m24293q();
            this.f24825m.m24291o();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23972a(int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        this.f24830r = i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingPageView", "updateRecyclerViewHeight: " + i10 + ", mRecyclerViewMarginBottom:0," + i11);
        }
        FrameLayout frameLayout = this.f24827o;
        if (frameLayout == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()) == null) {
            return;
        }
        marginLayoutParams.width = -1;
        marginLayoutParams.height = i10;
        if (i11 != 2) {
            marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_height);
        } else if (this.f24837y) {
            marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_eta_height);
        } else {
            marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_height_land);
        }
        this.f24827o.setLayoutParams(marginLayoutParams);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.b
    /* JADX INFO: renamed from: c0 */
    public void mo23945c0() {
    }

    /* JADX INFO: renamed from: d */
    public void m23977d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingPageView", "setIsICar to " + z10);
        }
        this.f24837y = z10;
    }

    /* JADX INFO: renamed from: e */
    public void m23978e(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingPageView", "updateRecyclerViewWidth: ," + i10);
        }
        FrameLayout frameLayout = this.f24827o;
        if (frameLayout == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()) == null) {
            return;
        }
        marginLayoutParams.width = -1;
        marginLayoutParams.height = this.f24830r;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        if (i10 == 2 && this.f24837y) {
            marginLayoutParams.leftMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
            marginLayoutParams.rightMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        }
        this.f24827o.setLayoutParams(marginLayoutParams);
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.AbstractC5196b, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        super.mo23955g();
        m23959Y();
        m23956V();
        if (this.f24828p == null) {
            C5144h c5144h = new C5144h(this.f24829q, this);
            this.f24828p = c5144h;
            c5144h.m23999a(this.f24832t, this.f24834v, this.f24833u, this.f24831s);
            RecyclerView recyclerView = this.f24826n;
            if (recyclerView != null) {
                recyclerView.setAdapter(this.f24828p);
            }
        }
        C7411b.m39083r().m39086a("31.0.1.1604", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "1");
        this.f24825m.m24268b(false);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: h */
    public void mo23869h() {
        super.mo23869h();
    }

    @Override // com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a
    /* JADX INFO: renamed from: q */
    public C5173a mo23979q() {
        return this.f24825m;
    }

    @Override // com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a
    /* JADX INFO: renamed from: s */
    public LifecycleOwner mo23980s() {
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m23963a(int i10, FrameLayout frameLayout) {
        this.f24824l = frameLayout;
        this.f24830r = i10;
        m23958X();
    }

    /* JADX INFO: renamed from: a */
    public void m23976a(g gVar) {
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.AbstractC5196b, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        this.f24836x = i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingPageView", "orientationChanged: " + i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        C5173a c5173a = this.f24825m;
        if (c5173a != null) {
            c5173a.m24262a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23975a(EnumC4915u enumC4915u, EnumC4915u enumC4915u2, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingPageView", "onStatusChanged to " + enumC4915u2);
        }
        if (enumC4915u2 == EnumC4915u.BOTTOM) {
            m23960Z();
            return;
        }
        m23964a0();
        this.f24825m.m24297u();
        this.f24825m.m24271c(true);
    }

    /* JADX INFO: renamed from: a */
    public void m23974a(EnumC4915u enumC4915u, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingPageView", "curSt = " + enumC4915u + " scrollY = " + i10 + " iRecyclerViewVisible = " + this.f24838z);
        }
        EnumC4915u enumC4915u2 = EnumC4915u.BOTTOM;
        if (enumC4915u == enumC4915u2 && !this.f24838z && i10 > 100) {
            m23964a0();
            this.f24825m.m24297u();
            this.f24825m.m24271c(true);
        } else if (enumC4915u == enumC4915u2 && i10 == 0 && this.f24838z) {
            m23960Z();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23973a(int i10, int i11, Intent intent) {
        C5173a c5173a;
        C5173a c5173a2;
        C5173a c5173a3;
        if (i10 == 4101) {
            if (!C7278n.m38183c(C4665a.m20958c().m20959a()) || (c5173a3 = this.f24825m) == null) {
                return;
            }
            c5173a3.m24280f(true);
            return;
        }
        if (i10 == 3001) {
            if (!C4666b.m21057f("android.settings.action.MANAGE_OVERLAY_PERMISSION") || (c5173a2 = this.f24825m) == null) {
                return;
            }
            c5173a2.m24274d(true);
            return;
        }
        if (i10 == 3006 && BNSettingManager.hasPipPermission() && (c5173a = this.f24825m) != null) {
            c5173a.m24274d(true);
        }
    }
}
