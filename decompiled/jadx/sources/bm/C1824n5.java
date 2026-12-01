package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.n5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1824n5 extends AbstractC1811m5 {

    /* JADX INFO: renamed from: K */
    public static final AbstractC0901o.i f8455K = null;

    /* JADX INFO: renamed from: L */
    public static final SparseIntArray f8456L;

    /* JADX INFO: renamed from: I */
    public final ConstraintLayout f8457I;

    /* JADX INFO: renamed from: J */
    public long f8458J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8456L = sparseIntArray;
        sparseIntArray.put(R.id.frameLayout2, 1);
        sparseIntArray.put(R.id.home_bar, 2);
        sparseIntArray.put(R.id.home_logo, 3);
        sparseIntArray.put(R.id.remind_icon, 4);
        sparseIntArray.put(R.id.share_icon, 5);
        sparseIntArray.put(R.id.add_icon, 6);
        sparseIntArray.put(R.id.smart_refresh_layout, 7);
        sparseIntArray.put(R.id.f69571rv, 8);
    }

    public C1824n5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (AppCompatImageView) objArr[6], (FrameLayout) objArr[1], (RelativeLayout) objArr[2], (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[4], (RecyclerView) objArr[8], (AppCompatImageView) objArr[5], (SmartRefreshLayout) objArr[7]);
        this.f8458J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8457I = constraintLayout;
        constraintLayout.setTag(null);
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
            this.f8458J = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8458J != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8458J = 1L;
        }
        m4545E();
    }

    public C1824n5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 9, f8455K, f8456L));
    }
}
