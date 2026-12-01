package com.baidu.navisdk.module.newguide.settings.viewholder;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.newguide.settings.C5144h;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5164d extends C5144h.b {

    /* JADX INFO: renamed from: b */
    private final BNSettingExplainSwitchItem.InterfaceC5373c f25002b;

    /* JADX INFO: renamed from: c */
    private final BNSettingNewTextRadioGroup.InterfaceC5374a f25003c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC5146a f25004d;

    /* JADX INFO: renamed from: e */
    private BNSettingNewTextRadioGroup f25005e;

    /* JADX INFO: renamed from: f */
    private BNSettingNewTextRadioGroup f25006f;

    /* JADX INFO: renamed from: g */
    private BNSettingNewTextRadioGroup f25007g;

    /* JADX INFO: renamed from: h */
    private BNSettingNewTextRadioGroup f25008h;

    /* JADX INFO: renamed from: i */
    private BNSettingExplainSwitchItem f25009i;

    /* JADX INFO: renamed from: j */
    public int f25010j;

    /* JADX INFO: renamed from: k */
    public int f25011k;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.d$a */
    public class a implements InterfaceC1017b0<String[]> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String[] strArr) {
            if (C5164d.this.f25005e == null || strArr == null || strArr.length <= 0) {
                return;
            }
            C5164d.this.f25005e.m25788a(strArr);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.d$b */
    public class b implements InterfaceC1017b0<Integer> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviShowGroupItemVie", "GUIDE_ANGLE onChanged: " + num);
            }
            if (C5164d.this.f25005e != null) {
                C5164d.this.f25005e.m25789b(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.d$c */
    public class c implements InterfaceC1017b0<Integer> {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviShowGroupItemVie", "DAY_NIGHT_MODE onChanged: " + num);
            }
            if (C5164d.this.f25006f != null) {
                C5164d.this.f25006f.m25789b(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.d$d */
    public class d implements InterfaceC1017b0<Integer> {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviShowGroupItemVie", "SCREEN_ORIENTATION onChanged: " + num);
            }
            if (C5164d.this.f25007g != null) {
                C5164d.this.f25007g.m25789b(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.d$e */
    public class e implements InterfaceC1017b0<Integer> {
        public e() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviShowGroupItemVie", "MAP_STATE onChanged: " + num);
            }
            if (C5164d.this.f25008h != null) {
                C5164d.this.f25008h.m25789b(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.d$f */
    public class f implements InterfaceC1017b0<Boolean> {
        public f() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviShowGroupItemVie", "MAP_SCALE onChanged: " + bool);
            }
            if (C5164d.this.f25009i != null) {
                C5164d.this.f25009i.setChecked(bool.booleanValue());
            }
        }
    }

    public C5164d(View view, BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c, BNSettingNewTextRadioGroup.InterfaceC5374a interfaceC5374a, C5144h.a aVar, InterfaceC5146a interfaceC5146a) {
        super(4, view, aVar);
        this.f25010j = 0;
        this.f25011k = 4;
        this.f25002b = interfaceC5373c;
        this.f25003c = interfaceC5374a;
        this.f25004d = interfaceC5146a;
        m24149f();
        m24144c();
        m24141b();
        m24148e();
    }

    /* JADX INFO: renamed from: b */
    private void m24141b() {
        InterfaceC5146a interfaceC5146a = this.f25004d;
        if (interfaceC5146a != null) {
            C5173a c5173aMo23979q = interfaceC5146a.mo23979q();
            LifecycleOwner lifecycleOwnerMo23980s = this.f25004d.mo23980s();
            if (c5173aMo23979q == null || lifecycleOwnerMo23980s == null) {
                return;
            }
            c5173aMo23979q.m24272d().observe(lifecycleOwnerMo23980s, new a());
            c5173aMo23979q.m24270c(6).observe(lifecycleOwnerMo23980s, new b());
            c5173aMo23979q.m24270c(7).observe(lifecycleOwnerMo23980s, new c());
            c5173aMo23979q.m24270c(8).observe(lifecycleOwnerMo23980s, new d());
            c5173aMo23979q.m24270c(35).observe(lifecycleOwnerMo23980s, new e());
            c5173aMo23979q.m24258a(9).observe(lifecycleOwnerMo23980s, new f());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m24144c() {
        if (C6378a.f29433a.m31110k()) {
            m24142b(8);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m24146d() {
        Group group;
        if ((C4627a.m20760i().m20768c() || !EnumC4802b.FUNC_ORIENTATION_CHANGE_BTN.m21675b()) && (group = (Group) m24006a(C4662R.id.bn_rg_setting_screen_orientation_group_view)) != null) {
            group.setVisibility(8);
        }
        Group group2 = (Group) m24006a(C4662R.id.bn_rg_setting_map_state_group_view);
        if (group2 != null) {
            if (C5369b.m25766i().mo21371d() || C5369b.m25766i().mo21375h()) {
                group2.setVisibility(8);
            } else {
                group2.setVisibility(0);
            }
        }
        if (!EnumC4802b.FUNC_HD_NAVI_SETTING_ITEM.m21675b()) {
            m24006a(C4662R.id.bn_rg_setting_map_state_group_view).setVisibility(8);
            this.f25010j++;
        }
        if (!EnumC4802b.FUNC_ORIENTATION_CHANGE_BTN.m21675b()) {
            m24006a(C4662R.id.nsdk_rg_nav_show_screen_orientation_group).setVisibility(8);
            this.f25010j++;
        }
        if (!EnumC4802b.FUNC_NAVI_ANGLE.m21675b()) {
            m24006a(C4662R.id.nsdk_rg_nav_show_guide_angle_group).setVisibility(8);
            this.f25010j++;
        }
        if (!EnumC4802b.FUNC_DAY_NIGHT.m21675b()) {
            m24006a(C4662R.id.nsdk_rg_nav_show_day_night_group).setVisibility(8);
            this.f25010j++;
        }
        if (!EnumC4802b.FUNC_NAVI_SCALE.m21675b()) {
            m24006a(C4662R.id.nav_scale_layout).setVisibility(8);
            m24006a(C4662R.id.bn_rg_setting_group_show_l3).setVisibility(8);
            this.f25010j++;
        }
        if (mo24005a()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            this.itemView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m24148e() {
        this.f25005e.setOnRadioCheckedChangeListener(this.f25003c);
        this.f25006f.setOnRadioCheckedChangeListener(this.f25003c);
        this.f25008h.setOnRadioCheckedChangeListener(this.f25003c);
        if (EnumC4802b.FUNC_ORIENTATION_CHANGE_BTN.m21675b()) {
            this.f25007g.setOnRadioCheckedChangeListener(this.f25003c);
        }
        this.f25009i.setOnCheckedListener(this.f25002b);
    }

    /* JADX INFO: renamed from: f */
    private void m24149f() {
        this.f25005e = (BNSettingNewTextRadioGroup) m24006a(C4662R.id.nsdk_rg_nav_guide_angle_radio_group);
        this.f25006f = (BNSettingNewTextRadioGroup) m24006a(C4662R.id.nav_view_night_mode_selector_rg);
        this.f25007g = (BNSettingNewTextRadioGroup) m24006a(C4662R.id.bn_rg_setting_screen_orientation_group);
        this.f25008h = (BNSettingNewTextRadioGroup) m24006a(C4662R.id.bn_rg_setting_map_state_group);
        this.f25009i = (BNSettingExplainSwitchItem) m24006a(C4662R.id.nav_scale_layout);
        if (C4820j.m21708c()) {
            this.f25005e.setChildRadioContents(JarUtils.getResources().getTextArray(C4662R.array.rg_setting_nav_guide_angle_item_auto));
        }
        m24150g();
        m24146d();
    }

    /* JADX INFO: renamed from: g */
    private void m24150g() {
        C5173a c5173aMo23979q;
        if (this.f25008h == null) {
            return;
        }
        InterfaceC5146a interfaceC5146a = this.f25004d;
        boolean zM24289m = (interfaceC5146a == null || (c5173aMo23979q = interfaceC5146a.mo23979q()) == null) ? true : c5173aMo23979q.m24289m();
        BNSettingNewTextRadioGroup bNSettingNewTextRadioGroup = this.f25008h;
        if (zM24289m) {
            bNSettingNewTextRadioGroup.setContentArr(C7080b.m37808h(C4662R.array.rg_setting_map_state_item));
        } else {
            bNSettingNewTextRadioGroup.setContentArr(C7080b.m37808h(C4662R.array.rg_setting_map_state_without_split_map_item));
        }
    }

    @Override // com.baidu.navisdk.module.newguide.settings.C5144h.b
    /* JADX INFO: renamed from: a */
    public boolean mo24005a() {
        if (this.f25010j >= this.f25011k) {
            return true;
        }
        return super.mo24005a();
    }

    /* JADX INFO: renamed from: b */
    private void m24142b(int i10) {
        Group group = (Group) m24006a(C4662R.id.bn_rg_setting_screen_orientation_group_view);
        if (group != null) {
            group.setVisibility(i10);
        }
    }
}
