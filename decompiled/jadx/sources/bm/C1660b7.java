package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import cm.C2252e0;
import com.zijun.zrun.R;
import p770z1.C20936a;
import p789zl.C21316s0;

/* JADX INFO: renamed from: bm.b7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1660b7 extends AbstractC1646a7 {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f7514H = null;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f7515I;

    /* JADX INFO: renamed from: G */
    public long f7516G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7515I = sparseIntArray;
        sparseIntArray.put(R.id.date_tv, 4);
    }

    public C1660b7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[4], (ImageView) objArr[1], (CardView) objArr[0]);
        this.f7516G = -1L;
        this.f7453A.setTag(null);
        this.f7454B.setTag(null);
        this.f7456D.setTag(null);
        this.f7457E.setTag(null);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8357O((C2252e0) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (3 != i10) {
            return false;
        }
        m8358P((C2252e0) obj);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m8357O(C2252e0 c2252e0, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7516G |= 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    public void m8358P(C2252e0 c2252e0) {
        m4552M(0, c2252e0);
        this.f7458F = c2252e0;
        synchronized (this) {
            this.f7516G |= 1;
        }
        notifyPropertyChanged(3);
        super.m4545E();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        String strM9399b;
        int iM9398a;
        synchronized (this) {
            j10 = this.f7516G;
            this.f7516G = 0L;
        }
        C2252e0 c2252e0 = this.f7458F;
        long j11 = j10 & 3;
        if (j11 == 0 || c2252e0 == null) {
            strM9399b = null;
            iM9398a = 0;
        } else {
            strM9399b = c2252e0.m9399b();
            iM9398a = c2252e0.m9398a();
        }
        if (j11 != 0) {
            C20936a.m98117b(this.f7453A, strM9399b);
            C21316s0.m99332f(this.f7454B, c2252e0);
            this.f7456D.setImageResource(iM9398a);
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7516G != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7516G = 2L;
        }
        m4545E();
    }

    public C1660b7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f7514H, f7515I));
    }
}
