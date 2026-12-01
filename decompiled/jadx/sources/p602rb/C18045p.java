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

/* JADX INFO: renamed from: rb.p */
/* JADX INFO: loaded from: classes3.dex */
public class C18045p extends AbstractC18030a {

    /* JADX INFO: renamed from: h */
    public C14814i f92701h;

    /* JADX INFO: renamed from: i */
    public Paint f92702i;

    /* JADX INFO: renamed from: j */
    public Path f92703j;

    /* JADX INFO: renamed from: k */
    public RectF f92704k;

    /* JADX INFO: renamed from: l */
    public float[] f92705l;

    /* JADX INFO: renamed from: m */
    public Path f92706m;

    /* JADX INFO: renamed from: n */
    public RectF f92707n;

    /* JADX INFO: renamed from: o */
    public Path f92708o;

    /* JADX INFO: renamed from: p */
    public float[] f92709p;

    /* JADX INFO: renamed from: q */
    public RectF f92710q;

    public C18045p(C18454j c18454j, C14814i c14814i, C18451g c18451g) {
        super(c18454j, c18451g, c14814i);
        this.f92703j = new Path();
        this.f92704k = new RectF();
        this.f92705l = new float[2];
        this.f92706m = new Path();
        this.f92707n = new RectF();
        this.f92708o = new Path();
        this.f92709p = new float[2];
        this.f92710q = new RectF();
        this.f92701h = c14814i;
        if (this.f92689a != null) {
            this.f92621e.setColor(-16777216);
            this.f92621e.setTextSize(AbstractC18453i.m89520e(10.0f));
            Paint paint = new Paint(1);
            this.f92702i = paint;
            paint.setColor(-7829368);
            this.f92702i.setStrokeWidth(1.0f);
            this.f92702i.setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo87973d(Canvas canvas, float f10, float[] fArr, float f11) {
        boolean zM76842Y = this.f92701h.m76842Y();
        C14814i c14814i = this.f92701h;
        int i10 = zM76842Y ? c14814i.f80601n : c14814i.f80601n - 1;
        for (int i11 = !this.f92701h.m76841X() ? 1 : 0; i11 < i10; i11++) {
            canvas.drawText(this.f92701h.m76770m(i11), f10, fArr[(i11 * 2) + 1] + f11, this.f92621e);
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo87974e(Canvas canvas) {
        int iSave = canvas.save();
        this.f92707n.set(this.f92689a.m89574o());
        this.f92707n.inset(LlmConfig.TEMPERATURE_MIN, -this.f92701h.m76840W());
        canvas.clipRect(this.f92707n);
        C18448d c18448dM89504b = this.f92619c.m89504b(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f92702i.setColor(this.f92701h.m76839V());
        this.f92702i.setStrokeWidth(this.f92701h.m76840W());
        Path path = this.f92706m;
        path.reset();
        path.moveTo(this.f92689a.m89567h(), (float) c18448dM89504b.f94075d);
        path.lineTo(this.f92689a.m89568i(), (float) c18448dM89504b.f94075d);
        canvas.drawPath(path, this.f92702i);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: f */
    public RectF mo87975f() {
        this.f92704k.set(this.f92689a.m89574o());
        this.f92704k.inset(LlmConfig.TEMPERATURE_MIN, -this.f92618b.m76774q());
        return this.f92704k;
    }

    /* JADX INFO: renamed from: g */
    public float[] mo87976g() {
        int length = this.f92705l.length;
        int i10 = this.f92701h.f80601n;
        if (length != i10 * 2) {
            this.f92705l = new float[i10 * 2];
        }
        float[] fArr = this.f92705l;
        for (int i11 = 0; i11 < fArr.length; i11 += 2) {
            fArr[i11 + 1] = this.f92701h.f80599l[i11 / 2];
        }
        this.f92619c.m89510h(fArr);
        return fArr;
    }

    /* JADX INFO: renamed from: h */
    public Path mo87977h(Path path, int i10, float[] fArr) {
        int i11 = i10 + 1;
        path.moveTo(this.f92689a.m89547F(), fArr[i11]);
        path.lineTo(this.f92689a.m89568i(), fArr[i11]);
        return path;
    }

    /* JADX INFO: renamed from: i */
    public void mo87978i(Canvas canvas) {
        float fM89568i;
        float fM89568i2;
        float f10;
        if (this.f92701h.m76789f() && this.f92701h.m76783z()) {
            float[] fArrMo87976g = mo87976g();
            this.f92621e.setTypeface(this.f92701h.m76786c());
            this.f92621e.setTextSize(this.f92701h.m76785b());
            this.f92621e.setColor(this.f92701h.m76784a());
            float fM76787d = this.f92701h.m76787d();
            float fM89516a = (AbstractC18453i.m89516a(this.f92621e, "A") / 2.5f) + this.f92701h.m76788e();
            C14814i.a aVarM76831N = this.f92701h.m76831N();
            C14814i.b bVarM76832O = this.f92701h.m76832O();
            if (aVarM76831N == C14814i.a.LEFT) {
                C14814i.b bVar = C14814i.b.OUTSIDE_CHART;
                Paint paint = this.f92621e;
                if (bVarM76832O == bVar) {
                    paint.setTextAlign(Paint.Align.RIGHT);
                    fM89568i = this.f92689a.m89547F();
                    f10 = fM89568i - fM76787d;
                } else {
                    paint.setTextAlign(Paint.Align.LEFT);
                    fM89568i2 = this.f92689a.m89547F();
                    f10 = fM89568i2 + fM76787d;
                }
            } else {
                C14814i.b bVar2 = C14814i.b.OUTSIDE_CHART;
                Paint paint2 = this.f92621e;
                if (bVarM76832O == bVar2) {
                    paint2.setTextAlign(Paint.Align.LEFT);
                    fM89568i2 = this.f92689a.m89568i();
                    f10 = fM89568i2 + fM76787d;
                } else {
                    paint2.setTextAlign(Paint.Align.RIGHT);
                    fM89568i = this.f92689a.m89568i();
                    f10 = fM89568i - fM76787d;
                }
            }
            mo87973d(canvas, f10, fArrMo87976g, fM89516a);
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo87979j(Canvas canvas) {
        if (this.f92701h.m76789f() && this.f92701h.m76780w()) {
            this.f92622f.setColor(this.f92701h.m76767j());
            this.f92622f.setStrokeWidth(this.f92701h.m76769l());
            C14814i.a aVarM76831N = this.f92701h.m76831N();
            C14814i.a aVar = C14814i.a.LEFT;
            C18454j c18454j = this.f92689a;
            if (aVarM76831N == aVar) {
                canvas.drawLine(c18454j.m89567h(), this.f92689a.m89569j(), this.f92689a.m89567h(), this.f92689a.m89565f(), this.f92622f);
            } else {
                canvas.drawLine(c18454j.m89568i(), this.f92689a.m89569j(), this.f92689a.m89568i(), this.f92689a.m89565f(), this.f92622f);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m87980k(Canvas canvas) {
        if (this.f92701h.m76789f()) {
            if (this.f92701h.m76782y()) {
                int iSave = canvas.save();
                canvas.clipRect(mo87975f());
                float[] fArrMo87976g = mo87976g();
                this.f92620d.setColor(this.f92701h.m76772o());
                this.f92620d.setStrokeWidth(this.f92701h.m76774q());
                this.f92620d.setPathEffect(this.f92701h.m76773p());
                Path path = this.f92703j;
                path.reset();
                for (int i10 = 0; i10 < fArrMo87976g.length; i10 += 2) {
                    canvas.drawPath(mo87977h(path, i10, fArrMo87976g), this.f92620d);
                    path.reset();
                }
                canvas.restoreToCount(iSave);
            }
            if (this.f92701h.m76843Z()) {
                mo87974e(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void mo87981l(Canvas canvas) {
        List<C14812g> listM76776s = this.f92701h.m76776s();
        if (listM76776s == null || listM76776s.size() <= 0) {
            return;
        }
        float[] fArr = this.f92709p;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        Path path = this.f92708o;
        path.reset();
        for (int i10 = 0; i10 < listM76776s.size(); i10++) {
            C14812g c14812g = listM76776s.get(i10);
            if (c14812g.m76789f()) {
                int iSave = canvas.save();
                this.f92710q.set(this.f92689a.m89574o());
                this.f92710q.inset(LlmConfig.TEMPERATURE_MIN, -c14812g.m76825n());
                canvas.clipRect(this.f92710q);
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
                    this.f92623g.setTypeface(c14812g.m76786c());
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
