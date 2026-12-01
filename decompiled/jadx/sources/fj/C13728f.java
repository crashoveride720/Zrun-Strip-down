package fj;

import android.graphics.PointF;
import java.io.Serializable;

/* JADX INFO: renamed from: fj.f */
/* JADX INFO: loaded from: classes2.dex */
public class C13728f implements Serializable {

    /* JADX INFO: renamed from: a */
    public float f76581a;

    /* JADX INFO: renamed from: b */
    public float f76582b;

    /* JADX INFO: renamed from: c */
    public float f76583c;

    /* JADX INFO: renamed from: d */
    public int f76584d;

    public C13728f(float f10, PointF pointF, int i10) {
        this.f76581a = f10;
        this.f76582b = pointF.x;
        this.f76583c = pointF.y;
        this.f76584d = i10;
    }

    /* JADX INFO: renamed from: a */
    public PointF m73123a() {
        return new PointF(this.f76582b, this.f76583c);
    }

    /* JADX INFO: renamed from: b */
    public int m73124b() {
        return this.f76584d;
    }

    /* JADX INFO: renamed from: c */
    public float m73125c() {
        return this.f76581a;
    }
}
