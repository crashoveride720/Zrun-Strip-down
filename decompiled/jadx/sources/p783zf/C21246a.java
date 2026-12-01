package p783zf;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import com.zijun.voicelib.llm.LlmConfig;
import p447l1.C15608c;

/* JADX INFO: renamed from: zf.a */
/* JADX INFO: loaded from: classes4.dex */
public class C21246a {

    /* JADX INFO: renamed from: i */
    public static final int[] f102974i = new int[3];

    /* JADX INFO: renamed from: j */
    public static final float[] f102975j = {LlmConfig.TEMPERATURE_MIN, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    public static final int[] f102976k = new int[4];

    /* JADX INFO: renamed from: l */
    public static final float[] f102977l = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a */
    public final Paint f102978a;

    /* JADX INFO: renamed from: b */
    public final Paint f102979b;

    /* JADX INFO: renamed from: c */
    public final Paint f102980c;

    /* JADX INFO: renamed from: d */
    public int f102981d;

    /* JADX INFO: renamed from: e */
    public int f102982e;

    /* JADX INFO: renamed from: f */
    public int f102983f;

    /* JADX INFO: renamed from: g */
    public final Path f102984g;

    /* JADX INFO: renamed from: h */
    public final Paint f102985h;

    public C21246a(int i10) {
        this.f102984g = new Path();
        Paint paint = new Paint();
        this.f102985h = paint;
        this.f102978a = new Paint();
        m99066d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f102979b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f102980c = new Paint(paint2);
    }

    /* JADX INFO: renamed from: a */
    public void m99063a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < LlmConfig.TEMPERATURE_MIN;
        Path path = this.f102984g;
        if (z10) {
            int[] iArr = f102976k;
            iArr[0] = 0;
            iArr[1] = this.f102983f;
            iArr[2] = this.f102982e;
            iArr[3] = this.f102981d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f102976k;
            iArr2[0] = 0;
            iArr2[1] = this.f102981d;
            iArr2[2] = this.f102982e;
            iArr2[3] = this.f102983f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = f102977l;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.f102979b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f102976k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f102985h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.f102979b);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    public void m99064b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(LlmConfig.TEMPERATURE_MIN, -i10);
        int[] iArr = f102974i;
        iArr[0] = this.f102983f;
        iArr[1] = this.f102982e;
        iArr[2] = this.f102981d;
        Paint paint = this.f102980c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f102975j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f102980c);
        canvas.restore();
    }

    /* JADX INFO: renamed from: c */
    public Paint m99065c() {
        return this.f102978a;
    }

    /* JADX INFO: renamed from: d */
    public void m99066d(int i10) {
        this.f102981d = C15608c.m80130k(i10, 68);
        this.f102982e = C15608c.m80130k(i10, 20);
        this.f102983f = C15608c.m80130k(i10, 0);
        this.f102978a.setColor(this.f102981d);
    }

    public C21246a() {
        this(-16777216);
    }
}
