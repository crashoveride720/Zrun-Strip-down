package p602rb;

import android.graphics.Canvas;
import android.graphics.Path;
import gb.C13929a;
import p513ob.InterfaceC16739g;
import sb.C18454j;

/* JADX INFO: renamed from: rb.i */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18038i extends AbstractC18032c {

    /* JADX INFO: renamed from: h */
    public Path f92666h;

    public AbstractC18038i(C13929a c13929a, C18454j c18454j) {
        super(c13929a, c18454j);
        this.f92666h = new Path();
    }

    /* JADX INFO: renamed from: j */
    public void m87944j(Canvas canvas, float f10, float f11, InterfaceC16739g interfaceC16739g) {
        this.f92637d.setColor(interfaceC16739g.mo79041t0());
        this.f92637d.setStrokeWidth(interfaceC16739g.mo79128Y());
        this.f92637d.setPathEffect(interfaceC16739g.mo79129k0());
        if (interfaceC16739g.mo79125J()) {
            this.f92666h.reset();
            this.f92666h.moveTo(f10, this.f92689a.m89569j());
            this.f92666h.lineTo(f10, this.f92689a.m89565f());
            canvas.drawPath(this.f92666h, this.f92637d);
        }
        if (interfaceC16739g.mo79124B0()) {
            this.f92666h.reset();
            this.f92666h.moveTo(this.f92689a.m89567h(), f11);
            this.f92666h.lineTo(this.f92689a.m89568i(), f11);
            canvas.drawPath(this.f92666h, this.f92637d);
        }
    }
}
