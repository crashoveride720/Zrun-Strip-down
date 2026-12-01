package p676v7;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: v7.b */
/* JADX INFO: loaded from: classes.dex */
public class C19217b {

    /* JADX INFO: renamed from: a */
    public float f97143a;

    /* JADX INFO: renamed from: b */
    public float f97144b;

    /* JADX INFO: renamed from: c */
    public float f97145c;

    /* JADX INFO: renamed from: d */
    public int f97146d;

    /* JADX INFO: renamed from: e */
    public float[] f97147e = null;

    public C19217b(C19217b c19217b) {
        this.f97143a = LlmConfig.TEMPERATURE_MIN;
        this.f97144b = LlmConfig.TEMPERATURE_MIN;
        this.f97145c = LlmConfig.TEMPERATURE_MIN;
        this.f97146d = 0;
        this.f97143a = c19217b.f97143a;
        this.f97144b = c19217b.f97144b;
        this.f97145c = c19217b.f97145c;
        this.f97146d = c19217b.f97146d;
    }

    /* JADX INFO: renamed from: a */
    public void m92781a(Paint paint) {
        if (Color.alpha(this.f97146d) > 0) {
            paint.setShadowLayer(Math.max(this.f97143a, Float.MIN_VALUE), this.f97144b, this.f97145c, this.f97146d);
        } else {
            paint.clearShadowLayer();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m92782b(C19238w.a aVar) {
        if (Color.alpha(this.f97146d) > 0) {
            aVar.f97203d = this;
        } else {
            aVar.f97203d = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m92783c(int i10, Paint paint) {
        int iM92878l = C19239x.m92878l(Color.alpha(this.f97146d), C19226k.m92831c(i10, 0, 255));
        if (iM92878l <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f97143a, Float.MIN_VALUE), this.f97144b, this.f97145c, Color.argb(iM92878l, Color.red(this.f97146d), Color.green(this.f97146d), Color.blue(this.f97146d)));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m92784d(int i10, C19238w.a aVar) {
        C19217b c19217b = new C19217b(this);
        aVar.f97203d = c19217b;
        c19217b.m92789i(i10);
    }

    /* JADX INFO: renamed from: e */
    public int m92785e() {
        return this.f97146d;
    }

    /* JADX INFO: renamed from: f */
    public float m92786f() {
        return this.f97144b;
    }

    /* JADX INFO: renamed from: g */
    public float m92787g() {
        return this.f97145c;
    }

    /* JADX INFO: renamed from: h */
    public float m92788h() {
        return this.f97143a;
    }

    /* JADX INFO: renamed from: i */
    public void m92789i(int i10) {
        this.f97146d = Color.argb(Math.round((Color.alpha(this.f97146d) * C19226k.m92831c(i10, 0, 255)) / 255.0f), Color.red(this.f97146d), Color.green(this.f97146d), Color.blue(this.f97146d));
    }

    /* JADX INFO: renamed from: j */
    public boolean m92790j(C19217b c19217b) {
        return this.f97143a == c19217b.f97143a && this.f97144b == c19217b.f97144b && this.f97145c == c19217b.f97145c && this.f97146d == c19217b.f97146d;
    }

    /* JADX INFO: renamed from: k */
    public void m92791k(Matrix matrix) {
        if (this.f97147e == null) {
            this.f97147e = new float[2];
        }
        float[] fArr = this.f97147e;
        fArr[0] = this.f97144b;
        fArr[1] = this.f97145c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f97147e;
        this.f97144b = fArr2[0];
        this.f97145c = fArr2[1];
        this.f97143a = matrix.mapRadius(this.f97143a);
    }

    public C19217b(float f10, float f11, float f12, int i10) {
        this.f97143a = f10;
        this.f97144b = f11;
        this.f97145c = f12;
        this.f97146d = i10;
    }
}
