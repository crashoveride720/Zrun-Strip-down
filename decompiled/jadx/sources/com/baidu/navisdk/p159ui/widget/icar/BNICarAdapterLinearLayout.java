package com.baidu.navisdk.p159ui.widget.icar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class BNICarAdapterLinearLayout extends LinearLayout {
    private boolean isICar;
    private final AbstractC4714b naviInterface;
    private final Path path;
    private float[] radii;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNICarAdapterLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.path = new Path();
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        this.naviInterface = abstractC4714bM21157g;
        if (abstractC4714bM21157g != null) {
            this.isICar = abstractC4714bM21157g.mo21250c0().mo21354j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public final AbstractC4714b getNaviInterface() {
        return this.naviInterface;
    }

    public final boolean isICar() {
        return this.isICar;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        AbstractC4714b abstractC4714b;
        super.onDraw(canvas);
        if (!this.isICar || (abstractC4714b = this.naviInterface) == null || abstractC4714b.mo21252z0()) {
            return;
        }
        if (canvas != null) {
            canvas.save();
        }
        if (canvas != null) {
            canvas.clipPath(this.path);
        }
        if (canvas != null) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.isICar) {
            float dimension = JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_10dp);
            this.radii = new float[]{dimension, dimension, dimension, dimension, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
            this.path.reset();
            Path path = this.path;
            RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, i10, i11);
            float[] fArr = this.radii;
            fArr.getClass();
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
    }

    public final void setICar(boolean z10) {
        this.isICar = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNICarAdapterLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ BNICarAdapterLinearLayout(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNICarAdapterLinearLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
