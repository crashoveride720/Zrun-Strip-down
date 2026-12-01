package p269d;

import android.window.BackEvent;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: d.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12910b {

    /* JADX INFO: renamed from: e */
    public static final a f73152e = new a(null);

    /* JADX INFO: renamed from: a */
    public final float f73153a;

    /* JADX INFO: renamed from: b */
    public final float f73154b;

    /* JADX INFO: renamed from: c */
    public final float f73155c;

    /* JADX INFO: renamed from: d */
    public final int f73156d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C12910b(BackEvent backEvent) {
        backEvent.getClass();
        C12908a c12908a = C12908a.f73151a;
        this(c12908a.m69750c(backEvent), c12908a.m69751d(backEvent), c12908a.m69748a(backEvent), c12908a.m69749b(backEvent));
    }

    /* JADX INFO: renamed from: a */
    public final float m69753a() {
        return this.f73155c;
    }

    /* JADX INFO: renamed from: b */
    public final int m69754b() {
        return this.f73156d;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f73153a + ", touchY=" + this.f73154b + ", progress=" + this.f73155c + ", swipeEdge=" + this.f73156d + '}';
    }

    /* JADX INFO: renamed from: d.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C12910b(float f10, float f11, float f12, int i10) {
        this.f73153a = f10;
        this.f73154b = f11;
        this.f73155c = f12;
        this.f73156d = i10;
    }
}
