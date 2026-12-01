package p602rb;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p412jb.C14812g;
import p412jb.C14814i;
import sb.AbstractC18453i;
import sb.C18448d;
import sb.C18451g;
import sb.C18454j;

/* JADX INFO: renamed from: rb.q */
/* JADX INFO: loaded from: classes3.dex */
public class C18046q extends C18045p {

    /* JADX INFO: renamed from: r */
    public Path f92711r;

    /* JADX INFO: renamed from: s */
    public Path f92712s;

    /* JADX INFO: renamed from: t */
    public float[] f92713t;

    public C18046q(C18454j c18454j, C14814i c14814i, C18451g c18451g) {
        super(c18454j, c14814i, c18451g);
        this.f92711r = new Path();
        this.f92712s = new Path();
        this.f92713t = new float[4];
        this.f92623g.setTextAlign(Paint.Align.LEFT);
    }

    @Override // p602rb.AbstractC18030a
    /* JADX INFO: renamed from: a */
    public void mo87906a(float f10, float f11, boolean z10) {
        float f12;
        double d10;
        if (this.f92689a.m89566g() > 10.0f && !this.f92689a.m89581v()) {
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

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: d */
    public void mo87973d(Canvas canvas, float f10, float[] fArr, float f11) {
        this.f92621e.setTypeface(this.f92701h.m76786c());
        this.f92621e.setTextSize(this.f92701h.m76785b());
        this.f92621e.setColor(this.f92701h.m76784a());
        boolean zM76842Y = this.f92701h.m76842Y();
        C14814i c14814i = this.f92701h;
        int i10 = zM76842Y ? c14814i.f80601n : c14814i.f80601n - 1;
        for (int i11 = !this.f92701h.m76841X() ? 1 : 0; i11 < i10; i11++) {
            canvas.drawText(this.f92701h.m76770m(i11), fArr[i11 * 2], f10 - f11, this.f92621e);
        }
    }

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: e */
    public void mo87974e(Canvas canvas) {
        int iSave = canvas.save();
        this.f92707n.set(this.f92689a.m89574o());
        this.f92707n.inset(-this.f92701h.m76840W(), LlmConfig.TEMPERATURE_MIN);
        canvas.clipRect(this.f92710q);
        C18448d c18448dM89504b = this.f92619c.m89504b(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f92702i.setColor(this.f92701h.m76839V());
        this.f92702i.setStrokeWidth(this.f92701h.m76840W());
        Path path = this.f92711r;
        path.reset();
        path.moveTo(((float) c18448dM89504b.f94074c) - 1.0f, this.f92689a.m89569j());
        path.lineTo(((float) c18448dM89504b.f94074c) - 1.0f, this.f92689a.m89565f());
        canvas.drawPath(path, this.f92702i);
        canvas.restoreToCount(iSave);
    }

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: f */
    public RectF mo87975f() {
        this.f92704k.set(this.f92689a.m89574o());
        this.f92704k.inset(-this.f92618b.m76774q(), LlmConfig.TEMPERATURE_MIN);
        return this.f92704k;
    }

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: g */
    public float[] mo87976g() {
        int length = this.f92705l.length;
        int i10 = this.f92701h.f80601n;
        if (length != i10 * 2) {
            this.f92705l = new float[i10 * 2];
        }
        float[] fArr = this.f92705l;
        for (int i11 = 0; i11 < fArr.length; i11 += 2) {
            fArr[i11] = this.f92701h.f80599l[i11 / 2];
        }
        this.f92619c.m89510h(fArr);
        return fArr;
    }

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: h */
    public Path mo87977h(Path path, int i10, float[] fArr) {
        path.moveTo(fArr[i10], this.f92689a.m89569j());
        path.lineTo(fArr[i10], this.f92689a.m89565f());
        return path;
    }

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: i */
    public void mo87978i(Canvas canvas) {
        float fM89565f;
        if (this.f92701h.m76789f() && this.f92701h.m76783z()) {
            float[] fArrMo87976g = mo87976g();
            this.f92621e.setTypeface(this.f92701h.m76786c());
            this.f92621e.setTextSize(this.f92701h.m76785b());
            this.f92621e.setColor(this.f92701h.m76784a());
            this.f92621e.setTextAlign(Paint.Align.CENTER);
            float fM89520e = AbstractC18453i.m89520e(2.5f);
            float fM89516a = AbstractC18453i.m89516a(this.f92621e, "Q");
            C14814i.a aVarM76831N = this.f92701h.m76831N();
            C14814i.b bVarM76832O = this.f92701h.m76832O();
            if (aVarM76831N == C14814i.a.LEFT) {
                C14814i.b bVar = C14814i.b.OUTSIDE_CHART;
                C18454j c18454j = this.f92689a;
                fM89565f = (bVarM76832O == bVar ? c18454j.m89569j() : c18454j.m89569j()) - fM89520e;
            } else {
                C14814i.b bVar2 = C14814i.b.OUTSIDE_CHART;
                C18454j c18454j2 = this.f92689a;
                fM89565f = (bVarM76832O == bVar2 ? c18454j2.m89565f() : c18454j2.m89565f()) + fM89516a + fM89520e;
            }
            mo87973d(canvas, fM89565f, fArrMo87976g, this.f92701h.m76788e());
        }
    }

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: j */
    public void mo87979j(Canvas canvas) {
        if (this.f92701h.m76789f() && this.f92701h.m76780w()) {
            this.f92622f.setColor(this.f92701h.m76767j());
            this.f92622f.setStrokeWidth(this.f92701h.m76769l());
            C14814i.a aVarM76831N = this.f92701h.m76831N();
            C14814i.a aVar = C14814i.a.LEFT;
            C18454j c18454j = this.f92689a;
            if (aVarM76831N == aVar) {
                canvas.drawLine(c18454j.m89567h(), this.f92689a.m89569j(), this.f92689a.m89568i(), this.f92689a.m89569j(), this.f92622f);
            } else {
                canvas.drawLine(c18454j.m89567h(), this.f92689a.m89565f(), this.f92689a.m89568i(), this.f92689a.m89565f(), this.f92622f);
            }
        }
    }

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: l */
    public void mo87981l(Canvas canvas) {
        char c10;
        List<C14812g> listM76776s = this.f92701h.m76776s();
        if (listM76776s == null || listM76776s.size() <= 0) {
            return;
        }
        float[] fArr = this.f92713t;
        char c11 = 0;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        Path path = this.f92712s;
        path.reset();
        int i10 = 0;
        while (i10 < listM76776s.size()) {
            C14812g c14812g = listM76776s.get(i10);
            if (c14812g.m76789f()) {
                int iSave = canvas.save();
                this.f92710q.set(this.f92689a.m89574o());
                this.f92710q.inset(-c14812g.m76825n(), f10);
                canvas.clipRect(this.f92710q);
                fArr[c11] = c14812g.m76823l();
                fArr[2] = c14812g.m76823l();
                this.f92619c.m89510h(fArr);
                fArr[1] = this.f92689a.m89569j();
                fArr[3] = this.f92689a.m89565f();
                path.moveTo(fArr[c11], fArr[1]);
                path.lineTo(fArr[2], fArr[3]);
                this.f92623g.setStyle(Paint.Style.STROKE);
                this.f92623g.setColor(c14812g.m76824m());
                this.f92623g.setPathEffect(c14812g.m76820i());
                this.f92623g.setStrokeWidth(c14812g.m76825n());
                canvas.drawPath(path, this.f92623g);
                path.reset();
                String strM76821j = c14812g.m76821j();
                if (strM76821j == null || strM76821j.equals("")) {
                    c10 = c11;
                } else {
                    this.f92623g.setStyle(c14812g.m76826o());
                    this.f92623g.setPathEffect(null);
                    this.f92623g.setColor(c14812g.m76784a());
                    this.f92623g.setTypeface(c14812g.m76786c());
                    this.f92623g.setStrokeWidth(0.5f);
                    this.f92623g.setTextSize(c14812g.m76785b());
                    float fM76825n = c14812g.m76825n() + c14812g.m76787d();
                    float fM89520e = AbstractC18453i.m89520e(2.0f) + c14812g.m76788e();
                    C14812g.a aVarM76822k = c14812g.m76822k();
                    c10 = c11;
                    if (aVarM76822k == C14812g.a.RIGHT_TOP) {
                        float fM89516a = AbstractC18453i.m89516a(this.f92623g, strM76821j);
                        this.f92623g.setTextAlign(Paint.Align.LEFT);
                        canvas.drawText(strM76821j, fArr[c10] + fM76825n, this.f92689a.m89569j() + fM89520e + fM89516a, this.f92623g);
                    } else if (aVarM76822k == C14812g.a.RIGHT_BOTTOM) {
                        this.f92623g.setTextAlign(Paint.Align.LEFT);
                        canvas.drawText(strM76821j, fArr[c10] + fM76825n, this.f92689a.m89565f() - fM89520e, this.f92623g);
                    } else {
                        C14812g.a aVar = C14812g.a.LEFT_TOP;
                        Paint paint = this.f92623g;
                        if (aVarM76822k == aVar) {
                            paint.setTextAlign(Paint.Align.RIGHT);
                            canvas.drawText(strM76821j, fArr[c10] - fM76825n, this.f92689a.m89569j() + fM89520e + AbstractC18453i.m89516a(this.f92623g, strM76821j), this.f92623g);
                        } else {
                            paint.setTextAlign(Paint.Align.RIGHT);
                            canvas.drawText(strM76821j, fArr[c10] - fM76825n, this.f92689a.m89565f() - fM89520e, this.f92623g);
                        }
                    }
                }
                canvas.restoreToCount(iSave);
            } else {
                c10 = c11;
            }
            i10++;
            c11 = c10;
            f10 = LlmConfig.TEMPERATURE_MIN;
        }
    }
}
