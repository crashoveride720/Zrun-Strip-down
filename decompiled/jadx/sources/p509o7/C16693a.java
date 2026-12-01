package p509o7;

import android.annotation.SuppressLint;
import android.graphics.PointF;

/* JADX INFO: renamed from: o7.a */
/* JADX INFO: loaded from: classes.dex */
public class C16693a {

    /* JADX INFO: renamed from: a */
    public final PointF f86639a;

    /* JADX INFO: renamed from: b */
    public final PointF f86640b;

    /* JADX INFO: renamed from: c */
    public final PointF f86641c;

    public C16693a() {
        this.f86639a = new PointF();
        this.f86640b = new PointF();
        this.f86641c = new PointF();
    }

    /* JADX INFO: renamed from: a */
    public PointF m83544a() {
        return this.f86639a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m83545b() {
        return this.f86640b;
    }

    /* JADX INFO: renamed from: c */
    public PointF m83546c() {
        return this.f86641c;
    }

    /* JADX INFO: renamed from: d */
    public void m83547d(float f10, float f11) {
        this.f86639a.set(f10, f11);
    }

    /* JADX INFO: renamed from: e */
    public void m83548e(float f10, float f11) {
        this.f86640b.set(f10, f11);
    }

    /* JADX INFO: renamed from: f */
    public void m83549f(float f10, float f11) {
        this.f86641c.set(f10, f11);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f86641c.x), Float.valueOf(this.f86641c.y), Float.valueOf(this.f86639a.x), Float.valueOf(this.f86639a.y), Float.valueOf(this.f86640b.x), Float.valueOf(this.f86640b.y));
    }

    public C16693a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f86639a = pointF;
        this.f86640b = pointF2;
        this.f86641c = pointF3;
    }
}
