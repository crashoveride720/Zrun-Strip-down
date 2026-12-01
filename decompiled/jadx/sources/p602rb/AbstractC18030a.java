package p602rb;

import android.graphics.Paint;
import p412jb.AbstractC14806a;
import sb.AbstractC18453i;
import sb.C18448d;
import sb.C18451g;
import sb.C18454j;

/* JADX INFO: renamed from: rb.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18030a extends AbstractC18041l {

    /* JADX INFO: renamed from: b */
    public AbstractC14806a f92618b;

    /* JADX INFO: renamed from: c */
    public C18451g f92619c;

    /* JADX INFO: renamed from: d */
    public Paint f92620d;

    /* JADX INFO: renamed from: e */
    public Paint f92621e;

    /* JADX INFO: renamed from: f */
    public Paint f92622f;

    /* JADX INFO: renamed from: g */
    public Paint f92623g;

    public AbstractC18030a(C18454j c18454j, C18451g c18451g, AbstractC14806a abstractC14806a) {
        super(c18454j);
        this.f92619c = c18451g;
        this.f92618b = abstractC14806a;
        if (this.f92689a != null) {
            this.f92621e = new Paint(1);
            Paint paint = new Paint();
            this.f92620d = paint;
            paint.setColor(-7829368);
            this.f92620d.setStrokeWidth(1.0f);
            Paint paint2 = this.f92620d;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            this.f92620d.setAlpha(90);
            Paint paint3 = new Paint();
            this.f92622f = paint3;
            paint3.setColor(-16777216);
            this.f92622f.setStrokeWidth(1.0f);
            this.f92622f.setStyle(style);
            Paint paint4 = new Paint(1);
            this.f92623g = paint4;
            paint4.setStyle(style);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo87906a(float f10, float f11, boolean z10) {
        float f12;
        double d10;
        C18454j c18454j = this.f92689a;
        if (c18454j != null && c18454j.m89570k() > 10.0f && !this.f92689a.m89582w()) {
            C18448d c18448dM89506d = this.f92619c.m89506d(this.f92689a.m89567h(), this.f92689a.m89569j());
            C18448d c18448dM89506d2 = this.f92619c.m89506d(this.f92689a.m89567h(), this.f92689a.m89565f());
            if (z10) {
                f12 = (float) c18448dM89506d.f94075d;
                d10 = c18448dM89506d2.f94075d;
            } else {
                f12 = (float) c18448dM89506d2.f94075d;
                d10 = c18448dM89506d.f94075d;
            }
            float f13 = (float) d10;
            C18448d.m89488c(c18448dM89506d);
            C18448d.m89488c(c18448dM89506d2);
            f10 = f12;
            f11 = f13;
        }
        mo87907b(f10, f11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: b */
    public void mo87907b(float f10, float f11) {
        float f12 = f10;
        int iM76775r = this.f92618b.m76775r();
        double dAbs = Math.abs(f11 - f12);
        if (iM76775r == 0 || dAbs <= 0.0d || Double.isInfinite(dAbs)) {
            AbstractC14806a abstractC14806a = this.f92618b;
            abstractC14806a.f80599l = new float[0];
            abstractC14806a.f80600m = new float[0];
            abstractC14806a.f80601n = 0;
            return;
        }
        double dM89540y = AbstractC18453i.m89540y(dAbs / ((double) iM76775r));
        if (this.f92618b.m76755C() && dM89540y < this.f92618b.m76771n()) {
            dM89540y = this.f92618b.m76771n();
        }
        double dM89540y2 = AbstractC18453i.m89540y(Math.pow(10.0d, (int) Math.log10(dM89540y)));
        if (((int) (dM89540y / dM89540y2)) > 5) {
            dM89540y = Math.floor(dM89540y2 * 10.0d);
        }
        ?? M76779v = this.f92618b.m76779v();
        if (this.f92618b.m76754B()) {
            dM89540y = ((float) dAbs) / (iM76775r - 1);
            AbstractC14806a abstractC14806a2 = this.f92618b;
            abstractC14806a2.f80601n = iM76775r;
            if (abstractC14806a2.f80599l.length < iM76775r) {
                abstractC14806a2.f80599l = new float[iM76775r];
            }
            for (int i10 = 0; i10 < iM76775r; i10++) {
                this.f92618b.f80599l[i10] = f12;
                f12 = (float) (((double) f12) + dM89540y);
            }
        } else {
            double dCeil = dM89540y == 0.0d ? 0.0d : Math.ceil(((double) f12) / dM89540y) * dM89540y;
            if (this.f92618b.m76779v()) {
                dCeil -= dM89540y;
            }
            double dM89538w = dM89540y == 0.0d ? 0.0d : AbstractC18453i.m89538w(Math.floor(((double) f11) / dM89540y) * dM89540y);
            if (dM89540y != 0.0d) {
                double d10 = dCeil;
                M76779v = M76779v;
                while (d10 <= dM89538w) {
                    d10 += dM89540y;
                    M76779v++;
                }
            }
            iM76775r = M76779v;
            AbstractC14806a abstractC14806a3 = this.f92618b;
            abstractC14806a3.f80601n = iM76775r;
            if (abstractC14806a3.f80599l.length < iM76775r) {
                abstractC14806a3.f80599l = new float[iM76775r];
            }
            for (int i11 = 0; i11 < iM76775r; i11++) {
                if (dCeil == 0.0d) {
                    dCeil = 0.0d;
                }
                this.f92618b.f80599l[i11] = (float) dCeil;
                dCeil += dM89540y;
            }
        }
        AbstractC14806a abstractC14806a4 = this.f92618b;
        if (dM89540y < 1.0d) {
            abstractC14806a4.f80602o = (int) Math.ceil(-Math.log10(dM89540y));
        } else {
            abstractC14806a4.f80602o = 0;
        }
        if (this.f92618b.m76779v()) {
            AbstractC14806a abstractC14806a5 = this.f92618b;
            if (abstractC14806a5.f80600m.length < iM76775r) {
                abstractC14806a5.f80600m = new float[iM76775r];
            }
            float f13 = ((float) dM89540y) / 2.0f;
            for (int i12 = 0; i12 < iM76775r; i12++) {
                AbstractC14806a abstractC14806a6 = this.f92618b;
                abstractC14806a6.f80600m[i12] = abstractC14806a6.f80599l[i12] + f13;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public Paint m87908c() {
        return this.f92621e;
    }
}
