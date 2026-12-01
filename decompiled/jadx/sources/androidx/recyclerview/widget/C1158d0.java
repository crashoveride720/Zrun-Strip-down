package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C1158d0 {

    /* JADX INFO: renamed from: a */
    public final b f5251a;

    /* JADX INFO: renamed from: b */
    public a f5252b = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f5253a = 0;

        /* JADX INFO: renamed from: b */
        public int f5254b;

        /* JADX INFO: renamed from: c */
        public int f5255c;

        /* JADX INFO: renamed from: d */
        public int f5256d;

        /* JADX INFO: renamed from: e */
        public int f5257e;

        /* JADX INFO: renamed from: a */
        public void m6190a(int i10) {
            this.f5253a = i10 | this.f5253a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m6191b() {
            int i10 = this.f5253a;
            if ((i10 & 7) != 0 && (i10 & m6192c(this.f5256d, this.f5254b)) == 0) {
                return false;
            }
            int i11 = this.f5253a;
            if ((i11 & 112) != 0 && (i11 & (m6192c(this.f5256d, this.f5255c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f5253a;
            if ((i12 & 1792) != 0 && (i12 & (m6192c(this.f5257e, this.f5254b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f5253a;
            return (i13 & 28672) == 0 || (i13 & (m6192c(this.f5257e, this.f5255c) << 12)) != 0;
        }

        /* JADX INFO: renamed from: c */
        public int m6192c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        /* JADX INFO: renamed from: d */
        public void m6193d() {
            this.f5253a = 0;
        }

        /* JADX INFO: renamed from: e */
        public void m6194e(int i10, int i11, int i12, int i13) {
            this.f5254b = i10;
            this.f5255c = i11;
            this.f5256d = i12;
            this.f5257e = i13;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        View mo5940a(int i10);

        /* JADX INFO: renamed from: b */
        int mo5941b(View view);

        /* JADX INFO: renamed from: c */
        int mo5942c();

        /* JADX INFO: renamed from: d */
        int mo5943d();

        /* JADX INFO: renamed from: e */
        int mo5944e(View view);
    }

    public C1158d0(b bVar) {
        this.f5251a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public View m6188a(int i10, int i11, int i12, int i13) {
        int iMo5942c = this.f5251a.mo5942c();
        int iMo5943d = this.f5251a.mo5943d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewMo5940a = this.f5251a.mo5940a(i10);
            this.f5252b.m6194e(iMo5942c, iMo5943d, this.f5251a.mo5941b(viewMo5940a), this.f5251a.mo5944e(viewMo5940a));
            if (i12 != 0) {
                this.f5252b.m6193d();
                this.f5252b.m6190a(i12);
                if (this.f5252b.m6191b()) {
                    return viewMo5940a;
                }
            }
            if (i13 != 0) {
                this.f5252b.m6193d();
                this.f5252b.m6190a(i13);
                if (this.f5252b.m6191b()) {
                    view = viewMo5940a;
                }
            }
            i10 += i14;
        }
        return view;
    }

    /* JADX INFO: renamed from: b */
    public boolean m6189b(View view, int i10) {
        this.f5252b.m6194e(this.f5251a.mo5942c(), this.f5251a.mo5943d(), this.f5251a.mo5941b(view), this.f5251a.mo5944e(view));
        if (i10 == 0) {
            return false;
        }
        this.f5252b.m6193d();
        this.f5252b.m6190a(i10);
        return this.f5252b.m6191b();
    }
}
