package p481mi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: renamed from: mi.l */
/* JADX INFO: loaded from: classes2.dex */
public class C16004l extends View {

    /* JADX INFO: renamed from: a */
    public int f84726a;

    /* JADX INFO: renamed from: b */
    public int f84727b;

    /* JADX INFO: renamed from: c */
    public float f84728c;

    /* JADX INFO: renamed from: d */
    public float f84729d;

    /* JADX INFO: renamed from: e */
    public float f84730e;

    /* JADX INFO: renamed from: f */
    public Paint f84731f;

    /* JADX INFO: renamed from: g */
    public Path f84732g;

    /* JADX INFO: renamed from: h */
    public float f84733h;

    /* JADX INFO: renamed from: i */
    public float f84734i;

    /* JADX INFO: renamed from: j */
    public RectF f84735j;

    public C16004l(Context context, int i10, int i11) {
        super(context);
        this.f84726a = i10;
        this.f84727b = i11;
        float f10 = i11;
        float f11 = f10 / 2.0f;
        this.f84730e = f11;
        this.f84728c = f11;
        this.f84729d = f11;
        this.f84731f = new Paint();
        this.f84732g = new Path();
        this.f84733h = f10 / 50.0f;
        this.f84734i = this.f84727b / 12.0f;
        float f12 = this.f84728c;
        float f13 = this.f84729d;
        float f14 = this.f84734i;
        this.f84735j = new RectF(f12, f13 - f14, (2.0f * f14) + f12, f13 + f14);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f84726a == 1) {
            this.f84731f.setAntiAlias(true);
            this.f84731f.setColor(-287515428);
            Paint paint = this.f84731f;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            canvas.drawCircle(this.f84728c, this.f84729d, this.f84730e, this.f84731f);
            this.f84731f.setColor(-16777216);
            this.f84731f.setStyle(Paint.Style.STROKE);
            this.f84731f.setStrokeWidth(this.f84733h);
            Path path = this.f84732g;
            float f10 = this.f84728c;
            float f11 = this.f84734i;
            path.moveTo(f10 - (f11 / 7.0f), this.f84729d + f11);
            Path path2 = this.f84732g;
            float f12 = this.f84728c;
            float f13 = this.f84734i;
            path2.lineTo(f12 + f13, this.f84729d + f13);
            this.f84732g.arcTo(this.f84735j, 90.0f, -180.0f);
            Path path3 = this.f84732g;
            float f14 = this.f84728c;
            float f15 = this.f84734i;
            path3.lineTo(f14 - f15, this.f84729d - f15);
            canvas.drawPath(this.f84732g, this.f84731f);
            this.f84731f.setStyle(style);
            this.f84732g.reset();
            Path path4 = this.f84732g;
            float f16 = this.f84728c;
            float f17 = this.f84734i;
            path4.moveTo(f16 - f17, (float) (((double) this.f84729d) - (((double) f17) * 1.5d)));
            Path path5 = this.f84732g;
            float f18 = this.f84728c;
            float f19 = this.f84734i;
            path5.lineTo(f18 - f19, (float) (((double) this.f84729d) - (((double) f19) / 2.3d)));
            Path path6 = this.f84732g;
            double d10 = this.f84728c;
            float f20 = this.f84734i;
            path6.lineTo((float) (d10 - (((double) f20) * 1.6d)), this.f84729d - f20);
            this.f84732g.close();
            canvas.drawPath(this.f84732g, this.f84731f);
        }
        if (this.f84726a == 2) {
            this.f84731f.setAntiAlias(true);
            this.f84731f.setColor(-1);
            this.f84731f.setStyle(Paint.Style.FILL);
            canvas.drawCircle(this.f84728c, this.f84729d, this.f84730e, this.f84731f);
            this.f84731f.setAntiAlias(true);
            this.f84731f.setStyle(Paint.Style.STROKE);
            this.f84731f.setColor(-16724992);
            this.f84731f.setStrokeWidth(this.f84733h);
            this.f84732g.moveTo(this.f84728c - (this.f84727b / 6.0f), this.f84729d);
            Path path7 = this.f84732g;
            float f21 = this.f84728c;
            int i10 = this.f84727b;
            path7.lineTo(f21 - (i10 / 21.2f), this.f84729d + (i10 / 7.7f));
            Path path8 = this.f84732g;
            float f22 = this.f84728c;
            int i11 = this.f84727b;
            path8.lineTo(f22 + (i11 / 4.0f), this.f84729d - (i11 / 8.5f));
            Path path9 = this.f84732g;
            float f23 = this.f84728c;
            int i12 = this.f84727b;
            path9.lineTo(f23 - (i12 / 21.2f), this.f84729d + (i12 / 9.4f));
            this.f84732g.close();
            canvas.drawPath(this.f84732g, this.f84731f);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = this.f84727b;
        setMeasuredDimension(i12, i12);
    }
}
