package p697w7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.C2547j;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: w7.a */
/* JADX INFO: loaded from: classes.dex */
public class C19677a<T> {

    /* JADX INFO: renamed from: a */
    public final C2547j f98312a;

    /* JADX INFO: renamed from: b */
    public final T f98313b;

    /* JADX INFO: renamed from: c */
    public T f98314c;

    /* JADX INFO: renamed from: d */
    public final Interpolator f98315d;

    /* JADX INFO: renamed from: e */
    public final Interpolator f98316e;

    /* JADX INFO: renamed from: f */
    public final Interpolator f98317f;

    /* JADX INFO: renamed from: g */
    public final float f98318g;

    /* JADX INFO: renamed from: h */
    public Float f98319h;

    /* JADX INFO: renamed from: i */
    public float f98320i;

    /* JADX INFO: renamed from: j */
    public float f98321j;

    /* JADX INFO: renamed from: k */
    public int f98322k;

    /* JADX INFO: renamed from: l */
    public int f98323l;

    /* JADX INFO: renamed from: m */
    public float f98324m;

    /* JADX INFO: renamed from: n */
    public float f98325n;

    /* JADX INFO: renamed from: o */
    public PointF f98326o;

    /* JADX INFO: renamed from: p */
    public PointF f98327p;

    public C19677a(T t10) {
        this.f98320i = -3987645.8f;
        this.f98321j = -3987645.8f;
        this.f98322k = 784923401;
        this.f98323l = 784923401;
        this.f98324m = Float.MIN_VALUE;
        this.f98325n = Float.MIN_VALUE;
        this.f98326o = null;
        this.f98327p = null;
        this.f98312a = null;
        this.f98313b = t10;
        this.f98314c = t10;
        this.f98315d = null;
        this.f98316e = null;
        this.f98317f = null;
        this.f98318g = Float.MIN_VALUE;
        this.f98319h = Float.valueOf(Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public boolean m94135a(float f10) {
        return f10 >= m94140f() && f10 < m94137c();
    }

    /* JADX INFO: renamed from: b */
    public C19677a<T> m94136b(T t10, T t11) {
        return new C19677a<>(t10, t11);
    }

    /* JADX INFO: renamed from: c */
    public float m94137c() {
        if (this.f98312a == null) {
            return 1.0f;
        }
        if (this.f98325n == Float.MIN_VALUE) {
            if (this.f98319h == null) {
                this.f98325n = 1.0f;
            } else {
                float fM94140f = m94140f();
                this.f98325n = (float) (((double) fM94140f) + (((double) (this.f98319h.floatValue() - this.f98318g)) / ((double) this.f98312a.m10837e())));
            }
        }
        return this.f98325n;
    }

    /* JADX INFO: renamed from: d */
    public float m94138d() {
        if (this.f98321j == -3987645.8f) {
            this.f98321j = ((Float) this.f98314c).floatValue();
        }
        return this.f98321j;
    }

    /* JADX INFO: renamed from: e */
    public int m94139e() {
        if (this.f98323l == 784923401) {
            this.f98323l = ((Integer) this.f98314c).intValue();
        }
        return this.f98323l;
    }

    /* JADX INFO: renamed from: f */
    public float m94140f() {
        C2547j c2547j = this.f98312a;
        if (c2547j == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (this.f98324m == Float.MIN_VALUE) {
            this.f98324m = (this.f98318g - c2547j.m10848p()) / this.f98312a.m10837e();
        }
        return this.f98324m;
    }

    /* JADX INFO: renamed from: g */
    public float m94141g() {
        if (this.f98320i == -3987645.8f) {
            this.f98320i = ((Float) this.f98313b).floatValue();
        }
        return this.f98320i;
    }

    /* JADX INFO: renamed from: h */
    public int m94142h() {
        if (this.f98322k == 784923401) {
            this.f98322k = ((Integer) this.f98313b).intValue();
        }
        return this.f98322k;
    }

    /* JADX INFO: renamed from: i */
    public boolean m94143i() {
        return this.f98315d == null && this.f98316e == null && this.f98317f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f98313b + ", endValue=" + this.f98314c + ", startFrame=" + this.f98318g + ", endFrame=" + this.f98319h + ", interpolator=" + this.f98315d + '}';
    }

    public C19677a(C2547j c2547j, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.f98320i = -3987645.8f;
        this.f98321j = -3987645.8f;
        this.f98322k = 784923401;
        this.f98323l = 784923401;
        this.f98324m = Float.MIN_VALUE;
        this.f98325n = Float.MIN_VALUE;
        this.f98326o = null;
        this.f98327p = null;
        this.f98312a = c2547j;
        this.f98313b = t10;
        this.f98314c = t11;
        this.f98315d = null;
        this.f98316e = interpolator;
        this.f98317f = interpolator2;
        this.f98318g = f10;
        this.f98319h = f11;
    }

    public C19677a(C2547j c2547j, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f98320i = -3987645.8f;
        this.f98321j = -3987645.8f;
        this.f98322k = 784923401;
        this.f98323l = 784923401;
        this.f98324m = Float.MIN_VALUE;
        this.f98325n = Float.MIN_VALUE;
        this.f98326o = null;
        this.f98327p = null;
        this.f98312a = c2547j;
        this.f98313b = t10;
        this.f98314c = t11;
        this.f98315d = interpolator;
        this.f98316e = interpolator2;
        this.f98317f = interpolator3;
        this.f98318g = f10;
        this.f98319h = f11;
    }

    public C19677a(C2547j c2547j, T t10, T t11, Interpolator interpolator, float f10, Float f11) {
        this.f98320i = -3987645.8f;
        this.f98321j = -3987645.8f;
        this.f98322k = 784923401;
        this.f98323l = 784923401;
        this.f98324m = Float.MIN_VALUE;
        this.f98325n = Float.MIN_VALUE;
        this.f98326o = null;
        this.f98327p = null;
        this.f98312a = c2547j;
        this.f98313b = t10;
        this.f98314c = t11;
        this.f98315d = interpolator;
        this.f98316e = null;
        this.f98317f = null;
        this.f98318g = f10;
        this.f98319h = f11;
    }

    public C19677a(T t10, T t11) {
        this.f98320i = -3987645.8f;
        this.f98321j = -3987645.8f;
        this.f98322k = 784923401;
        this.f98323l = 784923401;
        this.f98324m = Float.MIN_VALUE;
        this.f98325n = Float.MIN_VALUE;
        this.f98326o = null;
        this.f98327p = null;
        this.f98312a = null;
        this.f98313b = t10;
        this.f98314c = t11;
        this.f98315d = null;
        this.f98316e = null;
        this.f98317f = null;
        this.f98318g = Float.MIN_VALUE;
        this.f98319h = Float.valueOf(Float.MAX_VALUE);
    }
}
