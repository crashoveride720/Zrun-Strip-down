package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import cm.C2258g0;
import com.zijun.zrun.R;
import p789zl.C21316s0;

/* JADX INFO: renamed from: bm.l7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1800l7 extends AbstractC1786k7 {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8338G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8339H;

    /* JADX INFO: renamed from: F */
    public long f8340F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8339H = sparseIntArray;
        sparseIntArray.put(R.id.home_sport_icon, 2);
        sparseIntArray.put(R.id.data_name_tv, 3);
    }

    public C1800l7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[3], (TextView) objArr[1], (ImageView) objArr[2], (CardView) objArr[0]);
        this.f8340F = -1L;
        this.f8281B.setTag(null);
        this.f8283D.setTag(null);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8440R((C2258g0) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (3 != i10) {
            return false;
        }
        mo8424Q((C2258g0) obj);
        return true;
    }

    @Override // bm.AbstractC1786k7
    /* JADX INFO: renamed from: Q */
    public void mo8424Q(C2258g0 c2258g0) {
        m4552M(0, c2258g0);
        this.f8284E = c2258g0;
        synchronized (this) {
            this.f8340F |= 1;
        }
        notifyPropertyChanged(3);
        super.m4545E();
    }

    /* JADX INFO: renamed from: R */
    public final boolean m8440R(C2258g0 c2258g0, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8340F |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        synchronized (this) {
            j10 = this.f8340F;
            this.f8340F = 0L;
        }
        C2258g0 c2258g0 = this.f8284E;
        long j11 = j10 & 3;
        int iM9439a = (j11 == 0 || c2258g0 == null) ? 0 : c2258g0.m9439a();
        if (j11 != 0) {
            C21316s0.m99327a(this.f8281B, Integer.valueOf(iM9439a));
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8340F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8340F = 2L;
        }
        m4545E();
    }

    public C1800l7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f8338G, f8339H));
    }
}
