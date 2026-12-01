package p598r7;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import p408j7.C14778a;
import p453l7.AbstractC15637a;
import p453l7.C15653q;
import p676v7.C19217b;
import p697w7.C19679c;

/* JADX INFO: renamed from: r7.h */
/* JADX INFO: loaded from: classes.dex */
public class C18020h extends AbstractC18014b {

    /* JADX INFO: renamed from: E */
    public final RectF f92541E;

    /* JADX INFO: renamed from: F */
    public final Paint f92542F;

    /* JADX INFO: renamed from: G */
    public final float[] f92543G;

    /* JADX INFO: renamed from: H */
    public final Path f92544H;

    /* JADX INFO: renamed from: I */
    public final C18017e f92545I;

    /* JADX INFO: renamed from: J */
    public AbstractC15637a<ColorFilter, ColorFilter> f92546J;

    /* JADX INFO: renamed from: K */
    public AbstractC15637a<Integer, Integer> f92547K;

    public C18020h(C2546i0 c2546i0, C18017e c18017e) {
        super(c2546i0, c18017e);
        this.f92541E = new RectF();
        C14778a c14778a = new C14778a();
        this.f92542F = c14778a;
        this.f92543G = new float[8];
        this.f92544H = new Path();
        this.f92545I = c18017e;
        c14778a.setAlpha(0);
        c14778a.setStyle(Paint.Style.FILL);
        c14778a.setColor(c18017e.m87846p());
    }

    @Override // p598r7.AbstractC18014b, p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo78897g(rectF, matrix, z10);
        this.f92541E.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f92545I.m87848r(), this.f92545I.m87847q());
        this.f92463o.mapRect(this.f92541E);
        rectF.set(this.f92541E);
    }

    @Override // p598r7.AbstractC18014b, p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        super.mo78899i(t10, c19679c);
        if (t10 == InterfaceC2560p0.f12057K) {
            if (c19679c == null) {
                this.f92546J = null;
                return;
            } else {
                this.f92546J = new C15653q(c19679c);
                return;
            }
        }
        if (t10 == InterfaceC2560p0.f12063a) {
            if (c19679c != null) {
                this.f92547K = new C15653q(c19679c);
            } else {
                this.f92547K = null;
                this.f92542F.setColor(this.f92545I.m87846p());
            }
        }
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: u */
    public void mo87823u(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        int iAlpha = Color.alpha(this.f92545I.m87846p());
        if (iAlpha == 0) {
            return;
        }
        AbstractC15637a<Integer, Integer> abstractC15637a = this.f92547K;
        Integer numMo80257h = abstractC15637a == null ? null : abstractC15637a.mo80257h();
        Paint paint = this.f92542F;
        if (numMo80257h != null) {
            paint.setColor(numMo80257h.intValue());
        } else {
            paint.setColor(this.f92545I.m87846p());
        }
        int iIntValue = (int) ((i10 / 255.0f) * (((iAlpha / 255.0f) * (this.f92472x.m80314h() == null ? 100 : this.f92472x.m80314h().mo80257h().intValue())) / 100.0f) * 255.0f);
        this.f92542F.setAlpha(iIntValue);
        Paint paint2 = this.f92542F;
        if (c19217b != null) {
            c19217b.m92781a(paint2);
        } else {
            paint2.clearShadowLayer();
        }
        AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a2 = this.f92546J;
        if (abstractC15637a2 != null) {
            this.f92542F.setColorFilter(abstractC15637a2.mo80257h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f92543G;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f92545I.m87848r();
            float[] fArr2 = this.f92543G;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f92545I.m87848r();
            this.f92543G[5] = this.f92545I.m87847q();
            float[] fArr3 = this.f92543G;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f92545I.m87847q();
            matrix.mapPoints(this.f92543G);
            this.f92544H.reset();
            Path path = this.f92544H;
            float[] fArr4 = this.f92543G;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f92544H;
            float[] fArr5 = this.f92543G;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f92544H;
            float[] fArr6 = this.f92543G;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f92544H;
            float[] fArr7 = this.f92543G;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f92544H;
            float[] fArr8 = this.f92543G;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f92544H.close();
            canvas.drawPath(this.f92544H, this.f92542F);
        }
    }
}
