package bm;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.j5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1770j5 extends AbstractC1756i5 {

    /* JADX INFO: renamed from: D */
    public static final AbstractC0901o.i f8201D = null;

    /* JADX INFO: renamed from: E */
    public static final SparseIntArray f8202E;

    /* JADX INFO: renamed from: B */
    public final ConstraintLayout f8203B;

    /* JADX INFO: renamed from: C */
    public long f8204C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8202E = sparseIntArray;
        sparseIntArray.put(R.id.f69571rv, 1);
    }

    public C1770j5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (RecyclerView) objArr[1]);
        this.f8204C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8203B = constraintLayout;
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
            this.f8204C = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8204C != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8204C = 1L;
        }
        m4545E();
    }

    public C1770j5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 2, f8201D, f8202E));
    }
}
