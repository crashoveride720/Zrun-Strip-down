package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.z4 */
/* JADX INFO: loaded from: classes5.dex */
public class C1979z4 extends AbstractC1966y4 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f9147E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f9148F;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f9149C;

    /* JADX INFO: renamed from: D */
    public long f9150D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9148F = sparseIntArray;
        sparseIntArray.put(R.id.home_bar, 1);
        sparseIntArray.put(R.id.f69571rv, 2);
    }

    public C1979z4(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (RelativeLayout) objArr[1], (RecyclerView) objArr[2]);
        this.f9150D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9149C = constraintLayout;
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
            this.f9150D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9150D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9150D = 1L;
        }
        m4545E();
    }

    public C1979z4(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f9147E, f9148F));
    }
}
