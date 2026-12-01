package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.mcxtzhang.swipemenulib.SwipeMenuLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.r8 */
/* JADX INFO: loaded from: classes5.dex */
public class C1879r8 extends AbstractC1866q8 {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f8686H = null;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f8687I;

    /* JADX INFO: renamed from: F */
    public final SwipeMenuLayout f8688F;

    /* JADX INFO: renamed from: G */
    public long f8689G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8687I = sparseIntArray;
        sparseIntArray.put(R.id.cl_layout, 1);
        sparseIntArray.put(R.id.contact_name_tv, 2);
        sparseIntArray.put(R.id.contact_phone_tv, 3);
        sparseIntArray.put(R.id.selected_iv, 4);
        sparseIntArray.put(R.id.delete_tv, 5);
    }

    public C1879r8(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ConstraintLayout) objArr[1], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[5], (ImageView) objArr[4]);
        this.f8689G = -1L;
        SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) objArr[0];
        this.f8688F = swipeMenuLayout;
        swipeMenuLayout.setTag(null);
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
            this.f8689G = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8689G != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8689G = 1L;
        }
        m4545E();
    }

    public C1879r8(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f8686H, f8687I));
    }
}
