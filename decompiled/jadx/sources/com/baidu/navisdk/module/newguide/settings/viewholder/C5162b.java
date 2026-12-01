package com.baidu.navisdk.module.newguide.settings.viewholder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.abtest.model.C4940i;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.newguide.settings.C5144h;
import com.baidu.navisdk.module.newguide.settings.model.C5150c;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5162b extends C5144h.b {

    /* JADX INFO: renamed from: b */
    private BNSettingExplainSwitchItem.InterfaceC5373c f24953b;

    /* JADX INFO: renamed from: c */
    private BNSettingNewTextRadioGroup.InterfaceC5374a f24954c;

    /* JADX INFO: renamed from: d */
    private View.OnClickListener f24955d;

    /* JADX INFO: renamed from: e */
    private InterfaceC5146a f24956e;

    /* JADX INFO: renamed from: f */
    private BNSettingNewTextRadioGroup f24957f;

    /* JADX INFO: renamed from: g */
    private TextView f24958g;

    /* JADX INFO: renamed from: h */
    private BNSettingNewTextRadioGroup f24959h;

    /* JADX INFO: renamed from: i */
    private TextView f24960i;

    /* JADX INFO: renamed from: j */
    private BNSettingNewTextRadioGroup f24961j;

    /* JADX INFO: renamed from: k */
    private TextView f24962k;

    /* JADX INFO: renamed from: l */
    private Group f24963l;

    /* JADX INFO: renamed from: m */
    private BNSettingExplainSwitchItem f24964m;

    /* JADX INFO: renamed from: n */
    private ImageView f24965n;

    /* JADX INFO: renamed from: o */
    private BNSettingExplainSwitchItem f24966o;

    /* JADX INFO: renamed from: p */
    private BNSettingExplainSwitchItem f24967p;

    /* JADX INFO: renamed from: q */
    private BNSettingExplainSwitchItem f24968q;

    /* JADX INFO: renamed from: r */
    public int f24969r;

    /* JADX INFO: renamed from: s */
    public int f24970s;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b$a */
    public class a implements InterfaceC1017b0<C5150c> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5150c c5150c) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("AssistFuncGroupItemVie", "BLUETOOTH_PLAY onChanged: " + c5150c);
            }
            if (c5150c != null) {
                if (C5162b.this.f24957f != null) {
                    C5162b.this.f24957f.m25789b(c5150c.f24879a);
                }
                if (C5162b.this.f24958g != null) {
                    C5162b.this.f24958g.setText(c5150c.f24880b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b$b */
    public class b implements InterfaceC1017b0<C5150c> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5150c c5150c) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("AssistFuncGroupItemVie", "MUSIC_PLAY onChanged: " + c5150c);
            }
            if (c5150c != null) {
                if (C5162b.this.f24959h != null) {
                    C5162b.this.f24959h.m25789b(c5150c.f24879a);
                }
                if (C5162b.this.f24960i != null) {
                    C5162b.this.f24960i.setText(c5150c.f24880b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b$c */
    public class c implements InterfaceC1017b0<C5150c> {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5150c c5150c) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("AssistFuncGroupItemVie", "MUSIC_PLAY onChanged: " + c5150c);
            }
            if (c5150c != null) {
                if (C5162b.this.f24961j != null) {
                    C5162b.this.f24961j.m25789b(c5150c.f24879a);
                }
                if (C5162b.this.f24962k != null) {
                    C5162b.this.f24962k.setText(c5150c.f24880b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b$d */
    public class d implements InterfaceC1017b0<Boolean> {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("AssistFuncGroupItemVie", "PHONE_VOICE_PLAY onChanged: " + bool);
            }
            if (C5162b.this.f24964m != null) {
                C5162b.this.f24964m.setChecked(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b$e */
    public class e implements InterfaceC1017b0<Boolean> {
        public e() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("AssistFuncGroupItemVie", "BACKGROUND_FLOAT onChanged: " + bool);
            }
            if (C5162b.this.f24965n != null) {
                C5162b.this.f24965n.setSelected(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b$f */
    public class f implements InterfaceC1017b0<Boolean> {
        public f() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("AssistFuncGroupItemVie", "SCENIC_BROADCAST onChanged: " + bool);
            }
            if (C5162b.this.f24966o != null) {
                C5162b.this.f24966o.setChecked(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b$g */
    public class g implements InterfaceC1017b0<Boolean> {
        public g() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("AssistFuncGroupItemVie", "POWER_SAVE onChanged: " + bool);
            }
            if (C5162b.this.f24967p != null) {
                C5162b.this.f24967p.setChecked(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.b$h */
    public class h implements InterfaceC1017b0<Boolean> {
        public h() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("AssistFuncGroupItemVie", "SAVE_PARKING onChanged: " + bool);
            }
            if (C5162b.this.f24968q != null) {
                C5162b.this.f24968q.setChecked(bool.booleanValue());
            }
        }
    }

    public C5162b(View view, View.OnClickListener onClickListener, BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c, BNSettingNewTextRadioGroup.InterfaceC5374a interfaceC5374a, C5144h.a aVar, InterfaceC5146a interfaceC5146a) {
        super(5, view, aVar);
        this.f24969r = 0;
        this.f24970s = 9;
        this.f24955d = onClickListener;
        this.f24953b = interfaceC5373c;
        this.f24954c = interfaceC5374a;
        this.f24956e = interfaceC5146a;
        m24104h();
        m24092b();
        m24102g();
    }

    /* JADX INFO: renamed from: b */
    private void m24092b() {
        InterfaceC5146a interfaceC5146a = this.f24956e;
        if (interfaceC5146a != null) {
            C5173a c5173aMo23979q = interfaceC5146a.mo23979q();
            LifecycleOwner lifecycleOwnerMo23980s = this.f24956e.mo23980s();
            if (c5173aMo23979q == null || lifecycleOwnerMo23980s == null) {
                return;
            }
            c5173aMo23979q.m24266b(12).observe(lifecycleOwnerMo23980s, new a());
            c5173aMo23979q.m24266b(13).observe(lifecycleOwnerMo23980s, new b());
            c5173aMo23979q.m24266b(24).observe(lifecycleOwnerMo23980s, new c());
            c5173aMo23979q.m24258a(14).observe(lifecycleOwnerMo23980s, new d());
            c5173aMo23979q.m24258a(22).observe(lifecycleOwnerMo23980s, new e());
            c5173aMo23979q.m24258a(16).observe(lifecycleOwnerMo23980s, new f());
            c5173aMo23979q.m24258a(17).observe(lifecycleOwnerMo23980s, new g());
            c5173aMo23979q.m24258a(34).observe(lifecycleOwnerMo23980s, new h());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m24094c() {
        BNSettingExplainSwitchItem bNSettingExplainSwitchItem = this.f24967p;
        if (bNSettingExplainSwitchItem != null) {
            bNSettingExplainSwitchItem.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m24096d() {
        this.f24969r = 0;
        if (!EnumC4802b.FUNC_BLUETOOTH_SOUND.m21675b()) {
            m24006a(C4662R.id.nav_bluetooth_group).setVisibility(8);
            this.f24969r++;
        }
        if (!EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b()) {
            m24094c();
            this.f24969r++;
        }
        if (!EnumC4802b.FUNC_NORMAL_HD_NAVI_SETTING_ITEM.m21675b() || C5044f.m23195c().f24108T.f24380b || !C4940i.m22613v()) {
            m24098e();
            this.f24969r++;
        }
        if (!EnumC4802b.FUNC_SCENIC_SETTING.m21675b()) {
            m24100f();
            this.f24969r++;
        }
        if (!EnumC4802b.FUNC_FLOAT_SETTING.m21675b()) {
            this.f24969r++;
            this.f24963l.setVisibility(8);
            View viewM24006a = m24006a(C4662R.id.bn_rg_setting_group_assist_l2);
            if (viewM24006a != null) {
                viewM24006a.setVisibility(8);
            }
        }
        if (!EnumC4802b.FUNC_MUSIC_CONTROL.m21675b()) {
            this.f24969r++;
            this.f24959h.setVisibility(8);
            this.f24960i.setVisibility(8);
            TextView textView = (TextView) m24006a(C4662R.id.nav_music_volume_tv);
            if (textView != null) {
                textView.setVisibility(8);
            }
            View viewM24006a2 = m24006a(C4662R.id.bn_rg_setting_group_assist_l1);
            if (viewM24006a2 != null) {
                viewM24006a2.setVisibility(8);
            }
        }
        if (!EnumC4802b.FUNC_PHONE_VOICE.m21675b()) {
            this.f24969r++;
            this.f24964m.setVisibility(8);
            View viewM24006a3 = m24006a(C4662R.id.bn_rg_setting_group_assist_l6);
            if (viewM24006a3 != null) {
                viewM24006a3.setVisibility(8);
            }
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
    private void m24098e() {
        if (C4627a.m20760i().m20768c()) {
            m24006a(C4662R.id.nav_bluetooth_group).setVisibility(8);
            this.f24963l.setVisibility(8);
            m24006a(C4662R.id.nav_scenic_setting_group).setVisibility(8);
        }
        if (EnumC4802b.FUNC_RECEIVE_VOICE_ON_CALLING.m21675b()) {
            return;
        }
        m24006a(C4662R.id.nav_calling_play_group).setVisibility(8);
    }

    /* JADX INFO: renamed from: f */
    private void m24100f() {
        m24006a(C4662R.id.nav_scenic_setting_group).setVisibility(8);
    }

    /* JADX INFO: renamed from: g */
    private void m24102g() {
        this.f24957f.setOnRadioCheckedChangeListener(this.f24954c);
        this.f24959h.setOnRadioCheckedChangeListener(this.f24954c);
        this.f24961j.setOnRadioCheckedChangeListener(this.f24954c);
        this.f24964m.setOnCheckedListener(this.f24953b);
        this.f24966o.setOnCheckedListener(this.f24953b);
        this.f24967p.setOnCheckedListener(this.f24953b);
        this.f24968q.setOnCheckedListener(this.f24953b);
        this.f24965n.setOnClickListener(this.f24955d);
    }

    /* JADX INFO: renamed from: h */
    private void m24104h() {
        this.f24957f = (BNSettingNewTextRadioGroup) m24006a(C4662R.id.bn_rg_setting_bluetooth_setting_ly);
        this.f24958g = (TextView) m24006a(C4662R.id.bn_rg_setting_bluetooth_tips_tv);
        this.f24959h = (BNSettingNewTextRadioGroup) m24006a(C4662R.id.nav_view_music_volume_selector_rg);
        this.f24960i = (TextView) m24006a(C4662R.id.tv_music_volume_tips);
        this.f24963l = (Group) m24006a(C4662R.id.nav_bg_float_setting_group);
        this.f24961j = (BNSettingNewTextRadioGroup) m24006a(C4662R.id.nav_bg_float_setting_selector_rg);
        if (!BNCommSettingManager.getInstance().deviceSupportPipMode()) {
            this.f24961j.setVisibility(8);
        }
        this.f24962k = (TextView) m24006a(C4662R.id.nav_float_tips);
        this.f24964m = (BNSettingExplainSwitchItem) m24006a(C4662R.id.nav_calling_play_layout);
        this.f24965n = (ImageView) m24006a(C4662R.id.nav_float_setting_cb);
        this.f24966o = (BNSettingExplainSwitchItem) m24006a(C4662R.id.nav_scenic_setting_layout);
        this.f24967p = (BNSettingExplainSwitchItem) m24006a(C4662R.id.nav_power_saver_setting_layout);
        this.f24968q = (BNSettingExplainSwitchItem) m24006a(C4662R.id.nav_save_parking_setting_layout);
        m24096d();
    }

    @Override // com.baidu.navisdk.module.newguide.settings.C5144h.b
    /* JADX INFO: renamed from: a */
    public boolean mo24005a() {
        if (this.f24969r >= this.f24970s) {
            return true;
        }
        return super.mo24005a();
    }
}
