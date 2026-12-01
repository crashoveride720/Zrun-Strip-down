package com.baidu.navisdk.pronavi.icar.p140ui.lane;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneLineView;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.lane.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5657a extends RG3DLaneLineView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5657a(Context context) {
        super(context, null, 0, 6, null);
        context.getClass();
        setTAG("RGICarLaneLineView");
        setRadius(C7080b.m37805e(C4662R.dimen.nsdk_rg_icar_lane_radius_size));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneLineView
    /* JADX INFO: renamed from: a */
    public int mo27553a(int i10) {
        if (i10 == getLANE_IMAGE_BIG()) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_icar_lane_line_big_icon);
        }
        return i10 == getLANE_IMAGE_MEDIUM() ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_icar_lane_line_middle_icon) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_icar_lane_line_small_icon);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneLineView
    /* JADX INFO: renamed from: b */
    public void mo27555b(float f10, float f11) {
        getClipPath().reset();
        getClipPath().lineTo(f10, LlmConfig.TEMPERATURE_MIN);
        getClipPath().lineTo(f10, f11 - getRadius());
        float f12 = 2;
        getClipPath().arcTo(f10 - (getRadius() * f12), f11 - (getRadius() * f12), f10, f11, LlmConfig.TEMPERATURE_MIN, 90.0f, false);
        getClipPath().lineTo(getRadius(), f11);
        getClipPath().arcTo(LlmConfig.TEMPERATURE_MIN, f11 - (getRadius() * f12), f12 * getRadius(), f11, 90.0f, 90.0f, false);
        getClipPath().lineTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneLineView
    /* JADX INFO: renamed from: c */
    public int mo27556c(int i10) {
        if (i10 == getLANE_IMAGE_BIG()) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_27dp);
        }
        return i10 == getLANE_IMAGE_MEDIUM() ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_23dp) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_18dp);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneLineView
    public Drawable getDividerDrawable() {
        try {
            return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_icar_ic_lane_dotted_line);
        } catch (Throwable unused) {
            return new ColorDrawable(Color.parseColor("#cc77797A"));
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneLineView
    /* JADX INFO: renamed from: b */
    public int mo27554b(int i10) {
        if (i10 == getLANE_IMAGE_BIG()) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_7dp);
        }
        if (i10 == getLANE_IMAGE_MEDIUM()) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_5dp);
        }
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_4dp);
    }
}
