package com.baidu.navisdk.module.newguide.settings.viewholder;

import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RadioGroup;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.newguide.settings.C5144h;
import com.baidu.navisdk.module.newguide.settings.model.C5151d;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainImageItem;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSelectItem;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup;
import com.baidu.navisdk.p159ui.widget.BNVolumeSetView;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5165e extends C5144h.b {

    /* JADX INFO: renamed from: b */
    private View.OnClickListener f25018b;

    /* JADX INFO: renamed from: c */
    private BNSettingNewTextRadioGroup.InterfaceC5374a f25019c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5146a f25020d;

    /* JADX INFO: renamed from: e */
    private BNSettingNewTextRadioGroup f25021e;

    /* JADX INFO: renamed from: f */
    private BNSettingExplainSelectItem f25022f;

    /* JADX INFO: renamed from: g */
    private BNSettingExplainImageItem f25023g;

    /* JADX INFO: renamed from: h */
    private BNVolumeSetView f25024h;

    /* JADX INFO: renamed from: i */
    private BNVolumeSetView f25025i;

    /* JADX INFO: renamed from: j */
    private int f25026j;

    /* JADX INFO: renamed from: k */
    public int f25027k;

    /* JADX INFO: renamed from: l */
    public int f25028l;

    /* JADX INFO: renamed from: m */
    int f25029m;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$a */
    public class a implements BNSettingNewTextRadioGroup.InterfaceC5374a {
        public a() {
        }

        @Override // com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup.InterfaceC5374a
        /* JADX INFO: renamed from: a */
        public void mo23981a(RadioGroup radioGroup, int i10, CharSequence charSequence, int i11) {
            C5165e.this.f25019c.mo23981a(radioGroup, i10, charSequence, i11);
            if (i11 != 0) {
                C5165e.this.f25029m = 0;
            }
            C5165e c5165e = C5165e.this;
            if (i11 == 1) {
                c5165e.f25024h.setEmptyStyle(true);
                C5165e.this.f25025i.setEmptyStyle(true);
            } else {
                c5165e.f25024h.setEmptyStyle(false);
                C5165e.this.f25025i.setEmptyStyle(false);
            }
            C5165e c5165e2 = C5165e.this;
            if (i11 == 1) {
                i11 = c5165e2.f25026j;
            }
            c5165e2.f25026j = i11;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviVoiceGroupItemVie", "showVolumCount: " + C5165e.this.f25029m);
            }
            C5165e c5165e = C5165e.this;
            int i10 = c5165e.f25029m + 1;
            c5165e.f25029m = i10;
            if (i10 == 10) {
                c5165e.m24172b();
                C5165e.this.f25029m = 0;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$c */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (C5165e.this.f25024h.getVisibility() == 0) {
                int iM20970H = C4666b.m20970H() == 0.03f ? 1 : (int) (C4666b.m20970H() * 10.0f);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("NaviVoiceGroupItemVie", "initVolumView stereoVolumeSetView progress:" + iM20970H);
                }
                C5165e.this.f25024h.progressSet(iM20970H);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$d */
    public class d implements BNVolumeSetView.ProgressChangeListaner {
        public d() {
        }

        @Override // com.baidu.navisdk.ui.widget.BNVolumeSetView.ProgressChangeListaner
        public void progress(int i10) {
            float f10 = i10 * 0.1f;
            if (f10 == 0.1f) {
                f10 = 0.03f;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviVoiceGroupItemVie", "stereoVolumeSetView progress change:" + f10);
            }
            C4666b.m20995a(f10);
            C5165e.this.m24160b(i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$e */
    public class e implements ViewTreeObserver.OnGlobalLayoutListener {
        public e() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (C5165e.this.f25025i.getVisibility() == 0) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("NaviVoiceGroupItemVie", "currentVolumeSetView progress:" + C4666b.m21086q());
                }
                C5165e.this.f25025i.progressSet(C4666b.m21086q());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$f */
    public class f implements BNVolumeSetView.ProgressChangeListaner {
        public f() {
        }

        @Override // com.baidu.navisdk.ui.widget.BNVolumeSetView.ProgressChangeListaner
        public void progress(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviVoiceGroupItemVie", "currentVolumeSetView progress change:" + i10);
            }
            C4666b.m21060g(i10);
            C5165e.this.m24160b(i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$g */
    public class g implements InterfaceC1017b0<Integer> {
        public g() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviVoiceGroupItemVie", "onChanged GUIDE_PLAY: " + num);
            }
            if (C5165e.this.f25021e != null) {
                C5165e.this.f25021e.m25789b(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$h */
    public class h implements InterfaceC1017b0<String> {
        public h() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviVoiceGroupItemVie", "onChanged DIY_PLAY_VOICE: " + str);
            }
            if (C5165e.this.f25022f != null) {
                C5165e.this.f25022f.m25780a(Html.fromHtml(str));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.e$i */
    public class i implements InterfaceC1017b0<C5151d> {
        public i() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5151d c5151d) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviVoiceGroupItemVie", "onChanged super voice: " + c5151d);
            }
            if (C5165e.this.f25023g == null || c5151d == null) {
                return;
            }
            C5165e.this.f25023g.setTitle2(c5151d.f24881a);
            boolean zIsEmpty = TextUtils.isEmpty(c5151d.f24882b);
            C5165e c5165e = C5165e.this;
            if (zIsEmpty) {
                c5165e.f25023g.setTipImage(c5151d.f24883c);
            } else {
                c5165e.f25023g.setTipImage(c5151d.f24882b);
            }
        }
    }

    public C5165e(View view, View.OnClickListener onClickListener, BNSettingNewTextRadioGroup.InterfaceC5374a interfaceC5374a, C5144h.a aVar, InterfaceC5146a interfaceC5146a) {
        super(3, view, aVar);
        this.f25027k = 0;
        this.f25028l = 3;
        this.f25018b = onClickListener;
        this.f25019c = interfaceC5374a;
        this.f25020d = interfaceC5146a;
        m24171g();
        m24163c();
        m24169f();
    }

    /* JADX INFO: renamed from: c */
    private void m24163c() {
        InterfaceC5146a interfaceC5146a = this.f25020d;
        if (interfaceC5146a != null) {
            C5173a c5173aMo23979q = interfaceC5146a.mo23979q();
            LifecycleOwner lifecycleOwnerMo23980s = this.f25020d.mo23980s();
            if (c5173aMo23979q == null || lifecycleOwnerMo23980s == null) {
                return;
            }
            c5173aMo23979q.m24270c(10).observe(lifecycleOwnerMo23980s, new g());
            c5173aMo23979q.m24273d(11).observe(lifecycleOwnerMo23980s, new h());
            c5173aMo23979q.m24286j().observe(lifecycleOwnerMo23980s, new i());
        }
    }

    /* JADX INFO: renamed from: d */
    private void m24165d() {
        if (C4627a.m20760i().m20768c()) {
            m24006a(C4662R.id.bnav_rg_menu_broadcast_content_select_group).setVisibility(8);
            m24006a(C4662R.id.bn_rg_menu_cur_super_voice_group).setVisibility(8);
        }
        if (!EnumC4802b.FUNC_DIY_SPEAK.m21675b()) {
            m24006a(C4662R.id.bnav_rg_menu_broadcast_content_select_group).setVisibility(8);
        }
        if (C6378a.f29433a.m31110k()) {
            return;
        }
        m24006a(C4662R.id.nsdk_volum_group).setVisibility(8);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviVoiceGroupItemVie", "volum hide: not ICAR");
        }
    }

    /* JADX INFO: renamed from: e */
    private void m24167e() {
        this.f25027k = 0;
        if (!EnumC4802b.FUNC_VOICE_SELECTOR.m21675b()) {
            m24006a(C4662R.id.voice_selector_group).setVisibility(8);
            this.f25027k++;
        }
        if (!EnumC4802b.FUNC_DIY_SPEAK.m21675b()) {
            m24006a(C4662R.id.broadcast_content_select_group).setVisibility(8);
            this.f25027k++;
        }
        if (!EnumC4802b.FUNC_STAR_VOICE.m21675b()) {
            m24006a(C4662R.id.bn_rg_menu_cur_super_voice_group).setVisibility(8);
            this.f25027k++;
        }
        if (mo24005a()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            this.itemView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m24169f() {
        this.f25021e.setOnRadioCheckedChangeListener(this.f25019c);
        if (EnumC4802b.FUNC_DIY_SPEAK.m21675b()) {
            this.f25022f.setOnClickListener(this.f25018b);
        }
        if (EnumC4802b.FUNC_STAR_VOICE.m21675b()) {
            this.f25023g.setOnClickListener(this.f25018b);
        }
        BNSettingNewTextRadioGroup bNSettingNewTextRadioGroup = this.f25021e;
        if (bNSettingNewTextRadioGroup != null) {
            bNSettingNewTextRadioGroup.setOnRadioCheckedChangeListener(new a());
            this.f25021e.m25787a(0).setOnClickListener(new b());
        }
        BNSettingExplainSelectItem bNSettingExplainSelectItem = this.f25022f;
        if (bNSettingExplainSelectItem != null) {
            bNSettingExplainSelectItem.setOnClickListener(this.f25018b);
        }
        BNSettingExplainImageItem bNSettingExplainImageItem = this.f25023g;
        if (bNSettingExplainImageItem != null) {
            bNSettingExplainImageItem.setOnClickListener(this.f25018b);
        }
        if (this.f25024h != null) {
            int iM20970H = C4666b.m20970H() == 0.03f ? 1 : (int) (C4666b.m20970H() * 10.0f);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviVoiceGroupItemVie", "initVolumView1 stereoVolumeSetView progress:" + iM20970H);
            }
            this.f25024h.setEmptyStyle(BNCommSettingManager.getInstance().getVoiceMode() == 2);
            this.f25024h.progressSet(iM20970H);
            this.f25024h.getViewTreeObserver().addOnGlobalLayoutListener(new c());
            this.f25024h.setVolumeChangeListaner(new d());
        }
        if (this.f25025i != null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("NaviVoiceGroupItemVie", "currentVolumeSetView progress1:" + C4666b.m21086q());
            }
            this.f25025i.setEmptyStyle(BNCommSettingManager.getInstance().getVoiceMode() == 2);
            this.f25025i.progressSet(C4666b.m21086q());
            this.f25025i.getViewTreeObserver().addOnGlobalLayoutListener(new e());
            this.f25025i.setVolumeChangeListaner(new f());
        }
    }

    /* JADX INFO: renamed from: g */
    private void m24171g() {
        this.f25021e = (BNSettingNewTextRadioGroup) m24006a(C4662R.id.nav_view_voice_selector_rg);
        this.f25022f = (BNSettingExplainSelectItem) m24006a(C4662R.id.bnav_rg_menu_broadcast_content_select_layout);
        this.f25023g = (BNSettingExplainImageItem) m24006a(C4662R.id.bn_rg_menu_cur_super_voice_layout);
        this.f25024h = (BNVolumeSetView) m24006a(C4662R.id.bn_volume_layout);
        this.f25025i = (BNVolumeSetView) m24006a(C4662R.id.bn_volume_layout_2);
        m24165d();
        m24167e();
    }

    @Override // com.baidu.navisdk.module.newguide.settings.C5144h.b
    /* JADX INFO: renamed from: a */
    public boolean mo24005a() {
        if (this.f25027k >= this.f25028l) {
            return true;
        }
        return super.mo24005a();
    }

    /* JADX INFO: renamed from: b */
    public void m24172b() {
        if (C6378a.f29433a.m31110k()) {
            this.f25025i.setVisibility(0);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviVoiceGroupItemVie", "showCurrentVolume fail: not ICAR");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m24160b(int i10) {
        BNSettingNewTextRadioGroup bNSettingNewTextRadioGroup = this.f25021e;
        if (i10 == 0) {
            bNSettingNewTextRadioGroup.m25790c(1);
        } else {
            bNSettingNewTextRadioGroup.m25790c(this.f25026j);
        }
    }
}
