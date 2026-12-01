package com.google.android.exoplayer2.p251ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.artillery.ctc.uitls.MemoryConstants;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final RunnableC8588c f41927a;

    /* JADX INFO: renamed from: b */
    public float f41928b;

    /* JADX INFO: renamed from: c */
    public int f41929c;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$b */
    public interface InterfaceC8587b {
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.AspectRatioFrameLayout$c */
    public final class RunnableC8588c implements Runnable {

        /* JADX INFO: renamed from: a */
        public float f41930a;

        /* JADX INFO: renamed from: b */
        public float f41931b;

        /* JADX INFO: renamed from: c */
        public boolean f41932c;

        /* JADX INFO: renamed from: d */
        public boolean f41933d;

        public RunnableC8588c() {
        }

        /* JADX INFO: renamed from: a */
        public void m45319a(float f10, float f11, boolean z10) {
            this.f41930a = f10;
            this.f41931b = f11;
            this.f41932c = z10;
            if (this.f41933d) {
                return;
            }
            this.f41933d = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f41933d = false;
            AspectRatioFrameLayout.m45318a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41929c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f41929c = typedArrayObtainStyledAttributes.getInt(R$styleable.AspectRatioFrameLayout_resize_mode, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.f41927a = new RunnableC8588c();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC8587b m45318a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f41929c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r4 > com.zijun.voicelib.llm.LlmConfig.TEMPERATURE_MIN) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r2 = r2 * r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        r1 = r1 / r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r4 > com.zijun.voicelib.llm.LlmConfig.TEMPERATURE_MIN) goto L21;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i10, int i11) {
        float f10;
        super.onMeasure(i10, i11);
        if (this.f41928b <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f11 = measuredWidth;
        float f12 = measuredHeight;
        float f13 = f11 / f12;
        float f14 = (this.f41928b / f13) - 1.0f;
        if (Math.abs(f14) <= 0.01f) {
            this.f41927a.m45319a(this.f41928b, f13, false);
            return;
        }
        int i12 = this.f41929c;
        if (i12 == 0) {
            f10 = this.f41928b;
        } else if (i12 == 1) {
            float f15 = f11 / this.f41928b;
            measuredHeight = (int) f15;
        } else if (i12 == 2) {
            float f16 = f12 * this.f41928b;
            measuredWidth = (int) f16;
        } else if (i12 == 4) {
            f10 = this.f41928b;
        }
        this.f41927a.m45319a(this.f41928b, f13, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(measuredHeight, MemoryConstants.f12967GB));
    }

    public void setAspectRatio(float f10) {
        if (this.f41928b != f10) {
            this.f41928b = f10;
            requestLayout();
        }
    }

    public void setAspectRatioListener(InterfaceC8587b interfaceC8587b) {
    }

    public void setResizeMode(int i10) {
        if (this.f41929c != i10) {
            this.f41929c = i10;
            requestLayout();
        }
    }
}
