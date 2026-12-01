package p602rb;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.github.mikephil.charting.charts.BarChart;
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

/* JADX INFO: renamed from: rb.n */
/* JADX INFO: loaded from: classes3.dex */
public class C18043n extends C18042m {

    /* JADX INFO: renamed from: p */
    public BarChart f92698p;

    /* JADX INFO: renamed from: q */
    public Path f92699q;

    public C18043n(C18454j c18454j, C14813h c14813h, C18451g c18451g, BarChart barChart) {
        super(c18454j, c14813h, c18451g);
        this.f92699q = new Path();
        this.f92698p = barChart;
    }

    @Override // p602rb.C18042m, p602rb.AbstractC18030a
    /* JADX INFO: renamed from: a */
    public void mo87906a(float f10, float f11, boolean z10) {
        float f12;
        double d10;
        if (this.f92689a.m89570k() > 10.0f && !this.f92689a.m89582w()) {
            C18448d c18448dM89506d = this.f92619c.m89506d(this.f92689a.m89567h(), this.f92689a.m89565f());
            C18448d c18448dM89506d2 = this.f92619c.m89506d(this.f92689a.m89567h(), this.f92689a.m89569j());
            if (z10) {
                f12 = (float) c18448dM89506d2.f94075d;
                d10 = c18448dM89506d.f94075d;
            } else {
                f12 = (float) c18448dM89506d.f94075d;
                d10 = c18448dM89506d2.f94075d;
            }
            float f13 = (float) d10;
            C18448d.m89488c(c18448dM89506d);
            C18448d.m89488c(c18448dM89506d2);
            f10 = f12;
            f11 = f13;
        }
        mo87907b(f10, f11);
    }

    @Override // p602rb.C18042m
    /* JADX INFO: renamed from: d */
    public void mo87961d() {
        this.f92621e.setTypeface(this.f92690h.m76786c());
        this.f92621e.setTextSize(this.f92690h.m76785b());
        C18446b c18446bM89517b = AbstractC18453i.m89517b(this.f92621e, this.f92690h.m76777t());
        float fM76787d = (int) (c18446bM89517b.f94071c + (this.f92690h.m76787d() * 3.5f));
        float f10 = c18446bM89517b.f94072d;
        C18446b c18446bM89535t = AbstractC18453i.m89535t(c18446bM89517b.f94071c, f10, this.f92690h.m76827N());
        this.f92690h.f80688J = Math.round(fM76787d);
        this.f92690h.f80689K = Math.round(f10);
        C14813h c14813h = this.f92690h;
        c14813h.f80690L = (int) (c18446bM89535t.f94071c + (c14813h.m76787d() * 3.5f));
        this.f92690h.f80691M = Math.round(c18446bM89535t.f94072d);
        C18446b.m89485c(c18446bM89535t);
    }

    @Override // p602rb.C18042m
    /* JADX INFO: renamed from: e */
    public void mo87962e(Canvas canvas, float f10, float f11, Path path) {
        path.moveTo(this.f92689a.m89568i(), f11);
        path.lineTo(this.f92689a.m89567h(), f11);
        canvas.drawPath(path, this.f92620d);
        path.reset();
    }

    @Override // p602rb.C18042m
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
                fArr[i11 + 1] = c14813h.f80600m[i11 / 2];
            } else {
                fArr[i11 + 1] = c14813h.f80599l[i11 / 2];
            }
        }
        this.f92619c.m89510h(fArr);
        int i12 = 0;
        while (i12 < i10) {
            float f12 = fArr[i12 + 1];
            if (this.f92689a.m89544C(f12)) {
                AbstractC15676e abstractC15676eM76778u = this.f92690h.m76778u();
                C14813h c14813h2 = this.f92690h;
                String strM80382a = abstractC15676eM76778u.m80382a(c14813h2.f80599l[i12 / 2], c14813h2);
                canvas2 = canvas;
                f11 = f10;
                c18449e2 = c18449e;
                m87963f(canvas2, strM80382a, f11, f12, c18449e2, fM76827N);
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

    @Override // p602rb.C18042m
    /* JADX INFO: renamed from: h */
    public RectF mo87965h() {
        this.f92693k.set(this.f92689a.m89574o());
        this.f92693k.inset(LlmConfig.TEMPERATURE_MIN, -this.f92618b.m76774q());
        return this.f92693k;
    }

    @Override // p602rb.C18042m
    /* JADX INFO: renamed from: i */
    public void mo87966i(Canvas canvas) {
        if (this.f92690h.m76789f() && this.f92690h.m76783z()) {
            float fM76787d = this.f92690h.m76787d();
            this.f92621e.setTypeface(this.f92690h.m76786c());
            this.f92621e.setTextSize(this.f92690h.m76785b());
            this.f92621e.setColor(this.f92690h.m76784a());
            C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            if (this.f92690h.m76828O() == C14813h.a.TOP) {
                c18449eM89490c.f94078c = LlmConfig.TEMPERATURE_MIN;
                c18449eM89490c.f94079d = 0.5f;
                mo87964g(canvas, this.f92689a.m89568i() + fM76787d, c18449eM89490c);
            } else if (this.f92690h.m76828O() == C14813h.a.TOP_INSIDE) {
                c18449eM89490c.f94078c = 1.0f;
                c18449eM89490c.f94079d = 0.5f;
                mo87964g(canvas, this.f92689a.m89568i() - fM76787d, c18449eM89490c);
            } else if (this.f92690h.m76828O() == C14813h.a.BOTTOM) {
                c18449eM89490c.f94078c = 1.0f;
                c18449eM89490c.f94079d = 0.5f;
                mo87964g(canvas, this.f92689a.m89567h() - fM76787d, c18449eM89490c);
            } else if (this.f92690h.m76828O() == C14813h.a.BOTTOM_INSIDE) {
                c18449eM89490c.f94078c = 1.0f;
                c18449eM89490c.f94079d = 0.5f;
                mo87964g(canvas, this.f92689a.m89567h() + fM76787d, c18449eM89490c);
            } else {
                c18449eM89490c.f94078c = LlmConfig.TEMPERATURE_MIN;
                c18449eM89490c.f94079d = 0.5f;
                mo87964g(canvas, this.f92689a.m89568i() + fM76787d, c18449eM89490c);
                c18449eM89490c.f94078c = 1.0f;
                c18449eM89490c.f94079d = 0.5f;
                mo87964g(canvas, this.f92689a.m89567h() - fM76787d, c18449eM89490c);
            }
            C18449e.m89492f(c18449eM89490c);
        }
    }

    @Override // p602rb.C18042m
    /* JADX INFO: renamed from: j */
    public void mo87967j(Canvas canvas) {
        Canvas canvas2;
        if (this.f92690h.m76780w() && this.f92690h.m76789f()) {
            this.f92622f.setColor(this.f92690h.m76767j());
            this.f92622f.setStrokeWidth(this.f92690h.m76769l());
            if (this.f92690h.m76828O() == C14813h.a.TOP || this.f92690h.m76828O() == C14813h.a.TOP_INSIDE || this.f92690h.m76828O() == C14813h.a.BOTH_SIDED) {
                canvas2 = canvas;
                canvas2.drawLine(this.f92689a.m89568i(), this.f92689a.m89569j(), this.f92689a.m89568i(), this.f92689a.m89565f(), this.f92622f);
            } else {
                canvas2 = canvas;
            }
            if (this.f92690h.m76828O() == C14813h.a.BOTTOM || this.f92690h.m76828O() == C14813h.a.BOTTOM_INSIDE || this.f92690h.m76828O() == C14813h.a.BOTH_SIDED) {
                canvas2.drawLine(this.f92689a.m89567h(), this.f92689a.m89569j(), this.f92689a.m89567h(), this.f92689a.m89565f(), this.f92622f);
            }
        }
    }

    @Override // p602rb.C18042m
    /* JADX INFO: renamed from: n */
    public void mo87971n(Canvas canvas) {
        List<C14812g> listM76776s = this.f92690h.m76776s();
        if (listM76776s == null || listM76776s.size() <= 0) {
            return;
        }
        float[] fArr = this.f92694l;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        Path path = this.f92699q;
        path.reset();
        for (int i10 = 0; i10 < listM76776s.size(); i10++) {
            C14812g c14812g = listM76776s.get(i10);
            if (c14812g.m76789f()) {
                int iSave = canvas.save();
                this.f92695m.set(this.f92689a.m89574o());
                this.f92695m.inset(LlmConfig.TEMPERATURE_MIN, -c14812g.m76825n());
                canvas.clipRect(this.f92695m);
                this.f92623g.setStyle(Paint.Style.STROKE);
                this.f92623g.setColor(c14812g.m76824m());
                this.f92623g.setStrokeWidth(c14812g.m76825n());
                this.f92623g.setPathEffect(c14812g.m76820i());
                fArr[1] = c14812g.m76823l();
                this.f92619c.m89510h(fArr);
                path.moveTo(this.f92689a.m89567h(), fArr[1]);
                path.lineTo(this.f92689a.m89568i(), fArr[1]);
                canvas.drawPath(path, this.f92623g);
                path.reset();
                String strM76821j = c14812g.m76821j();
                if (strM76821j != null && !strM76821j.equals("")) {
                    this.f92623g.setStyle(c14812g.m76826o());
                    this.f92623g.setPathEffect(null);
                    this.f92623g.setColor(c14812g.m76784a());
                    this.f92623g.setStrokeWidth(0.5f);
                    this.f92623g.setTextSize(c14812g.m76785b());
                    float fM89516a = AbstractC18453i.m89516a(this.f92623g, strM76821j);
                    float fM89520e = AbstractC18453i.m89520e(4.0f) + c14812g.m76787d();
                    float fM76825n = c14812g.m76825n() + fM89516a + c14812g.m76788e();
                    C14812g.a aVarM76822k = c14812g.m76822k();
                    if (aVarM76822k == C14812g.a.RIGHT_TOP) {
                        this.f92623g.setTextAlign(Paint.Align.RIGHT);
                        canvas.drawText(strM76821j, this.f92689a.m89568i() - fM89520e, (fArr[1] - fM76825n) + fM89516a, this.f92623g);
                    } else if (aVarM76822k == C14812g.a.RIGHT_BOTTOM) {
                        this.f92623g.setTextAlign(Paint.Align.RIGHT);
                        canvas.drawText(strM76821j, this.f92689a.m89568i() - fM89520e, fArr[1] + fM76825n, this.f92623g);
                    } else {
                        C14812g.a aVar = C14812g.a.LEFT_TOP;
                        Paint paint = this.f92623g;
                        if (aVarM76822k == aVar) {
                            paint.setTextAlign(Paint.Align.LEFT);
                            canvas.drawText(strM76821j, this.f92689a.m89567h() + fM89520e, (fArr[1] - fM76825n) + fM89516a, this.f92623g);
                        } else {
                            paint.setTextAlign(Paint.Align.LEFT);
                            canvas.drawText(strM76821j, this.f92689a.m89547F() + fM89520e, fArr[1] + fM76825n, this.f92623g);
                        }
                    }
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
