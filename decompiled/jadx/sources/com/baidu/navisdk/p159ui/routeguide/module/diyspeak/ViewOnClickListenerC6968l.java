package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4687c;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4759g;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.asr.C4965a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.EmptyTopLayout;
import com.baidu.navisdk.p159ui.widget.icar.BNICarAdapterLinearLayout;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.l */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC6968l implements InterfaceC4687c, View.OnClickListener, InterfaceC6959c {

    /* JADX INFO: renamed from: a */
    RadioGroup f33969a = null;

    /* JADX INFO: renamed from: b */
    ExpandableListView f33970b = null;

    /* JADX INFO: renamed from: c */
    C6958b f33971c = null;

    /* JADX INFO: renamed from: d */
    TextView f33972d = null;

    /* JADX INFO: renamed from: e */
    ImageView f33973e = null;

    /* JADX INFO: renamed from: f */
    private Activity f33974f = null;

    /* JADX INFO: renamed from: g */
    private ViewOnClickListenerC6965i f33975g = null;

    /* JADX INFO: renamed from: h */
    private long f33976h = 0;

    /* JADX INFO: renamed from: i */
    private boolean f33977i = false;

    /* JADX INFO: renamed from: j */
    private boolean f33978j = false;

    /* JADX INFO: renamed from: k */
    private C4751a.a f33979k = new d();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.l$a */
    public class a implements RadioGroup.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            ViewOnClickListenerC6968l.this.m36996a(radioGroup, i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.l$b */
    public class b implements ExpandableListView.OnGroupClickListener {
        public b(ViewOnClickListenerC6968l viewOnClickListenerC6968l) {
        }

        @Override // android.widget.ExpandableListView.OnGroupClickListener
        public boolean onGroupClick(ExpandableListView expandableListView, View view, int i10, long j10) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.l$c */
    public class c implements ExpandableListView.OnGroupExpandListener {
        public c(ViewOnClickListenerC6968l viewOnClickListenerC6968l) {
        }

        @Override // android.widget.ExpandableListView.OnGroupExpandListener
        public void onGroupExpand(int i10) {
            C7411b.m39083r().m39087a("z.1", "" + i10, null, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.l$d */
    public class d implements C4751a.a {
        public d() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C6969m) {
                int i10 = ((C6969m) obj).f33982a;
                if (i10 < 100) {
                    BNSettingManager.setDiyVoiceSwitchGuideShow();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("DiySpeak", "score is low");
                    }
                } else if (SystemClock.elapsedRealtime() - ViewOnClickListenerC6968l.this.f33976h < 1000) {
                    ViewOnClickListenerC6968l.this.m37002c(i10);
                } else if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("DiySpeak", "showSwitchGuide time out");
                }
                ViewOnClickListenerC6968l.this.m36995a(i10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m36999b(int i10) {
        String strM37807g;
        this.f33970b.setVisibility(0);
        if (i10 == 0) {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_diy_speak_items_standard_tips);
        } else if (i10 == 1) {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_diy_speak_items_simple_tips);
        } else if (i10 == 6) {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_diy_speak_items_user_define_tips);
        } else if (i10 != 7) {
            strM37807g = "";
        } else {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_diy_speak_items_detail_tips);
            this.f33970b.setVisibility(8);
        }
        this.f33972d.setText(strM37807g);
    }

    /* JADX INFO: renamed from: c */
    private void m37001c() {
        C6961e c6961e = C6961e.f33903f;
        C6962f c6962fM36928a = c6961e.m36928a();
        if (c6961e.m36934e()) {
            c6962fM36928a.f33914d = JNIGuidanceControl.getInstance().getVoiceModeValue(1);
            c6962fM36928a.f33913c = JNIGuidanceControl.getInstance().getVoiceModeValue(0);
            c6962fM36928a.f33915e = JNIGuidanceControl.getInstance().getVoiceModeValue(7);
            c6962fM36928a.f33917g = JNIGuidanceControl.getInstance().getVoiceModeBitCount();
            c6962fM36928a.m36943a();
            if (BNSettingManager.containsKey(SettingParams.Key.NAVI_DIY_CUSTOM_MODE_VALUE)) {
                c6962fM36928a.f33916f = BNSettingManager.getDiyCustomModeValue();
            } else {
                c6962fM36928a.f33916f = c6962fM36928a.f33913c;
            }
        }
        int iM36927a = c6961e.m36927a(true);
        if (iM36927a == 0) {
            this.f33969a.check(C4662R.id.nav_diy_voice_standard_rb);
            C6958b c6958b = this.f33971c;
            if (c6958b != null) {
                c6958b.m36916a(c6962fM36928a.f33913c);
            }
        } else if (iM36927a == 1) {
            this.f33969a.check(C4662R.id.nav_diy_voice_simple_rb);
            C6958b c6958b2 = this.f33971c;
            if (c6958b2 != null) {
                c6958b2.m36916a(c6962fM36928a.f33914d);
            }
        } else if (iM36927a == 6) {
            this.f33969a.check(C4662R.id.nav_diy_voice_custom_rb);
            C6958b c6958b3 = this.f33971c;
            if (c6958b3 != null) {
                c6958b3.m36916a(c6962fM36928a.f33916f);
            }
        } else if (iM36927a == 7) {
            this.f33969a.check(C4662R.id.nav_diy_voice_detail_rb);
            C6958b c6958b4 = this.f33971c;
            if (c6958b4 != null) {
                c6958b4.m36916a(c6962fM36928a.f33915e);
            }
        }
        if (c6961e.m36934e()) {
            m36999b(iM36927a);
        }
        m37006g();
    }

    /* JADX INFO: renamed from: d */
    private void m37003d() {
        this.f33969a.setOnCheckedChangeListener(new a());
        ExpandableListView expandableListView = this.f33970b;
        if (expandableListView != null) {
            expandableListView.setOnGroupClickListener(new b(this));
            this.f33970b.setOnGroupExpandListener(new c(this));
        }
        C6958b c6958b = this.f33971c;
        if (c6958b != null) {
            c6958b.m36917a(this);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m37004e() {
        C6961e c6961e = C6961e.f33903f;
        C6962f c6962fM36928a = c6961e.m36928a();
        long jM36915a = this.f33971c.m36915a();
        c6962fM36928a.f33916f = jM36915a;
        BNSettingManager.setDiyCustomModeValue(jM36915a);
        m37007h();
        if (c6961e.mo21175b() != 6) {
            BNSettingManager.setDiyVoiceMode(6);
            this.f33969a.check(C4662R.id.nav_diy_voice_custom_rb);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m37005f() {
        ImageView imageView = this.f33973e;
        if (imageView != null) {
            imageView.setImageDrawable(BNCommSettingManager.getInstance().isDiySpeakAutoChangeInMusic() ? JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_set_checkin_icon) : JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_set_checkout_icon));
        }
    }

    /* JADX INFO: renamed from: g */
    private void m37006g() {
        C6961e c6961e = C6961e.f33903f;
        if (c6961e.m36934e()) {
            C6962f c6962fM36928a = c6961e.m36928a();
            if (BNSettingManager.isDiyVoiceSwitchGuideHasShowed()) {
                return;
            }
            C4751a.m21395a().m21400a(this.f33979k, C6969m.class, new Class[0]);
            C4751a.m21395a().m21404a(new C6969m(c6962fM36928a.f33918h), 200);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m37007h() {
        int voiceMode = BNSettingManager.getVoiceMode();
        if (voiceMode == 3) {
            C6961e.f33903f.m36930b(voiceMode);
            return;
        }
        if (voiceMode == 2) {
            C6961e.f33903f.m36930b(voiceMode);
            return;
        }
        C6961e c6961e = C6961e.f33903f;
        int iMo21175b = c6961e.mo21175b();
        if (iMo21175b == 6) {
            c6961e.m36929a(iMo21175b, BNSettingManager.getDiyCustomModeValue());
        } else {
            c6961e.m36930b(iMo21175b);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public View mo21220a(Activity activity, Bundle bundle, View view) {
        this.f33974f = activity;
        BNICarAdapterLinearLayout bNICarAdapterLinearLayout = new BNICarAdapterLinearLayout(activity);
        bNICarAdapterLinearLayout.setOrientation(1);
        bNICarAdapterLinearLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        bNICarAdapterLinearLayout.setOnClickListener(this);
        EmptyTopLayout emptyTopLayout = new EmptyTopLayout((Context) activity, true);
        emptyTopLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        bNICarAdapterLinearLayout.addView(emptyTopLayout);
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_diy_speak_mode_switch, null);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        viewInflate.findViewById(C4662R.id.left_imageview).setOnClickListener(this);
        this.f33969a = (RadioGroup) viewInflate.findViewById(C4662R.id.nav_view_voice_selector_rg);
        C6961e c6961e = C6961e.f33903f;
        if (!c6961e.m36934e()) {
            this.f33969a.findViewById(C4662R.id.nav_diy_voice_detail_rb).setVisibility(8);
            this.f33969a.findViewById(C4662R.id.nav_diy_voice_custom_rb).setVisibility(8);
            RadioButton radioButton = (RadioButton) this.f33969a.findViewById(C4662R.id.nav_diy_voice_standard_rb);
            radioButton.setBackgroundResource(C4662R.drawable.bnav_selector_diy_speak_radio_group);
            radioButton.setText(C7080b.m37807g(C4662R.string.nsdk_diy_speak_items_detail));
            ((ViewGroup.MarginLayoutParams) radioButton.getLayoutParams()).rightMargin = 0;
        }
        bNICarAdapterLinearLayout.addView(viewInflate);
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_more_setting_menu_item_padding_left);
        if (c6961e.m36934e()) {
            this.f33972d = new TextView(activity);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.leftMargin = dimensionPixelOffset;
            layoutParams.rightMargin = dimensionPixelOffset;
            layoutParams.bottomMargin = C7080b.m37804d(C4662R.dimen.navi_dimens_8dp);
            this.f33972d.setLayoutParams(layoutParams);
            this.f33972d.setGravity(16);
            this.f33972d.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_f));
            this.f33972d.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_12dp));
            bNICarAdapterLinearLayout.addView(this.f33972d);
            View view2 = new View(activity);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 1);
            layoutParams2.leftMargin = dimensionPixelOffset;
            layoutParams2.rightMargin = dimensionPixelOffset;
            view2.setLayoutParams(layoutParams2);
            view2.setBackgroundColor(Color.parseColor("#dddddd"));
            bNICarAdapterLinearLayout.addView(view2);
            this.f33970b = new ExpandableListView(activity);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.leftMargin = dimensionPixelOffset;
            layoutParams3.rightMargin = dimensionPixelOffset;
            this.f33970b.setLayoutParams(layoutParams3);
            this.f33970b.setDivider(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_divider_group));
            this.f33970b.setChildDivider(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_divider_group));
            this.f33970b.setDividerHeight(1);
            this.f33970b.setSelector(C4662R.drawable.transparent);
            this.f33970b.setGroupIndicator(null);
            C6958b c6958b = new C6958b(activity.getApplicationContext());
            this.f33971c = c6958b;
            this.f33970b.setAdapter(c6958b);
            if (c6961e.m36928a().f33911a == null) {
                c6961e.m36928a().m36946b();
            }
            this.f33971c.m36918a(c6961e.m36928a().f33911a);
            bNICarAdapterLinearLayout.addView(this.f33970b);
            View view3 = new View(activity);
            view3.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_divider_group));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 1);
            layoutParams4.leftMargin = dimensionPixelOffset;
            layoutParams4.rightMargin = dimensionPixelOffset;
            view3.setLayoutParams(layoutParams4);
            bNICarAdapterLinearLayout.addView(view3);
        }
        View viewInflate2 = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_diy_speak_mode_short_mode_switch, null);
        ImageView imageView = (ImageView) viewInflate2.findViewById(C4662R.id.nsdk_diy_speak_music_auto_change_img);
        this.f33973e = imageView;
        imageView.setOnClickListener(this);
        m37005f();
        if (c6961e.m36934e()) {
            viewInflate2.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            ExpandableListView expandableListView = this.f33970b;
            if (expandableListView != null) {
                expandableListView.addFooterView(viewInflate2);
            }
        } else {
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.leftMargin = dimensionPixelOffset;
            layoutParams5.rightMargin = dimensionPixelOffset;
            viewInflate2.setLayoutParams(layoutParams5);
            bNICarAdapterLinearLayout.addView(viewInflate2);
        }
        m37001c();
        m37003d();
        C4965a.m22720b().m22722a(false);
        return bNICarAdapterLinearLayout;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onActivityResult(int i10, int i11, Intent intent) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onBackground() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.left_imageview) {
            C4751a.m21395a().m21396d(new C4759g("com.baidu.navisdk.BNDiySpeakView", 0));
            return;
        }
        if (id2 == C4662R.id.nsdk_diy_speak_music_auto_change_img) {
            BNCommSettingManager.getInstance().setDiySpeakMusicAidCount(2);
            boolean zIsDiySpeakAutoChangeInMusic = BNCommSettingManager.getInstance().isDiySpeakAutoChangeInMusic();
            BNCommSettingManager.getInstance().setDiySpeakAutoChangeInMusic(!zIsDiySpeakAutoChangeInMusic);
            if (zIsDiySpeakAutoChangeInMusic || !EnumC4802b.FUNC_DIY_SPEAK_MUSIC_MONITOR.m21675b()) {
                C6961e.f33903f.m36932c().m36970d();
            } else {
                C6961e.f33903f.m36932c().m36969c();
            }
            C7411b.m39083r().m39087a("3.i.3", !zIsDiySpeakAutoChangeInMusic ? "" : null, zIsDiySpeakAutoChangeInMusic ? "" : null, null);
            m37005f();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onDestroy() {
        C4965a.m22720b().m22722a(true);
        C4751a.m21395a().m21399a(this.f33979k);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onForeground() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onPause() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onResume() {
        this.f33976h = SystemClock.elapsedRealtime();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStart() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStop() {
        ViewOnClickListenerC6965i viewOnClickListenerC6965i = this.f33975g;
        if (viewOnClickListenerC6965i != null && viewOnClickListenerC6965i.isShowing()) {
            this.f33975g.dismiss();
        }
        this.f33975g = null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.module.diyspeak.InterfaceC6959c
    /* JADX INFO: renamed from: b */
    public void mo36921b() {
        this.f33977i = true;
        m37004e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m37002c(int i10) {
        String strM37807g;
        if (BNSettingManager.isDiyVoiceSwitchGuideHasShowed() || this.f33977i) {
            return;
        }
        ViewOnClickListenerC6957a viewOnClickListenerC6957a = new ViewOnClickListenerC6957a(this.f33974f);
        if (i10 >= 400) {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_diy_speak_items_veteran_guide);
            viewOnClickListenerC6957a.m36905a(this.f33969a.findViewById(C4662R.id.nav_diy_voice_simple_rb));
        } else if (i10 > 200) {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_diy_speak_items_common_guide);
            viewOnClickListenerC6957a.m36905a(this.f33969a.findViewById(C4662R.id.nav_diy_voice_custom_rb));
        } else {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_diy_speak_items_novice_guide);
            viewOnClickListenerC6957a.m36905a(this.f33969a.findViewById(C4662R.id.nav_diy_voice_detail_rb));
        }
        viewOnClickListenerC6957a.m36906a(strM37807g);
        viewOnClickListenerC6957a.show();
        BNSettingManager.setDiyVoiceSwitchGuideShow();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public void mo21221a(Context context, Bundle bundle) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.module.diyspeak.InterfaceC6959c
    /* JADX INFO: renamed from: a */
    public void mo36919a() {
        this.f33977i = true;
        m37004e();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.module.diyspeak.InterfaceC6959c
    /* JADX INFO: renamed from: a */
    public void mo36920a(String str) {
        this.f33977i = true;
        ViewOnClickListenerC6965i viewOnClickListenerC6965i = new ViewOnClickListenerC6965i(this.f33974f);
        this.f33975g = viewOnClickListenerC6965i;
        viewOnClickListenerC6965i.m36986a(str);
        this.f33975g.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36996a(RadioGroup radioGroup, int i10) {
        this.f33977i = true;
        C6961e c6961e = C6961e.f33903f;
        C6962f c6962fM36928a = c6961e.m36928a();
        if (i10 == C4662R.id.nav_diy_voice_simple_rb) {
            C7411b.m39083r().m39087a("z.0", "0", null, null);
            BNSettingManager.setDiyVoiceMode(1);
            m37007h();
            C6958b c6958b = this.f33971c;
            if (c6958b != null) {
                c6958b.m36916a(c6962fM36928a.f33914d);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_diy_mode_simple"));
        } else if (i10 == C4662R.id.nav_diy_voice_standard_rb) {
            C7411b.m39083r().m39087a("z.0", "1", null, null);
            BNSettingManager.setDiyVoiceMode(0);
            m37007h();
            C6958b c6958b2 = this.f33971c;
            if (c6958b2 != null) {
                c6958b2.m36916a(c6962fM36928a.f33913c);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_diy_mode_standard"));
        } else if (i10 == C4662R.id.nav_diy_voice_detail_rb) {
            C7411b.m39083r().m39087a("z.0", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            BNSettingManager.setDiyVoiceMode(7);
            m37007h();
            C6958b c6958b3 = this.f33971c;
            if (c6958b3 != null) {
                c6958b3.m36916a(c6962fM36928a.f33915e);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_diy_mode_detail"));
        } else if (i10 == C4662R.id.nav_diy_voice_custom_rb) {
            this.f33978j = true;
            C7411b.m39083r().m39087a("z.0", "3", null, null);
            BNSettingManager.setDiyVoiceMode(6);
            m37007h();
            C6958b c6958b4 = this.f33971c;
            if (c6958b4 != null) {
                c6958b4.m36916a(c6962fM36928a.f33916f);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_diy_mode_custom"));
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeak", "error ");
        }
        if (c6961e.m36934e()) {
            m36999b(c6961e.mo21175b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36995a(int i10) {
        if (this.f33978j || BNSettingManager.containsKey(SettingParams.Key.NAVI_DIY_CUSTOM_MODE_VALUE)) {
            return;
        }
        C6962f c6962fM36928a = C6961e.f33903f.m36928a();
        if (i10 >= 400) {
            c6962fM36928a.f33916f = c6962fM36928a.f33914d;
        } else if (i10 > 200) {
            c6962fM36928a.f33916f = c6962fM36928a.f33913c;
        } else {
            c6962fM36928a.f33916f = c6962fM36928a.f33913c;
        }
        BNSettingManager.setDiyCustomModeValue(c6962fM36928a.f33916f);
    }
}
