package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.i */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC6965i extends DialogC4521a implements View.OnClickListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    private TextView f33961a;

    /* JADX INFO: renamed from: b */
    private TextView f33962b;

    /* JADX INFO: renamed from: c */
    private String f33963c;

    /* JADX INFO: renamed from: d */
    private boolean f33964d;

    /* JADX INFO: renamed from: e */
    private TTSPlayerControl.InterfaceC4615d f33965e;

    /* JADX INFO: renamed from: f */
    TTSPlayerControl.InterfaceC4617f f33966f;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.i$a */
    public class a implements TTSPlayerControl.InterfaceC4615d {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4615d
        /* JADX INFO: renamed from: a */
        public boolean mo20692a(C4621c c4621c) {
            if (c4621c == null || TextUtils.equals(c4621c.m20719e(), "BNDiySpeakPreviewId") || !ViewOnClickListenerC6965i.this.f33964d) {
                return false;
            }
            if (!LogUtil.LOGGABLE) {
                return true;
            }
            LogUtil.m37974e("TTS", "diy_speak_is_playing, return");
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.i$b */
    public class b extends TTSPlayerControl.C4618g {
        public b() {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            if ("BNDiySpeakPreviewId".equals(str)) {
                ViewOnClickListenerC6965i.this.f33964d = true;
            }
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            if ("BNDiySpeakPreviewId".equals(str)) {
                ViewOnClickListenerC6965i.this.m36983b();
            }
        }
    }

    public ViewOnClickListenerC6965i(Activity activity) {
        super(activity, C4662R.style.BNDialog);
        this.f33963c = null;
        this.f33964d = false;
        this.f33965e = new a();
        this.f33966f = new b();
        FrameLayout frameLayout = new FrameLayout(activity);
        LinearLayout linearLayout = new LinearLayout(activity);
        frameLayout.addView(linearLayout);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(C7080b.m37804d(C4662R.dimen.navi_dimens_276dp), -2));
        linearLayout.setBackgroundResource(C4662R.drawable.nsdk_drawable_route_result_white_round_corner_bg);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        int iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_24dp);
        linearLayout.setPadding(iM37804d, iM37804d, iM37804d, iM37804d);
        linearLayout.setMinimumHeight(C7080b.m37804d(C4662R.dimen.navi_dimens_140dp));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        TextView textView = new TextView(activity);
        this.f33961a = textView;
        textView.setLayoutParams(layoutParams);
        this.f33961a.setTextColor(JarUtils.getResources().getColor(C4662R.color.bnav_newer_guide_dialog));
        this.f33961a.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_20dp));
        linearLayout.addView(this.f33961a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C7080b.m37804d(C4662R.dimen.navi_dimens_180dp), C7080b.m37804d(C4662R.dimen.navi_dimens_36dp));
        layoutParams2.topMargin = iM37804d;
        TextView textView2 = new TextView(activity);
        this.f33962b = textView2;
        textView2.setLayoutParams(layoutParams2);
        int iM37804d2 = C7080b.m37804d(C4662R.dimen.navi_dimens_4dp);
        this.f33962b.setPadding(iM37804d2, iM37804d2, iM37804d2, iM37804d2);
        this.f33962b.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.bnav_image_checkbox_dialog_button_selector));
        this.f33962b.setGravity(17);
        this.f33962b.setTextColor(-1);
        this.f33962b.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_16dp));
        this.f33962b.setText("点击试听");
        linearLayout.addView(this.f33962b);
        this.f33962b.setOnClickListener(this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            setContentView(frameLayout);
            setOnDismissListener(this);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m36983b() {
        this.f33964d = false;
        this.f33962b.setText("点击试听");
        this.f33962b.setEnabled(true);
        C6961e.f33903f.f33905b.m36945a(false);
        TTSPlayerControl.removeTTSBreakListener(this.f33965e);
        TTSPlayerControl.removeTTSPlayStateListener(this.f33966f);
    }

    /* JADX INFO: renamed from: c */
    private void m36985c() {
        this.f33962b.setText("试听中");
        this.f33962b.setEnabled(false);
        TTSPlayerControl.addTTSBreakListener(this.f33965e);
        TTSPlayerControl.playXDTTSTextForResult(this.f33963c, 1, "BNDiySpeakPreviewId");
        m36980a();
    }

    /* JADX INFO: renamed from: a */
    public void m36986a(String str) {
        this.f33963c = str;
        this.f33961a.setText(str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        TTSPlayerControl.stopVoiceTTSOutput();
        if (this.f33964d) {
            return;
        }
        m36985c();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f33964d) {
            TTSPlayerControl.stopVoiceTTSOutput();
        }
        m36983b();
    }

    /* JADX INFO: renamed from: a */
    private void m36980a() {
        TTSPlayerControl.addTTSPlayStateListener(this.f33966f);
    }
}
