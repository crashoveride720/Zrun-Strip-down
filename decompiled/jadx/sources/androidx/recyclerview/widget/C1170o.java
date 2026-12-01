package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.o */
/* JADX INFO: loaded from: classes.dex */
public class C1170o {

    /* JADX INFO: renamed from: b */
    public int f5461b;

    /* JADX INFO: renamed from: c */
    public int f5462c;

    /* JADX INFO: renamed from: d */
    public int f5463d;

    /* JADX INFO: renamed from: e */
    public int f5464e;

    /* JADX INFO: renamed from: h */
    public boolean f5467h;

    /* JADX INFO: renamed from: i */
    public boolean f5468i;

    /* JADX INFO: renamed from: a */
    public boolean f5460a = true;

    /* JADX INFO: renamed from: f */
    public int f5465f = 0;

    /* JADX INFO: renamed from: g */
    public int f5466g = 0;

    /* JADX INFO: renamed from: a */
    public boolean m6355a(RecyclerView.C1116a0 c1116a0) {
        int i10 = this.f5462c;
        return i10 >= 0 && i10 < c1116a0.m5868b();
    }

    /* JADX INFO: renamed from: b */
    public View m6356b(RecyclerView.C1141w c1141w) {
        View viewM5996p = c1141w.m5996p(this.f5462c);
        this.f5462c += this.f5463d;
        return viewM5996p;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f5461b + ", mCurrentPosition=" + this.f5462c + ", mItemDirection=" + this.f5463d + ", mLayoutDirection=" + this.f5464e + ", mStartLine=" + this.f5465f + ", mEndLine=" + this.f5466g + '}';
    }
}
