package p447l1;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: renamed from: l1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C15613h {

    /* JADX INFO: renamed from: e */
    public static final C15613h f83543e = new C15613h(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f83544a;

    /* JADX INFO: renamed from: b */
    public final int f83545b;

    /* JADX INFO: renamed from: c */
    public final int f83546c;

    /* JADX INFO: renamed from: d */
    public final int f83547d;

    /* JADX INFO: renamed from: l1.h$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Insets m80140a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    public C15613h(int i10, int i11, int i12, int i13) {
        this.f83544a = i10;
        this.f83545b = i11;
        this.f83546c = i12;
        this.f83547d = i13;
    }

    /* JADX INFO: renamed from: a */
    public static C15613h m80135a(C15613h c15613h, C15613h c15613h2) {
        return m80136b(Math.max(c15613h.f83544a, c15613h2.f83544a), Math.max(c15613h.f83545b, c15613h2.f83545b), Math.max(c15613h.f83546c, c15613h2.f83546c), Math.max(c15613h.f83547d, c15613h2.f83547d));
    }

    /* JADX INFO: renamed from: b */
    public static C15613h m80136b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f83543e : new C15613h(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: c */
    public static C15613h m80137c(Rect rect) {
        return m80136b(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: d */
    public static C15613h m80138d(Insets insets) {
        return m80136b(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: e */
    public Insets m80139e() {
        return a.m80140a(this.f83544a, this.f83545b, this.f83546c, this.f83547d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C15613h.class != obj.getClass()) {
            return false;
        }
        C15613h c15613h = (C15613h) obj;
        return this.f83547d == c15613h.f83547d && this.f83544a == c15613h.f83544a && this.f83546c == c15613h.f83546c && this.f83545b == c15613h.f83545b;
    }

    public int hashCode() {
        return (((((this.f83544a * 31) + this.f83545b) * 31) + this.f83546c) * 31) + this.f83547d;
    }

    public String toString() {
        return "Insets{left=" + this.f83544a + ", top=" + this.f83545b + ", right=" + this.f83546c + ", bottom=" + this.f83547d + '}';
    }
}
