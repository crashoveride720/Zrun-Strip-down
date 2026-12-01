package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import cn.C2427o0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.x4 */
/* JADX INFO: loaded from: classes5.dex */
public class C1953x4 extends AbstractC1940w4 {

    /* JADX INFO: renamed from: J */
    public static final AbstractC0901o.i f9038J = null;

    /* JADX INFO: renamed from: K */
    public static final SparseIntArray f9039K;

    /* JADX INFO: renamed from: H */
    public final ConstraintLayout f9040H;

    /* JADX INFO: renamed from: I */
    public long f9041I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9039K = sparseIntArray;
        sparseIntArray.put(R.id.tab_rv, 1);
        sparseIntArray.put(R.id.exit_icon, 2);
        sparseIntArray.put(R.id.connect_ll, 3);
        sparseIntArray.put(R.id.connectionIcon, 4);
        sparseIntArray.put(R.id.connectTv, 5);
        sparseIntArray.put(R.id.viewPager, 6);
    }

    public C1953x4(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (LinearLayout) objArr[3], (TextView) objArr[5], (ImageView) objArr[4], (AppCompatImageView) objArr[2], (RecyclerView) objArr[1], (ViewPager2) objArr[6]);
        this.f9041I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9040H = constraintLayout;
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
        if (6 != i10) {
            return false;
        }
        mo8520O((C2427o0) obj);
        return true;
    }

    @Override // bm.AbstractC1940w4
    /* JADX INFO: renamed from: O */
    public void mo8520O(C2427o0 c2427o0) {
        this.f8969G = c2427o0;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f9041I = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9041I != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9041I = 2L;
        }
        m4545E();
    }

    public C1953x4(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f9038J, f9039K));
    }
}
