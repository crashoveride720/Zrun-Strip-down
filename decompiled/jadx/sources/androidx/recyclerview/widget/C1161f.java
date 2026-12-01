package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.p055ar.C2968b0;
import com.baidu.p055ar.npc.C3389a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f */
/* JADX INFO: loaded from: classes.dex */
public class C1161f {

    /* JADX INFO: renamed from: a */
    public final b f5269a;

    /* JADX INFO: renamed from: b */
    public final a f5270b = new a();

    /* JADX INFO: renamed from: c */
    public final List<View> f5271c = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f5272a = 0;

        /* JADX INFO: renamed from: b */
        public a f5273b;

        /* JADX INFO: renamed from: a */
        public void m6236a(int i10) {
            if (i10 < 64) {
                this.f5272a &= ~(1 << i10);
                return;
            }
            a aVar = this.f5273b;
            if (aVar != null) {
                aVar.m6236a(i10 - 64);
            }
        }

        /* JADX INFO: renamed from: b */
        public int m6237b(int i10) {
            a aVar = this.f5273b;
            if (aVar != null) {
                return i10 < 64 ? Long.bitCount(this.f5272a & ((1 << i10) - 1)) : aVar.m6237b(i10 - 64) + Long.bitCount(this.f5272a);
            }
            long j10 = this.f5272a;
            return i10 >= 64 ? Long.bitCount(j10) : Long.bitCount(((1 << i10) - 1) & j10);
        }

        /* JADX INFO: renamed from: c */
        public final void m6238c() {
            if (this.f5273b == null) {
                this.f5273b = new a();
            }
        }

        /* JADX INFO: renamed from: d */
        public boolean m6239d(int i10) {
            if (i10 < 64) {
                return (this.f5272a & (1 << i10)) != 0;
            }
            m6238c();
            return this.f5273b.m6239d(i10 - 64);
        }

        /* JADX INFO: renamed from: e */
        public void m6240e(int i10, boolean z10) {
            if (i10 >= 64) {
                m6238c();
                this.f5273b.m6240e(i10 - 64, z10);
                return;
            }
            long j10 = this.f5272a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f5272a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                m6243h(i10);
            } else {
                m6236a(i10);
            }
            if (z11 || this.f5273b != null) {
                m6238c();
                this.f5273b.m6240e(0, z11);
            }
        }

        /* JADX INFO: renamed from: f */
        public boolean m6241f(int i10) {
            if (i10 >= 64) {
                m6238c();
                return this.f5273b.m6241f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f5272a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f5272a = j12;
            long j13 = j10 - 1;
            this.f5272a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f5273b;
            if (aVar != null) {
                if (aVar.m6239d(0)) {
                    m6243h(63);
                }
                this.f5273b.m6241f(0);
            }
            return z10;
        }

        /* JADX INFO: renamed from: g */
        public void m6242g() {
            this.f5272a = 0L;
            a aVar = this.f5273b;
            if (aVar != null) {
                aVar.m6242g();
            }
        }

        /* JADX INFO: renamed from: h */
        public void m6243h(int i10) {
            if (i10 < 64) {
                this.f5272a |= 1 << i10;
            } else {
                m6238c();
                this.f5273b.m6243h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f5273b == null) {
                return Long.toBinaryString(this.f5272a);
            }
            return this.f5273b.toString() + "xx" + Long.toBinaryString(this.f5272a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        View mo5884a(int i10);

        /* JADX INFO: renamed from: b */
        void mo5885b(View view);

        /* JADX INFO: renamed from: c */
        int mo5886c();

        /* JADX INFO: renamed from: d */
        RecyclerView.AbstractC1122d0 mo5887d(View view);

        /* JADX INFO: renamed from: e */
        void mo5888e(int i10);

        /* JADX INFO: renamed from: f */
        void mo5889f(View view, int i10);

        /* JADX INFO: renamed from: g */
        void mo5890g();

        /* JADX INFO: renamed from: h */
        int mo5891h(View view);

        /* JADX INFO: renamed from: i */
        void mo5892i(View view);

        /* JADX INFO: renamed from: j */
        void mo5893j(int i10);

        /* JADX INFO: renamed from: k */
        void mo5894k(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    public C1161f(b bVar) {
        this.f5269a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m6216a(View view, int i10, boolean z10) {
        int iMo5886c = i10 < 0 ? this.f5269a.mo5886c() : m6223h(i10);
        this.f5270b.m6240e(iMo5886c, z10);
        if (z10) {
            m6227l(view);
        }
        this.f5269a.mo5889f(view, iMo5886c);
    }

    /* JADX INFO: renamed from: b */
    public void m6217b(View view, boolean z10) {
        m6216a(view, -1, z10);
    }

    /* JADX INFO: renamed from: c */
    public void m6218c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iMo5886c = i10 < 0 ? this.f5269a.mo5886c() : m6223h(i10);
        this.f5270b.m6240e(iMo5886c, z10);
        if (z10) {
            m6227l(view);
        }
        this.f5269a.mo5894k(view, iMo5886c, layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public void m6219d(int i10) {
        int iM6223h = m6223h(i10);
        this.f5270b.m6241f(iM6223h);
        this.f5269a.mo5888e(iM6223h);
    }

    /* JADX INFO: renamed from: e */
    public View m6220e(int i10) {
        int size = this.f5271c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f5271c.get(i11);
            RecyclerView.AbstractC1122d0 abstractC1122d0Mo5887d = this.f5269a.mo5887d(view);
            if (abstractC1122d0Mo5887d.getLayoutPosition() == i10 && !abstractC1122d0Mo5887d.isInvalid() && !abstractC1122d0Mo5887d.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public View m6221f(int i10) {
        return this.f5269a.mo5884a(m6223h(i10));
    }

    /* JADX INFO: renamed from: g */
    public int m6222g() {
        return this.f5269a.mo5886c() - this.f5271c.size();
    }

    /* JADX INFO: renamed from: h */
    public final int m6223h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iMo5886c = this.f5269a.mo5886c();
        int i11 = i10;
        while (i11 < iMo5886c) {
            int iM6237b = i10 - (i11 - this.f5270b.m6237b(i11));
            if (iM6237b == 0) {
                while (this.f5270b.m6239d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iM6237b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public View m6224i(int i10) {
        return this.f5269a.mo5884a(i10);
    }

    /* JADX INFO: renamed from: j */
    public int m6225j() {
        return this.f5269a.mo5886c();
    }

    /* JADX INFO: renamed from: k */
    public void m6226k(View view) {
        int iMo5891h = this.f5269a.mo5891h(view);
        if (iMo5891h < 0) {
            C2968b0.m13077a("view is not a child, cannot hide ", view);
        } else {
            this.f5270b.m6243h(iMo5891h);
            m6227l(view);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6227l(View view) {
        this.f5271c.add(view);
        this.f5269a.mo5885b(view);
    }

    /* JADX INFO: renamed from: m */
    public int m6228m(View view) {
        int iMo5891h = this.f5269a.mo5891h(view);
        if (iMo5891h == -1 || this.f5270b.m6239d(iMo5891h)) {
            return -1;
        }
        return iMo5891h - this.f5270b.m6237b(iMo5891h);
    }

    /* JADX INFO: renamed from: n */
    public boolean m6229n(View view) {
        return this.f5271c.contains(view);
    }

    /* JADX INFO: renamed from: o */
    public void m6230o() {
        this.f5270b.m6242g();
        int size = this.f5271c.size();
        while (true) {
            size--;
            b bVar = this.f5269a;
            if (size < 0) {
                bVar.mo5890g();
                return;
            } else {
                bVar.mo5892i(this.f5271c.get(size));
                this.f5271c.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void m6231p(View view) {
        int iMo5891h = this.f5269a.mo5891h(view);
        if (iMo5891h < 0) {
            return;
        }
        if (this.f5270b.m6241f(iMo5891h)) {
            m6235t(view);
        }
        this.f5269a.mo5893j(iMo5891h);
    }

    /* JADX INFO: renamed from: q */
    public void m6232q(int i10) {
        int iM6223h = m6223h(i10);
        View viewMo5884a = this.f5269a.mo5884a(iM6223h);
        if (viewMo5884a == null) {
            return;
        }
        if (this.f5270b.m6241f(iM6223h)) {
            m6235t(viewMo5884a);
        }
        this.f5269a.mo5893j(iM6223h);
    }

    /* JADX INFO: renamed from: r */
    public boolean m6233r(View view) {
        int iMo5891h = this.f5269a.mo5891h(view);
        if (iMo5891h == -1) {
            m6235t(view);
            return true;
        }
        if (!this.f5270b.m6239d(iMo5891h)) {
            return false;
        }
        this.f5270b.m6241f(iMo5891h);
        m6235t(view);
        this.f5269a.mo5893j(iMo5891h);
        return true;
    }

    /* JADX INFO: renamed from: s */
    public void m6234s(View view) {
        int iMo5891h = this.f5269a.mo5891h(view);
        if (iMo5891h < 0) {
            C2968b0.m13077a("view is not a child, cannot hide ", view);
        } else if (!this.f5270b.m6239d(iMo5891h)) {
            C3389a.m14818a("trying to unhide a view that was not hidden", view);
        } else {
            this.f5270b.m6236a(iMo5891h);
            m6235t(view);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m6235t(View view) {
        if (!this.f5271c.remove(view)) {
            return false;
        }
        this.f5269a.mo5892i(view);
        return true;
    }

    public String toString() {
        return this.f5270b.toString() + ", hidden list:" + this.f5271c.size();
    }
}
