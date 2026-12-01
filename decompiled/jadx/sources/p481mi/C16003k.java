package p481mi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* JADX INFO: renamed from: mi.k */
/* JADX INFO: loaded from: classes2.dex */
public class C16003k extends View {

    /* JADX INFO: renamed from: a */
    public int f84720a;

    /* JADX INFO: renamed from: b */
    public int f84721b;

    /* JADX INFO: renamed from: c */
    public int f84722c;

    /* JADX INFO: renamed from: d */
    public float f84723d;

    /* JADX INFO: renamed from: e */
    public Paint f84724e;

    /* JADX INFO: renamed from: f */
    public Path f84725f;

    public C16003k(Context context, int i10) {
        this(context);
        this.f84720a = i10;
        int i11 = i10 / 2;
        this.f84721b = i11;
        this.f84722c = i11;
        this.f84723d = i10 / 15.0f;
        Paint paint = new Paint();
        this.f84724e = paint;
        paint.setAntiAlias(true);
        this.f84724e.setColor(-1);
        this.f84724e.setStyle(Paint.Style.STROKE);
        this.f84724e.setStrokeWidth(this.f84723d);
        this.f84725f = new Path();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f84725f;
        float f10 = this.f84723d;
        path.moveTo(f10, f10 / 2.0f);
        this.f84725f.lineTo(this.f84721b, this.f84722c - (this.f84723d / 2.0f));
        Path path2 = this.f84725f;
        float f11 = this.f84720a;
        float f12 = this.f84723d;
        path2.lineTo(f11 - f12, f12 / 2.0f);
        canvas.drawPath(this.f84725f, this.f84724e);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12 = this.f84720a;
        setMeasuredDimension(i12, i12 / 2);
    }

    public C16003k(Context context) {
        super(context);
    }
}
