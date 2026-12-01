package com.baidu.navisdk.p159ui.routeguide.asr.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.mapframework.voice.widget.VoiceContentAnimView;
import com.baidu.mapframework.voice.widget.VoiceHeadView;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.p123i.InterfaceC4345c;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.asr.EnumC4974d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNCommonCornerView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: loaded from: classes3.dex */
public class BNVoiceAidView extends LinearLayout implements InterfaceC4345c {

    /* JADX INFO: renamed from: a */
    private VoiceHeadView f31940a;

    /* JADX INFO: renamed from: b */
    private ImageView f31941b;

    /* JADX INFO: renamed from: c */
    private View f31942c;

    /* JADX INFO: renamed from: d */
    private VoiceContentAnimView f31943d;

    /* JADX INFO: renamed from: e */
    private ImageView f31944e;

    /* JADX INFO: renamed from: f */
    private BNCommonCornerView f31945f;

    /* JADX INFO: renamed from: g */
    private InterfaceC6750c f31946g;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.view.BNVoiceAidView$a */
    public class ViewOnClickListenerC6748a implements View.OnClickListener {
        public ViewOnClickListenerC6748a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoiceBNVoiceAidView", "onClickClose()");
            }
            C7411b.m39083r().m39087a("3.c.o.4", "1", "", "0");
            Bundle bundle = new Bundle();
            bundle.putString("type", "click");
            EnumC4974d.INSTANCE.m22775a(bundle);
            InterfaceC4345c.b bVarM19252m = C4338e.m19198E().m19252m();
            if (bVarM19252m != null) {
                bVarM19252m.m19279b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.view.BNVoiceAidView$b */
    public interface InterfaceC6749b {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.view.BNVoiceAidView$c */
    public interface InterfaceC6750c {
        /* JADX INFO: renamed from: a */
        void m33966a(int i10);
    }

    public BNVoiceAidView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        InterfaceC4345c.a aVar = InterfaceC4345c.a.START;
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_8dp);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_19dp);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_53dp);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_132dp);
        m33964b();
    }

    /* JADX INFO: renamed from: a */
    private int m33963a(int i10) {
        return getContext().getResources().getDimensionPixelOffset(i10);
    }

    /* JADX INFO: renamed from: b */
    private void m33964b() {
        JarUtils.inflate(getContext(), C4662R.layout.nsdk_voice_aid_view, this);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(m33963a(C4662R.dimen.navi_dimens_132dp), m33963a(C4662R.dimen.navi_dimens_53dp));
        marginLayoutParams.leftMargin = m33963a(C4662R.dimen.navi_dimens_5dp);
        marginLayoutParams.topMargin = m33963a(C4662R.dimen.navi_dimens_4dp);
        setLayoutParams(marginLayoutParams);
        setGravity(16);
        setOrientation(0);
        C7080b.m37787a(this, C4662R.drawable.nsdk_xd_voice_aid_view_bg);
        this.f31941b = (ImageView) findViewById(C4662R.id.voice_add_close_iv);
        VoiceHeadView voiceHeadViewFindViewById = findViewById(C4662R.id.voice_add_head_iv);
        this.f31940a = voiceHeadViewFindViewById;
        ImageView headImg = voiceHeadViewFindViewById.getHeadImg();
        ViewGroup.LayoutParams layoutParams = headImg.getLayoutParams();
        layoutParams.width = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_37dp);
        layoutParams.height = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_24dp);
        headImg.setLayoutParams(layoutParams);
        this.f31942c = findViewById(C4662R.id.voice_add_line_view);
        this.f31943d = findViewById(C4662R.id.content_anim);
        BNCommonCornerView bNCommonCornerView = (BNCommonCornerView) findViewById(C4662R.id.cornerView);
        this.f31945f = bNCommonCornerView;
        bNCommonCornerView.setCorner(JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_26dp));
        ImageView voiceBall = this.f31943d.getVoiceBall();
        this.f31944e = voiceBall;
        if (voiceBall != null) {
            voiceBall.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        this.f31941b.setOnClickListener(new ViewOnClickListenerC6748a());
        this.f31940a.setContentAnimView(this.f31943d);
        m33965a();
    }

    public void setOnAidSceneAnimChangedListener(InterfaceC6749b interfaceC6749b) {
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        InterfaceC6750c interfaceC6750c = this.f31946g;
        if (interfaceC6750c != null) {
            interfaceC6750c.m33966a(i10);
        }
    }

    public void setVisibilityCallBack(InterfaceC6750c interfaceC6750c) {
        this.f31946g = interfaceC6750c;
    }

    public void setVoiceCallback(InterfaceC4345c.b bVar) {
    }

    /* JADX INFO: renamed from: a */
    public void m33965a() {
        this.f31945f.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_xd_voice_aid_view_bg));
    }

    public BNVoiceAidView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
