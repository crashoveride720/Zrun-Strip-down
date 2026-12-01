package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.mcxtzhang.swipemenulib.SwipeMenuLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.lb */
/* JADX INFO: loaded from: classes5.dex */
public class C1804lb extends AbstractC1790kb {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f8351H = null;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f8352I;

    /* JADX INFO: renamed from: G */
    public long f8353G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8352I = sparseIntArray;
        sparseIntArray.put(R.id.card_track, 1);
        sparseIntArray.put(R.id.tv_name, 2);
        sparseIntArray.put(R.id.tv_meta, 3);
        sparseIntArray.put(R.id.tv_time, 4);
        sparseIntArray.put(R.id.delete_tv, 5);
    }

    public C1804lb(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (CardView) objArr[1], (TextView) objArr[5], (SwipeMenuLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[4]);
        this.f8353G = -1L;
        this.f8298C.setTag(null);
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
            this.f8353G = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8353G != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8353G = 1L;
        }
        m4545E();
    }

    public C1804lb(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f8351H, f8352I));
    }
}
