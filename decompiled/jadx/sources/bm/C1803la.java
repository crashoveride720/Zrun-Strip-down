package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import nl.C16509h;
import p770z1.C20936a;

/* JADX INFO: renamed from: bm.la */
/* JADX INFO: loaded from: classes5.dex */
public class C1803la extends AbstractC1789ka {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8348G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8349H = null;

    /* JADX INFO: renamed from: F */
    public long f8350F;

    public C1803la(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[3], (ConstraintLayout) objArr[0], (ImageView) objArr[2], (TextView) objArr[1]);
        this.f8350F = -1L;
        this.f8291A.setTag(null);
        this.f8292B.setTag(null);
        this.f8293C.setTag(null);
        this.f8294D.setTag(null);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (4 != i10) {
            return false;
        }
        mo8432Q((C16509h) obj);
        return true;
    }

    @Override // bm.AbstractC1789ka
    /* JADX INFO: renamed from: Q */
    public void mo8432Q(C16509h c16509h) {
        this.f8295E = c16509h;
        synchronized (this) {
            this.f8350F |= 1;
        }
        notifyPropertyChanged(4);
        super.m4545E();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        synchronized (this) {
            j10 = this.f8350F;
            this.f8350F = 0L;
        }
        C16509h c16509h = this.f8295E;
        long j11 = j10 & 3;
        int i10 = 0;
        String strM82989i = null;
        if (j11 != 0) {
            strM82989i = c16509h != null ? c16509h.m82989i() : null;
            boolean z10 = (strM82989i != null ? strM82989i.length() : 0) >= 1;
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((j10 & 3) != 0) {
            this.f8291A.setVisibility(i10);
            this.f8293C.setVisibility(i10);
            C20936a.m98117b(this.f8294D, strM82989i);
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8350F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8350F = 2L;
        }
        m4545E();
    }

    public C1803la(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f8348G, f8349H));
    }
}
