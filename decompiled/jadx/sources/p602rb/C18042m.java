package p602rb;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import lb.AbstractC15676e;
import p412jb.C14812g;
import p412jb.C14813h;
import sb.AbstractC18453i;
import sb.C18446b;
import sb.C18448d;
import sb.C18449e;
import sb.C18451g;
import sb.C18454j;

/* JADX INFO: renamed from: rb.m */
/* JADX INFO: loaded from: classes3.dex */
public class C18042m extends AbstractC18030a {

    /* JADX INFO: renamed from: h */
    public C14813h f92690h;

    /* JADX INFO: renamed from: i */
    public Path f92691i;

    /* JADX INFO: renamed from: j */
    public float[] f92692j;

    /* JADX INFO: renamed from: k */
    public RectF f92693k;

    /* JADX INFO: renamed from: l */
    public float[] f92694l;

    /* JADX INFO: renamed from: m */
    public RectF f92695m;

    /* JADX INFO: renamed from: n */
    public float[] f92696n;

    /* JADX INFO: renamed from: o */
    public Path f92697o;

    public C18042m(C18454j c18454j, C14813h c14813h, C18451g c18451g) {
        super(c18454j, c18451g, c14813h);
        this.f92691i = new Path();
        this.f92692j = new float[2];
        this.f92693k = new RectF();
        this.f92694l = new float[2];
        this.f92695m = new RectF();
        this.f92696n = new float[4];
        this.f92697o = new Path();
        this.f92690h = c14813h;
        this.f92621e.setColor(-16777216);
        this.f92621e.setTextAlign(Paint.Align.CENTER);
        this.f92621e.setTextSize(AbstractC18453i.m89520e(10.0f));
    }

    @Override // p602rb.AbstractC18030a
    /* JADX INFO: renamed from: a */
    public void mo87906a(float f10, float f11, boolean z10) {
        float f12;
        double d10;
        if (this.f92689a.m89570k() > 10.0f && !this.f92689a.m89581v()) {
            C18448d c18448dM89506d = this.f92619c.m89506d(this.f92689a.m89567h(), this.f92689a.m89569j());
            C18448d c18448dM89506d2 = this.f92619c.m89506d(this.f92689a.m89568i(), this.f92689a.m89569j());
            if (z10) {
                f12 = (float) c18448dM89506d2.f94074c;
                d10 = c18448dM89506d.f94074c;
            } else {
                f12 = (float) c18448dM89506d.f94074c;
                d10 = c18448dM89506d2.f94074c;
            }
            float f13 = (float) d10;
            C18448d.m89488c(c18448dM89506d);
            C18448d.m89488c(c18448dM89506d2);
            f10 = f12;
            f11 = f13;
        }
        mo87907b(f10, f11);
    }

    @Override // p602rb.AbstractC18030a
    /* JADX INFO: renamed from: b */
    public void mo87907b(float f10, float f11) {
        super.mo87907b(f10, f11);
        mo87961d();
    }

    /* JADX INFO: renamed from: d */
    public void mo87961d() {
        String strM76777t = this.f92690h.m76777t();
        this.f92621e.setTypeface(this.f92690h.m76786c());
        this.f92621e.setTextSize(this.f92690h.m76785b());
        C18446b c18446bM89517b = AbstractC18453i.m89517b(this.f92621e, strM76777t);
        float f10 = c18446bM89517b.f94071c;
        float fM89516a = AbstractC18453i.m89516a(this.f92621e, "Q");
        C18446b c18446bM89535t = AbstractC18453i.m89535t(f10, fM89516a, this.f92690h.m76827N());
        this.f92690h.f80688J = Math.round(f10);
        this.f92690h.f80689K = Math.round(fM89516a);
        this.f92690h.f80690L = Math.round(c18446bM89535t.f94071c);
        this.f92690h.f80691M = Math.round(c18446bM89535t.f94072d);
        C18446b.m89485c(c18446bM89535t);
        C18446b.m89485c(c18446bM89517b);
    }

    /* JADX INFO: renamed from: e */
    public void mo87962e(Canvas canvas, float f10, float f11, Path path) {
        path.moveTo(f10, this.f92689a.m89565f());
        path.lineTo(f10, this.f92689a.m89569j());
        canvas.drawPath(path, this.f92620d);
        path.reset();
    }

    /* JADX INFO: renamed from: f */
    public void m87963f(Canvas canvas, String str, float f10, float f11, C18449e c18449e, float f12) {
        AbstractC18453i.m89522g(canvas, str, f10, f11, this.f92621e, c18449e, f12);
    }

    /* JADX INFO: renamed from: g */
    public void mo87964g(Canvas canvas, float f10, C18449e c18449e) {
        Canvas canvas2;
        float f11;
        C18449e c18449e2;
        float fM76827N = this.f92690h.m76827N();
        boolean zM76779v = this.f92690h.m76779v();
        int i10 = this.f92690h.f80601n * 2;
        float[] fArr = new float[i10];
        for (int i11 = 0; i11 < i10; i11 += 2) {
            C14813h c14813h = this.f92690h;
            if (zM76779v) {
                fArr[i11] = c14813h.f80600m[i11 / 2];
            } else {
                fArr[i11] = c14813h.f80599l[i11 / 2];
            }
        }
        this.f92619c.m89510h(fArr);
        int i12 = 0;
        while (i12 < i10) {
            float fM89519d = fArr[i12];
            if (this.f92689a.m89543B(fM89519d)) {
                AbstractC15676e abstractC15676eM76778u = this.f92690h.m76778u();
                C14813h c14813h2 = this.f92690h;
                int i13 = i12 / 2;
                String strM80382a = abstractC15676eM76778u.m80382a(c14813h2.f80599l[i13], c14813h2);
                if (this.f92690h.m76829P()) {
                    int i14 = this.f92690h.f80601n;
                    if (i13 == i14 - 1 && i14 > 1) {
                        float fM89519d2 = AbstractC18453i.m89519d(this.f92621e, strM80382a);
                        if (fM89519d2 > this.f92689a.m89548G() * 2.0f && fM89519d + fM89519d2 > this.f92689a.m89572m()) {
                            fM89519d -= fM89519d2 / 2.0f;
                        }
                    } else if (i12 == 0) {
                        fM89519d += AbstractC18453i.m89519d(this.f92621e, strM80382a) / 2.0f;
                    }
                }
                canvas2 = canvas;
                f11 = f10;
                c18449e2 = c18449e;
                m87963f(canvas2, strM80382a, fM89519d, f11, c18449e2, fM76827N);
            } else {
                canvas2 = canvas;
                f11 = f10;
                c18449e2 = c18449e;
            }
            i12 += 2;
            canvas = canvas2;
            f10 = f11;
            c18449e = c18449e2;
        }
    }

    /* JADX INFO: renamed from: h */
    public RectF mo87965h() {
        this.f92693k.set(this.f92689a.m89574o());
        this.f92693k.inset(-this.f92618b.m76774q(), LlmConfig.TEMPERATURE_MIN);
        return this.f92693k;
    }

    /* JADX INFO: renamed from: i */
    public void mo87966i(Canvas canvas) {
        if (this.f92690h.m76789f() && this.f92690h.m76783z()) {
            float fM76788e = this.f92690h.m76788e();
            this.f92621e.setTypeface(this.f92690h.m76786c());
            this.f92621e.setTextSize(this.f92690h.m76785b());
            this.f92621e.setColor(this.f92690h.m76784a());
            C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            if (this.f92690h.m76828O() == C14813h.a.TOP) {
                c18449eM89490c.f94078c = 0.5f;
                c18449eM89490c.f94079d = 1.0f;
                mo87964g(canvas, this.f92689a.m89569j() - fM76788e, c18449eM89490c);
            } else if (this.f92690h.m76828O() == C14813h.a.TOP_INSIDE) {
                c18449eM89490c.f94078c = 0.5f;
                c18449eM89490c.f94079d = 1.0f;
                mo87964g(canvas, this.f92689a.m89569j() + fM76788e + this.f92690h.f80691M, c18449eM89490c);
            } else if (this.f92690h.m76828O() == C14813h.a.BOTTOM) {
                c18449eM89490c.f94078c = 0.5f;
                c18449eM89490c.f94079d = LlmConfig.TEMPERATURE_MIN;
                mo87964g(canvas, this.f92689a.m89565f() + fM76788e, c18449eM89490c);
            } else if (this.f92690h.m76828O() == C14813h.a.BOTTOM_INSIDE) {
                c18449eM89490c.f94078c = 0.5f;
                c18449eM89490c.f94079d = LlmConfig.TEMPERATURE_MIN;
                mo87964g(canvas, (this.f92689a.m89565f() - fM76788e) - this.f92690h.f80691M, c18449eM89490c);
            } else {
                c18449eM89490c.f94078c = 0.5f;
                c18449eM89490c.f94079d = 1.0f;
                mo87964g(canvas, this.f92689a.m89569j() - fM76788e, c18449eM89490c);
                c18449eM89490c.f94078c = 0.5f;
                c18449eM89490c.f94079d = LlmConfig.TEMPERATURE_MIN;
                mo87964g(canvas, this.f92689a.m89565f() + fM76788e, c18449eM89490c);
            }
            C18449e.m89492f(c18449eM89490c);
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo87967j(Canvas canvas) {
        Canvas canvas2;
        if (this.f92690h.m76780w() && this.f92690h.m76789f()) {
            this.f92622f.setColor(this.f92690h.m76767j());
            this.f92622f.setStrokeWidth(this.f92690h.m76769l());
            this.f92622f.setPathEffect(this.f92690h.m76768k());
            if (this.f92690h.m76828O() == C14813h.a.TOP || this.f92690h.m76828O() == C14813h.a.TOP_INSIDE || this.f92690h.m76828O() == C14813h.a.BOTH_SIDED) {
                canvas2 = canvas;
                canvas2.drawLine(this.f92689a.m89567h(), this.f92689a.m89569j(), this.f92689a.m89568i(), this.f92689a.m89569j(), this.f92622f);
            } else {
                canvas2 = canvas;
            }
            if (this.f92690h.m76828O() == C14813h.a.BOTTOM || this.f92690h.m76828O() == C14813h.a.BOTTOM_INSIDE || this.f92690h.m76828O() == C14813h.a.BOTH_SIDED) {
                canvas2.drawLine(this.f92689a.m89567h(), this.f92689a.m89565f(), this.f92689a.m89568i(), this.f92689a.m89565f(), this.f92622f);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m87968k(Canvas canvas) {
        if (this.f92690h.m76782y() && this.f92690h.m76789f()) {
            int iSave = canvas.save();
            canvas.clipRect(mo87965h());
            if (this.f92692j.length != this.f92618b.f80601n * 2) {
                this.f92692j = new float[this.f92690h.f80601n * 2];
            }
            float[] fArr = this.f92692j;
            for (int i10 = 0; i10 < fArr.length; i10 += 2) {
                float[] fArr2 = this.f92690h.f80599l;
                int i11 = i10 / 2;
                fArr[i10] = fArr2[i11];
                fArr[i10 + 1] = fArr2[i11];
            }
            this.f92619c.m89510h(fArr);
            m87972o();
            Path path = this.f92691i;
            path.reset();
            for (int i12 = 0; i12 < fArr.length; i12 += 2) {
                mo87962e(canvas, fArr[i12], fArr[i12 + 1], path);
            }
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m87969l(Canvas canvas, C14812g c14812g, float[] fArr, float f10) {
        String strM76821j = c14812g.m76821j();
        if (strM76821j == null || strM76821j.equals("")) {
            return;
        }
        this.f92623g.setStyle(c14812g.m76826o());
        this.f92623g.setPathEffect(null);
        this.f92623g.setColor(c14812g.m76784a());
        this.f92623g.setStrokeWidth(0.5f);
        this.f92623g.setTextSize(c14812g.m76785b());
        float fM76825n = c14812g.m76825n() + c14812g.m76787d();
        C14812g.a aVarM76822k = c14812g.m76822k();
        if (aVarM76822k == C14812g.a.RIGHT_TOP) {
            float fM89516a = AbstractC18453i.m89516a(this.f92623g, strM76821j);
            this.f92623g.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(strM76821j, fArr[0] + fM76825n, this.f92689a.m89569j() + f10 + fM89516a, this.f92623g);
        } else {
            if (aVarM76822k == C14812g.a.RIGHT_BOTTOM) {
                this.f92623g.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(strM76821j, fArr[0] + fM76825n, this.f92689a.m89565f() - f10, this.f92623g);
                return;
            }
            C14812g.a aVar = C14812g.a.LEFT_TOP;
            Paint paint = this.f92623g;
            if (aVarM76822k != aVar) {
                paint.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(strM76821j, fArr[0] - fM76825n, this.f92689a.m89565f() - f10, this.f92623g);
            } else {
                paint.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(strM76821j, fArr[0] - fM76825n, this.f92689a.m89569j() + f10 + AbstractC18453i.m89516a(this.f92623g, strM76821j), this.f92623g);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m87970m(Canvas canvas, C14812g c14812g, float[] fArr) {
        float[] fArr2 = this.f92696n;
        fArr2[0] = fArr[0];
        fArr2[1] = this.f92689a.m89569j();
        float[] fArr3 = this.f92696n;
        fArr3[2] = fArr[0];
        fArr3[3] = this.f92689a.m89565f();
        this.f92697o.reset();
        Path path = this.f92697o;
        float[] fArr4 = this.f92696n;
        path.moveTo(fArr4[0], fArr4[1]);
        Path path2 = this.f92697o;
        float[] fArr5 = this.f92696n;
        path2.lineTo(fArr5[2], fArr5[3]);
        this.f92623g.setStyle(Paint.Style.STROKE);
        this.f92623g.setColor(c14812g.m76824m());
        this.f92623g.setStrokeWidth(c14812g.m76825n());
        this.f92623g.setPathEffect(c14812g.m76820i());
        canvas.drawPath(this.f92697o, this.f92623g);
    }

    /* JADX INFO: renamed from: n */
    public void mo87971n(Canvas canvas) {
        List<C14812g> listM76776s = this.f92690h.m76776s();
        if (listM76776s == null || listM76776s.size() <= 0) {
            return;
        }
        float[] fArr = this.f92694l;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        for (int i10 = 0; i10 < listM76776s.size(); i10++) {
            C14812g c14812g = listM76776s.get(i10);
            if (c14812g.m76789f()) {
                int iSave = canvas.save();
                this.f92695m.set(this.f92689a.m89574o());
                this.f92695m.inset(-c14812g.m76825n(), LlmConfig.TEMPERATURE_MIN);
                canvas.clipRect(this.f92695m);
                fArr[0] = c14812g.m76823l();
                fArr[1] = 0.0f;
                this.f92619c.m89510h(fArr);
                m87970m(canvas, c14812g, fArr);
                m87969l(canvas, c14812g, fArr, c14812g.m76788e() + 2.0f);
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m87972o() {
        this.f92620d.setColor(this.f92690h.m76772o());
        this.f92620d.setStrokeWidth(this.f92690h.m76774q());
        this.f92620d.setPathEffect(this.f92690h.m76773p());
    }
}
