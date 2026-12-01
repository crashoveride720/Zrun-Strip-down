package p602rb;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import gb.C13929a;
import p479mb.C15943c;
import p494nb.InterfaceC16447c;
import p513ob.InterfaceC16736d;
import sb.AbstractC18453i;
import sb.C18454j;

/* JADX INFO: renamed from: rb.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18033d extends AbstractC18041l {

    /* JADX INFO: renamed from: b */
    public C13929a f92635b;

    /* JADX INFO: renamed from: c */
    public Paint f92636c;

    /* JADX INFO: renamed from: d */
    public Paint f92637d;

    /* JADX INFO: renamed from: e */
    public Paint f92638e;

    /* JADX INFO: renamed from: f */
    public Paint f92639f;

    public AbstractC18033d(C13929a c13929a, C18454j c18454j) {
        super(c18454j);
        this.f92635b = c13929a;
        Paint paint = new Paint(1);
        this.f92636c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f92638e = new Paint(4);
        Paint paint2 = new Paint(1);
        this.f92639f = paint2;
        paint2.setColor(Color.rgb(63, 63, 63));
        this.f92639f.setTextAlign(Paint.Align.CENTER);
        this.f92639f.setTextSize(AbstractC18453i.m89520e(9.0f));
        Paint paint3 = new Paint(1);
        this.f92637d = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f92637d.setStrokeWidth(2.0f);
        this.f92637d.setColor(Color.rgb(255, 187, 115));
    }

    /* JADX INFO: renamed from: a */
    public void m87921a(InterfaceC16736d interfaceC16736d) {
        this.f92639f.setTypeface(interfaceC16736d.mo79060w());
        this.f92639f.setTextSize(interfaceC16736d.mo79052b0());
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo87909b(Canvas canvas);

    /* JADX INFO: renamed from: c */
    public abstract void mo87910c(Canvas canvas);

    /* JADX INFO: renamed from: d */
    public abstract void mo87911d(Canvas canvas, C15943c[] c15943cArr);

    /* JADX INFO: renamed from: e */
    public abstract void mo87912e(Canvas canvas);

    /* JADX INFO: renamed from: f */
    public abstract void mo87913f();

    /* JADX INFO: renamed from: g */
    public boolean mo87922g(InterfaceC16447c interfaceC16447c) {
        return ((float) interfaceC16447c.getData().m79073i()) < ((float) interfaceC16447c.getMaxVisibleCount()) * this.f92689a.m89576q();
    }
}
