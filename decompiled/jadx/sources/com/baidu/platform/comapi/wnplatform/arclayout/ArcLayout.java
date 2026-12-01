package com.baidu.platform.comapi.wnplatform.arclayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import com.baidu.bikenavi.C3594R;
import com.baidu.platform.comapi.wnplatform.arclayout.p206b.C7793b;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class ArcLayout extends AbstractC7791a {
    public static final int CROP_INSIDE = 1;
    public static final int CROP_OUTSIDE = 2;
    public static final int POSITION_BOTTOM = 1;
    public static final int POSITION_LEFT = 3;
    public static final int POSITION_RIGHT = 4;
    public static final int POSITION_TOP = 2;
    private int arcHeight;
    private int arcPosition;
    private int cropDirection;

    public ArcLayout(Context context) {
        super(context);
        this.arcPosition = 2;
        this.cropDirection = 1;
        this.arcHeight = 0;
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3594R.styleable.ArcLayout);
            this.arcHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3594R.styleable.ArcLayout_arc_height, this.arcHeight);
            this.arcPosition = typedArrayObtainStyledAttributes.getInteger(C3594R.styleable.ArcLayout_arc_position, this.arcPosition);
            this.cropDirection = typedArrayObtainStyledAttributes.getInteger(C3594R.styleable.ArcLayout_arc_cropDirection, this.cropDirection);
            typedArrayObtainStyledAttributes.recycle();
        }
        super.setClipPathCreator(new C7790a());
    }

    public ArcLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.arcPosition = 2;
        this.cropDirection = 1;
        this.arcHeight = 0;
        init(context, attributeSet);
    }

    public ArcLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.arcPosition = 2;
        this.cropDirection = 1;
        this.arcHeight = 0;
        init(context, attributeSet);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.arclayout.ArcLayout$a */
    public class C7790a implements C7793b.a {
        public C7790a() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.arclayout.p206b.C7793b.a
        /* JADX INFO: renamed from: a */
        public Path mo41907a(int i10, int i11) {
            Path path = new Path();
            boolean z10 = ArcLayout.this.cropDirection == 1;
            int i12 = ArcLayout.this.arcPosition;
            if (i12 == 1) {
                if (!z10) {
                    path.moveTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                    path.lineTo(LlmConfig.TEMPERATURE_MIN, i11 - ArcLayout.this.arcHeight);
                    float f10 = i10;
                    path.quadTo(i10 / 2, ArcLayout.this.arcHeight + i11, f10, i11 - ArcLayout.this.arcHeight);
                    path.lineTo(f10, LlmConfig.TEMPERATURE_MIN);
                    path.close();
                    return path;
                }
                path.moveTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                float f11 = i11;
                path.lineTo(LlmConfig.TEMPERATURE_MIN, f11);
                float f12 = i10;
                path.quadTo(i10 / 2, i11 - (ArcLayout.this.arcHeight * 2), f12, f11);
                path.lineTo(f12, LlmConfig.TEMPERATURE_MIN);
                path.close();
                return path;
            }
            if (i12 != 2) {
                if (i12 == 3) {
                    if (!z10) {
                        float f13 = i10;
                        path.moveTo(f13, LlmConfig.TEMPERATURE_MIN);
                        path.lineTo(ArcLayout.this.arcHeight, LlmConfig.TEMPERATURE_MIN);
                        float f14 = i11;
                        path.quadTo(-ArcLayout.this.arcHeight, i11 / 2, ArcLayout.this.arcHeight, f14);
                        path.lineTo(f13, f14);
                        path.close();
                        return path;
                    }
                    float f15 = i10;
                    path.moveTo(f15, LlmConfig.TEMPERATURE_MIN);
                    path.lineTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                    float f16 = i11 / 2;
                    float f17 = i11;
                    path.quadTo(ArcLayout.this.arcHeight * 2, f16, LlmConfig.TEMPERATURE_MIN, f17);
                    path.lineTo(f15, f17);
                    path.close();
                    return path;
                }
                if (i12 == 4) {
                    if (!z10) {
                        path.moveTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                        path.lineTo(i10 - ArcLayout.this.arcHeight, LlmConfig.TEMPERATURE_MIN);
                        float f18 = i11;
                        path.quadTo(ArcLayout.this.arcHeight + i10, i11 / 2, i10 - ArcLayout.this.arcHeight, f18);
                        path.lineTo(LlmConfig.TEMPERATURE_MIN, f18);
                        path.close();
                        return path;
                    }
                    path.moveTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                    float f19 = i10;
                    path.lineTo(f19, LlmConfig.TEMPERATURE_MIN);
                    float f20 = i11 / 2;
                    float f21 = i11;
                    path.quadTo(i10 - (ArcLayout.this.arcHeight * 2), f20, f19, f21);
                    path.lineTo(LlmConfig.TEMPERATURE_MIN, f21);
                    path.close();
                    return path;
                }
            } else if (!z10) {
                path.moveTo(LlmConfig.TEMPERATURE_MIN, ArcLayout.this.arcHeight);
                float f22 = i10;
                path.quadTo(i10 / 2, -ArcLayout.this.arcHeight, f22, ArcLayout.this.arcHeight);
                float f23 = i11;
                path.lineTo(f22, f23);
                path.lineTo(LlmConfig.TEMPERATURE_MIN, f23);
                path.close();
            }
            return path;
        }

        @Override // com.baidu.platform.comapi.wnplatform.arclayout.p206b.C7793b.a
        /* JADX INFO: renamed from: a */
        public boolean mo41908a() {
            return false;
        }
    }
}
