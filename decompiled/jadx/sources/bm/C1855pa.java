package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.mcxtzhang.swipemenulib.SwipeMenuLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.pa */
/* JADX INFO: loaded from: classes5.dex */
public class C1855pa extends AbstractC1842oa {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8588G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8589H;

    /* JADX INFO: renamed from: F */
    public long f8590F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8589H = sparseIntArray;
        sparseIntArray.put(R.id.content_layout, 1);
        sparseIntArray.put(R.id.single_title, 2);
        sparseIntArray.put(R.id.status_tv, 3);
        sparseIntArray.put(R.id.delete_tv, 4);
    }

    public C1855pa(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ConstraintLayout) objArr[1], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[3], (SwipeMenuLayout) objArr[0]);
        this.f8590F = -1L;
        this.f8542E.setTag(null);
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
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f8590F = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8590F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8590F = 1L;
        }
        m4545E();
    }

    public C1855pa(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f8588G, f8589H));
    }
}
