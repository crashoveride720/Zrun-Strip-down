package com.baidu.navisdk.p159ui.routeguide.asr.view;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.mapframework.voice.widget.VoiceContentAnimView;
import com.baidu.mapframework.voice.widget.VoiceHeadView;
import com.baidu.mapframework.voice.widget.VoiceViewInterface;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.p123i.InterfaceC4345c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.asr.EnumC4974d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class BNVoiceView extends FrameLayout implements InterfaceC4345c {

    /* JADX INFO: renamed from: q */
    private static String f31948q = "BNVoiceView";

    /* JADX INFO: renamed from: r */
    private static final String[] f31949r = {"你可以说", "你可以这样说", "试试说", "试试这样说"};

    /* JADX INFO: renamed from: a */
    private boolean f31950a;

    /* JADX INFO: renamed from: b */
    private FrameLayout f31951b;

    /* JADX INFO: renamed from: c */
    private FrameLayout f31952c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f31953d;

    /* JADX INFO: renamed from: e */
    private VoiceHeadView f31954e;

    /* JADX INFO: renamed from: f */
    private VoiceContentAnimView f31955f;

    /* JADX INFO: renamed from: g */
    private ImageView f31956g;

    /* JADX INFO: renamed from: h */
    private LinearLayout f31957h;

    /* JADX INFO: renamed from: i */
    private FrameLayout f31958i;

    /* JADX INFO: renamed from: j */
    private View f31959j;

    /* JADX INFO: renamed from: k */
    private TextView f31960k;

    /* JADX INFO: renamed from: l */
    private TextView f31961l;

    /* JADX INFO: renamed from: m */
    private InterfaceC4345c.a f31962m;

    /* JADX INFO: renamed from: n */
    private boolean f31963n;

    /* JADX INFO: renamed from: o */
    private TextView f31964o;

    /* JADX INFO: renamed from: p */
    private int f31965p;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.view.BNVoiceView$a */
    public class ViewOnClickListenerC6751a implements View.OnClickListener {
        public ViewOnClickListenerC6751a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i.ASR.m38122e(BNVoiceView.f31948q, "head onClick() status = " + BNVoiceView.this.f31962m);
            if (BNVoiceView.this.f31962m == InterfaceC4345c.a.START || BNVoiceView.this.f31962m == InterfaceC4345c.a.LISTEN || BNVoiceView.this.f31962m == InterfaceC4345c.a.RELISTEN) {
                InterfaceC4345c.b bVarM19252m = C4338e.m19198E().m19252m();
                if (bVarM19252m != null) {
                    bVarM19252m.onStop();
                    return;
                }
                return;
            }
            if (BNVoiceView.this.f31962m == InterfaceC4345c.a.PLAY) {
                TTSPlayerControl.stopVoiceTTSOutput();
                BNVoiceView.this.f31963n = true;
                BNVoiceView.this.m33972a("");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.view.BNVoiceView$b */
    public class ViewOnClickListenerC6752b implements View.OnClickListener {
        public ViewOnClickListenerC6752b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i.ASR.m38122e(BNVoiceView.f31948q, "closeBtn clicked");
            C7411b.m39083r().m39087a("3.c.z.5", null, null, "0");
            EnumC4974d.INSTANCE.m22777a("voiceRobotClick.close", new Bundle());
            InterfaceC4345c.b bVarM19252m = C4338e.m19198E().m19252m();
            if (bVarM19252m != null) {
                bVarM19252m.m19279b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.view.BNVoiceView$c */
    public class ViewOnClickListenerC6753c implements View.OnClickListener {
        public ViewOnClickListenerC6753c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    static {
        JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_44dp);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_16dp);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_1dp);
    }

    public BNVoiceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f31950a = false;
        this.f31962m = InterfaceC4345c.a.FINISH;
        this.f31963n = false;
        this.f31965p = 0;
        this.f31950a = true;
        m33971b();
    }

    /* JADX INFO: renamed from: b */
    private void m33971b() {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f31948q, "initView()");
        }
        JarUtils.inflate(C4665a.m20958c().m20959a(), C4662R.layout.nsdk_voice_view, this);
        this.f31951b = (FrameLayout) findViewById(C4662R.id.fl_voice_container);
        this.f31952c = (FrameLayout) findViewById(C4662R.id.fl_voice_content);
        this.f31953d = (RelativeLayout) findViewById(C4662R.id.rl_operate_area);
        VoiceHeadView voiceHeadViewFindViewById = findViewById(C4662R.id.vw_head);
        this.f31954e = voiceHeadViewFindViewById;
        ImageView headImg = voiceHeadViewFindViewById.getHeadImg();
        ViewGroup.LayoutParams layoutParams = headImg.getLayoutParams();
        layoutParams.width = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_37dp);
        layoutParams.height = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_24dp);
        headImg.setLayoutParams(layoutParams);
        headImg.setPadding(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_1dp), 0, 0);
        VoiceContentAnimView voiceContentAnimViewFindViewById = findViewById(C4662R.id.vw_content_anim);
        this.f31955f = voiceContentAnimViewFindViewById;
        this.f31956g = voiceContentAnimViewFindViewById.getVoiceBall();
        this.f31954e.setContentAnimView(this.f31955f);
        this.f31960k = (TextView) findViewById(C4662R.id.tv_voice_text);
        this.f31961l = (TextView) findViewById(C4662R.id.tv_voice_hint);
        this.f31958i = (FrameLayout) findViewById(C4662R.id.fl_voice_card);
        this.f31957h = (LinearLayout) findViewById(C4662R.id.ll_voice_text);
        this.f31959j = findViewById(C4662R.id.ll_voice_close);
        this.f31954e.setOnClickListener(new ViewOnClickListenerC6751a());
        this.f31959j.setOnClickListener(new ViewOnClickListenerC6752b());
        this.f31952c.setOnClickListener(new ViewOnClickListenerC6753c());
        this.f31964o = (TextView) findViewById(C4662R.id.tv_voice_state);
        setVoicePanelBackground(C6851a.m35113X1().m35163G0());
        this.f31965p = m33967a(C4662R.dimen.navi_dimens_156dp);
    }

    private String getRandomHelpTitle() {
        Random random = new Random();
        String[] strArr = f31949r;
        int iNextInt = random.nextInt(strArr.length);
        return (iNextInt < 0 || iNextInt >= strArr.length) ? "小度来了，你可以这么说" : strArr[iNextInt];
    }

    private void setContentVisiblityAfterClearAnim(int i10) {
        FrameLayout frameLayout = this.f31952c;
        if (frameLayout != null) {
            if (i10 != 0) {
                frameLayout.clearAnimation();
            }
            this.f31952c.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33972a(String str) {
        String str2;
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            String str3 = f31948q;
            StringBuilder sb2 = new StringBuilder("IAsrView status : start text = ");
            sb2.append(str);
            sb2.append("，curThread == isMainThread : ");
            sb2.append(Looper.getMainLooper().getThread() == Thread.currentThread());
            sb2.append("，currentStatus = ");
            sb2.append(this.f31962m);
            sb2.append(", isRestartAsr = ");
            sb2.append(this.f31963n);
            enumC7268i.m38122e(str3, sb2.toString());
        }
        setVisibility(0);
        TextView textView = this.f31960k;
        if (str == null) {
            str2 = null;
        } else {
            str2 = "“" + str + "”";
        }
        textView.setText(str2);
        String strM19250k = C4338e.m19198E().m19250k();
        if (TextUtils.isEmpty(strM19250k)) {
            strM19250k = getRandomHelpTitle();
        }
        this.f31961l.setText(strM19250k);
        this.f31961l.setVisibility(0);
        this.f31960k.setVisibility(0);
        this.f31958i.setVisibility(8);
        InterfaceC4345c.a aVar = this.f31962m;
        boolean z10 = aVar == InterfaceC4345c.a.PLAY || aVar == InterfaceC4345c.a.RELISTEN;
        LinearLayout linearLayout = this.f31957h;
        if (z10) {
            linearLayout.setVisibility(4);
            this.f31964o.setText(VoiceViewInterface.StatusText.RELISTEN.text);
        } else {
            linearLayout.setVisibility(0);
            this.f31964o.setText(VoiceViewInterface.StatusText.START.text);
        }
        InterfaceC4345c.a aVar2 = this.f31962m;
        if (aVar2 == InterfaceC4345c.a.FINISH || aVar2 == InterfaceC4345c.a.CANCEL || this.f31963n) {
            if (z10) {
                this.f31954e.reListen();
            }
            InterfaceC4345c.b bVarM19252m = C4338e.m19198E().m19252m();
            if (this.f31963n) {
                this.f31963n = false;
                bVarM19252m.m19278a(true);
            } else if (bVarM19252m != null && C4338e.m19198E().m19248i() == null) {
                bVarM19252m.m19278a(false);
            }
        } else if (z10) {
            this.f31954e.reListen();
        }
        this.f31962m = z10 ? InterfaceC4345c.a.RELISTEN : InterfaceC4345c.a.START;
    }

    public VoiceContentAnimView getContentAnimView() {
        return this.f31955f;
    }

    public int getContentHeight() {
        return this.f31965p;
    }

    public InterfaceC4345c.a getCurrentStatus() {
        return this.f31962m;
    }

    public VoiceHeadView getHeadView() {
        return this.f31954e;
    }

    public void setContentViewBackground(boolean z10) {
    }

    public void setOperateAreaVisibility(int i10) {
        RelativeLayout relativeLayout = this.f31953d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(i10);
        }
    }

    public void setVoiceCallback(InterfaceC4345c.b bVar) {
    }

    public void setVoicePanelBackground(boolean z10) {
        FrameLayout frameLayout = this.f31952c;
        if (frameLayout == null) {
            return;
        }
        try {
            if (z10) {
                frameLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_rg_voice_panel_voice_info));
            } else {
                frameLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_rg_guide_top_panel));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public BNVoiceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private int m33967a(int i10) {
        return JarUtils.getResources().getDimensionPixelOffset(i10);
    }
}
