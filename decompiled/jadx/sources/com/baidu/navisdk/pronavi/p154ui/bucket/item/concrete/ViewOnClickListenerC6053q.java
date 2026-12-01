package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.style.view.C5955a;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.q */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6053q extends AbstractC6005a implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    private RGImageTextBtn f28421i;

    /* JADX INFO: renamed from: j */
    private View f28422j;

    /* JADX INFO: renamed from: k */
    private RGImageTextBtn f28423k;

    /* JADX INFO: renamed from: l */
    private RGImageTextBtn f28424l;

    /* JADX INFO: renamed from: m */
    private RGImageTextBtn f28425m;

    /* JADX INFO: renamed from: n */
    private InterfaceC5953a f28426n;

    /* JADX INFO: renamed from: o */
    private InterfaceC5953a f28427o;

    /* JADX INFO: renamed from: p */
    protected C5955a f28428p;

    /* JADX INFO: renamed from: q */
    protected C5955a f28429q;

    /* JADX INFO: renamed from: r */
    protected C5955a f28430r;

    /* JADX INFO: renamed from: s */
    protected C5955a f28431s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.q$a */
    public class a extends AbstractC5950c {
        public a(Integer... numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGBucketItem" + ViewOnClickListenerC6053q.this.getId() + "-" + ((AbstractC6005a) ViewOnClickListenerC6053q.this).f28273d;
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(ViewOnClickListenerC6053q.this.mo28708d(), "useDefaultStyle: ");
            }
            if (TextUtils.isEmpty(str) || str.equals("CurVoicePlayMode")) {
                ViewOnClickListenerC6053q.this.m29479D();
                ViewOnClickListenerC6053q.this.m29478C();
            }
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            if (ViewOnClickListenerC6053q.this.f28421i != null) {
                mo28981a(ViewOnClickListenerC6053q.this.f28421i);
                mo28983a(ViewOnClickListenerC6053q.this.f28421i.text);
                ViewOnClickListenerC6053q viewOnClickListenerC6053q = ViewOnClickListenerC6053q.this;
                if (viewOnClickListenerC6053q.f28428p == null) {
                    viewOnClickListenerC6053q.f28428p = new C5955a();
                }
                ViewOnClickListenerC6053q viewOnClickListenerC6053q2 = ViewOnClickListenerC6053q.this;
                viewOnClickListenerC6053q2.f28428p.setImageView(viewOnClickListenerC6053q2.f28421i.icon);
                ViewOnClickListenerC6053q viewOnClickListenerC6053q3 = ViewOnClickListenerC6053q.this;
                viewOnClickListenerC6053q3.f28428p.setStrTextView(viewOnClickListenerC6053q3.f28421i.text);
                mo28985a("CurVoicePlayMode", ViewOnClickListenerC6053q.this.f28428p);
            }
        }

        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: d */
        public String mo28997d(String str) {
            if (!"CurVoicePlayMode".equals(str)) {
                return str;
            }
            int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
            if (voiceMode == 0 || voiceMode == 1) {
                return "CurVoicePlay";
            }
            if (voiceMode != 2) {
                return voiceMode != 3 ? str : "CurJustWarning";
            }
            return "CurVoiceQuiet";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.q$b */
    public class b extends AbstractC5950c {
        public b(Integer... numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGBucketItem" + ViewOnClickListenerC6053q.this.getId() + "panel-" + ((AbstractC6005a) ViewOnClickListenerC6053q.this).f28273d;
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(ViewOnClickListenerC6053q.this.mo28708d(), "registerVoiceSettingPanelStyleChangeHelper useDefaultStyle: ");
            }
            ViewOnClickListenerC6053q.this.m29477B();
            ViewOnClickListenerC6053q.this.m29476A();
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            if (ViewOnClickListenerC6053q.this.f28423k == null || ViewOnClickListenerC6053q.this.f28425m == null || ViewOnClickListenerC6053q.this.f28424l == null) {
                return;
            }
            ViewOnClickListenerC6053q viewOnClickListenerC6053q = ViewOnClickListenerC6053q.this;
            if (viewOnClickListenerC6053q.f28429q == null) {
                viewOnClickListenerC6053q.f28429q = new C5955a();
            }
            ViewOnClickListenerC6053q viewOnClickListenerC6053q2 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q2.f28429q.setBgView(viewOnClickListenerC6053q2.f28423k);
            ViewOnClickListenerC6053q viewOnClickListenerC6053q3 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q3.f28429q.setImageView(viewOnClickListenerC6053q3.f28423k.icon);
            ViewOnClickListenerC6053q viewOnClickListenerC6053q4 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q4.f28429q.setColorTextView(viewOnClickListenerC6053q4.f28423k.text);
            mo28985a("VoiceModePanelWarn", ViewOnClickListenerC6053q.this.f28429q);
            ViewOnClickListenerC6053q viewOnClickListenerC6053q5 = ViewOnClickListenerC6053q.this;
            if (viewOnClickListenerC6053q5.f28430r == null) {
                viewOnClickListenerC6053q5.f28430r = new C5955a();
            }
            ViewOnClickListenerC6053q viewOnClickListenerC6053q6 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q6.f28430r.setBgView(viewOnClickListenerC6053q6.f28424l);
            ViewOnClickListenerC6053q viewOnClickListenerC6053q7 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q7.f28430r.setImageView(viewOnClickListenerC6053q7.f28424l.icon);
            ViewOnClickListenerC6053q viewOnClickListenerC6053q8 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q8.f28430r.setColorTextView(viewOnClickListenerC6053q8.f28424l.text);
            mo28985a("VoiceModePanelQuiet", ViewOnClickListenerC6053q.this.f28430r);
            ViewOnClickListenerC6053q viewOnClickListenerC6053q9 = ViewOnClickListenerC6053q.this;
            if (viewOnClickListenerC6053q9.f28431s == null) {
                viewOnClickListenerC6053q9.f28431s = new C5955a();
            }
            ViewOnClickListenerC6053q viewOnClickListenerC6053q10 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q10.f28431s.setBgView(viewOnClickListenerC6053q10.f28425m);
            ViewOnClickListenerC6053q viewOnClickListenerC6053q11 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q11.f28431s.setImageView(viewOnClickListenerC6053q11.f28425m.icon);
            ViewOnClickListenerC6053q viewOnClickListenerC6053q12 = ViewOnClickListenerC6053q.this;
            viewOnClickListenerC6053q12.f28431s.setColorTextView(viewOnClickListenerC6053q12.f28425m.text);
            mo28985a("VoiceModePanelPlay", ViewOnClickListenerC6053q.this.f28431s);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: d */
        public String mo28997d(String str) {
            byte b10;
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
            int iHashCode = str.hashCode();
            if (iHashCode != -189273531) {
                if (iHashCode != 548045059) {
                    if (iHashCode == 548243541 && str.equals("VoiceModePanelWarn")) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("VoiceModePanelPlay")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("VoiceModePanelQuiet")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                return (voiceMode == 0 || voiceMode == 1) ? "VoiceModePanelPlayOn" : "VoiceModePanelPlayOff";
            }
            if (b10 == 1) {
                return voiceMode == 2 ? "VoiceModePanelQuietOn" : "VoiceModePanelQuietOff";
            }
            if (b10 != 2) {
                return str;
            }
            return voiceMode == 3 ? "VoiceModePanelWarnOn" : "VoiceModePanelWarnOff";
        }
    }

    public ViewOnClickListenerC6053q(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m29476A() {
        RGImageTextBtn rGImageTextBtn = this.f28425m;
        if (rGImageTextBtn != null && this.f28424l != null && this.f28423k != null) {
            rGImageTextBtn.setBg(C4662R.drawable.nsdk_rg_cp_voice_right_btn_bg);
            this.f28424l.setBg(C4662R.drawable.nsdk_rg_cp_voice_middle_btn_bg);
            this.f28423k.setBg(C4662R.drawable.nsdk_rg_cp_voice_left_btn_bg);
        } else {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("VoiceModeBtn", "setPanelVoiceItemBgDefaultStyle-> view == null!!");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m29477B() {
        if (this.f28425m == null || this.f28424l == null || this.f28423k == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("VoiceModeBtn", "setPanelVoiceItemDefaultStyle-> view == null!!");
                return;
            }
            return;
        }
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if (voiceMode == 0 || voiceMode == 1) {
            this.f28423k.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_warning_off);
            this.f28423k.setTextColor(C4662R.color.nsdk_cl_text_h);
            this.f28424l.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_off);
            this.f28424l.setTextColor(C4662R.color.nsdk_cl_text_h);
            this.f28425m.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_open_on);
            this.f28425m.setTextColor(C4662R.color.nsdk_cl_text_g);
            return;
        }
        if (voiceMode == 2) {
            this.f28423k.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_warning_off);
            this.f28423k.setTextColor(C4662R.color.nsdk_cl_text_h);
            this.f28424l.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_on);
            this.f28424l.setTextColor(C4662R.color.nsdk_cl_text_g);
            this.f28425m.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_open_off);
            this.f28425m.setTextColor(C4662R.color.nsdk_cl_text_h);
            return;
        }
        if (voiceMode != 3) {
            return;
        }
        this.f28423k.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_warning_on);
        this.f28423k.setTextColor(C4662R.color.nsdk_cl_text_g);
        this.f28424l.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_off);
        this.f28424l.setTextColor(C4662R.color.nsdk_cl_text_h);
        this.f28425m.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_open_off);
        this.f28425m.setTextColor(C4662R.color.nsdk_cl_text_h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m29478C() {
        RGImageTextBtn rGImageTextBtn = this.f28421i;
        if (rGImageTextBtn != null) {
            rGImageTextBtn.setBg(C4662R.drawable.nsdk_rg_selector_common_control_btn_bg);
            this.f28421i.setTextColor(C4662R.color.nsdk_cl_text_h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m29479D() {
        if (this.f28421i != null) {
            int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
            if (voiceMode == 0 || voiceMode == 1) {
                this.f28421i.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_open_off);
                this.f28421i.setTextContent(C4662R.string.nsdk_voice_mode_play);
            } else if (voiceMode == 2) {
                this.f28421i.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_off);
                this.f28421i.setTextContent(C4662R.string.nsdk_voice_mode_quiet);
            } else {
                if (voiceMode != 3) {
                    return;
                }
                this.f28421i.setIcon(C4662R.drawable.nsdk_drawable_rg_cp_voice_warning_off);
                this.f28421i.setTextContent(C4662R.string.nsdk_voice_mode_warning);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private void m29480E() {
        if (BNSettingManager.isVoiceButtonVisible()) {
            this.f28421i.setVisibility(8);
            m29481F();
            this.f28422j.setVisibility(0);
            C6828x.m34987a().m35227a(0L);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m29481F() {
        InterfaceC5953a interfaceC5953a = this.f28427o;
        if (interfaceC5953a != null) {
            interfaceC5953a.mo28984a("VoicePlayModePanel");
        } else {
            m29477B();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m29485b(Integer... numArr) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "registerVoiceSettingPanelStyleChangeHelper: " + Arrays.toString(numArr));
        }
        if (this.f28427o == null) {
            this.f28427o = new b(numArr);
        }
        C5952e.f28160a.m29024a("VoicePlayModePanel", this.f28427o);
    }

    /* JADX INFO: renamed from: y */
    private void m29496y() {
        String str;
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        int i10 = 2;
        if (voiceMode == 2) {
            C7411b.m39083r().m39087a("3.5.7.2", "0", null, "3");
            str = "asr_e_c_voice_mode_play";
            i10 = 0;
        } else {
            C7411b.m39083r().m39087a("3.5.7.2", "1", null, "3");
            str = "asr_e_c_voice_mode_quiet";
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("VoiceModeBtn", "fastSwitchVoicePlay currentVoiceMode: " + voiceMode + ", setMode:" + i10);
        }
        InterfaceC7030a interfaceC7030aM26210z = this.f28270a.m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37326a(6, 0, i10, null);
            m29484b(true);
            C4505a.m19873a().m19879a(new C4488b(str));
        }
    }

    /* JADX INFO: renamed from: z */
    private void m29497z() {
        InterfaceC5953a interfaceC5953a = this.f28426n;
        if (interfaceC5953a != null) {
            interfaceC5953a.mo28984a("CurVoicePlayMode");
        } else {
            m29479D();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        View viewM37783a = C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_voice_play_mode, viewGroup, false);
        this.f28421i = (RGImageTextBtn) viewM37783a.findViewById(C4662R.id.bnav_rg_cp_voice_mode_btn);
        this.f28422j = viewM37783a.findViewById(C4662R.id.bnav_rg_cp_voice_mode_panel);
        this.f28423k = (RGImageTextBtn) viewM37783a.findViewById(C4662R.id.bnav_rg_cp_voice_play_warning);
        this.f28424l = (RGImageTextBtn) viewM37783a.findViewById(C4662R.id.bnav_rg_cp_voice_quiet);
        this.f28425m = (RGImageTextBtn) viewM37783a.findViewById(C4662R.id.bnav_rg_cp_voice_open);
        this.f28421i.setOnClickListener(this);
        this.f28423k.setOnClickListener(this);
        this.f28424l.setOnClickListener(this);
        this.f28425m.setOnClickListener(this);
        m29484b(true);
        onRefreshViewStyle(i10);
        m29276w();
        m29485b(1);
        return viewM37783a;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        return (BNSettingManager.isVoiceButtonVisible() && !this.f28270a.m29115f0()) ? 0 : 8;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.bnav_rg_cp_voice_mode_btn) {
            if (EnumC4802b.FUNC_VOICE_PLAYER_BTN_FAST_SWITCH.m21675b()) {
                m29496y();
                return;
            } else {
                C7411b.m39083r().m39089b("3.5.7.1");
                m29480E();
                return;
            }
        }
        if (id2 == C4662R.id.bnav_rg_cp_voice_play_warning) {
            C7411b.m39083r().m39087a("3.5.7.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "3");
            InterfaceC7030a interfaceC7030aM26210z = this.f28270a.m26210z();
            if (interfaceC7030aM26210z != null) {
                interfaceC7030aM26210z.mo37326a(6, 0, 3, null);
                m29484b(true);
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_justwarning"));
                return;
            }
            return;
        }
        if (id2 == C4662R.id.bnav_rg_cp_voice_quiet) {
            C7411b.m39083r().m39087a("3.5.7.2", "1", null, "3");
            InterfaceC7030a interfaceC7030aM26210z2 = this.f28270a.m26210z();
            if (interfaceC7030aM26210z2 != null) {
                interfaceC7030aM26210z2.mo37326a(6, 0, 2, null);
                m29484b(true);
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_quiet"));
                return;
            }
            return;
        }
        if (id2 == C4662R.id.bnav_rg_cp_voice_open) {
            C7411b.m39083r().m39087a("3.5.7.2", "0", null, "3");
            InterfaceC7030a interfaceC7030aM26210z3 = this.f28270a.m26210z();
            if (interfaceC7030aM26210z3 != null) {
                interfaceC7030aM26210z3.mo37326a(6, 0, 0, null);
                m29484b(true);
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_play"));
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        this.f28428p = null;
        this.f28431s = null;
        this.f28430r = null;
        this.f28429q = null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        super.onRefreshViewStyle(i10);
        RGImageTextBtn rGImageTextBtn = this.f28421i;
        if (rGImageTextBtn != null) {
            rGImageTextBtn.m31170a(i10);
        }
        RGImageTextBtn rGImageTextBtn2 = this.f28423k;
        if (rGImageTextBtn2 != null) {
            rGImageTextBtn2.m31170a(i10);
        }
        RGImageTextBtn rGImageTextBtn3 = this.f28424l;
        if (rGImageTextBtn3 != null) {
            rGImageTextBtn3.m31170a(i10);
        }
        RGImageTextBtn rGImageTextBtn4 = this.f28425m;
        if (rGImageTextBtn4 != null) {
            rGImageTextBtn4.m31170a(i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 8) {
            m29484b(false);
        } else if (i10 == 0) {
            m29497z();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    /* JADX INFO: renamed from: x */
    public void m29498x() {
        View view = this.f28422j;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        m29484b(false);
    }

    /* JADX INFO: renamed from: b */
    private void m29484b(boolean z10) {
        View view = this.f28422j;
        if (view != null) {
            view.setVisibility(8);
        }
        RGImageTextBtn rGImageTextBtn = this.f28421i;
        if (rGImageTextBtn != null) {
            rGImageTextBtn.setVisibility(0);
        }
        if (z10) {
            m29497z();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public boolean mo29256a(Integer... numArr) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "registerStyleChangeHelper: " + Arrays.toString(numArr));
        }
        if (this.f28426n == null) {
            this.f28426n = new a(numArr);
        }
        C5952e.f28160a.m29021a(this.f28426n, "RGCommonWidget", "CurVoicePlayMode");
        return true;
    }
}
