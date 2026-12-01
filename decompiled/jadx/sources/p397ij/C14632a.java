package p397ij;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import com.zijun.voicelib.llm.LlmConfig;
import p375hj.AbstractC14377a;

/* JADX INFO: renamed from: ij.a */
/* JADX INFO: loaded from: classes3.dex */
public class C14632a extends AbstractC14377a {

    /* JADX INFO: renamed from: b */
    public int f80090b = 0;

    /* JADX INFO: renamed from: c */
    public int f80091c = 0;

    /* JADX INFO: renamed from: d */
    public final Path f80092d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (this.f80090b != iWidth || this.f80091c != iHeight) {
            this.f80092d.reset();
            float f10 = (iWidth * 30) / 225;
            float f11 = f10 * 0.70710677f;
            float f12 = f10 / 0.70710677f;
            float f13 = iWidth;
            float f14 = f13 / 2.0f;
            float f15 = iHeight;
            this.f80092d.moveTo(f14, f15);
            float f16 = f15 / 2.0f;
            this.f80092d.lineTo(LlmConfig.TEMPERATURE_MIN, f16);
            float f17 = f16 - f11;
            this.f80092d.lineTo(f11, f17);
            float f18 = f10 / 2.0f;
            float f19 = f14 - f18;
            float f20 = (f15 - f12) - f18;
            this.f80092d.lineTo(f19, f20);
            this.f80092d.lineTo(f19, LlmConfig.TEMPERATURE_MIN);
            float f21 = f14 + f18;
            this.f80092d.lineTo(f21, LlmConfig.TEMPERATURE_MIN);
            this.f80092d.lineTo(f21, f20);
            this.f80092d.lineTo(f13 - f11, f17);
            this.f80092d.lineTo(f13, f16);
            this.f80092d.close();
            this.f80090b = iWidth;
            this.f80091c = iHeight;
        }
        canvas.drawPath(this.f80092d, this.f79075a);
    }
}
