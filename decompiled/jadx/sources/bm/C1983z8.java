package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.z8 */
/* JADX INFO: loaded from: classes5.dex */
public class C1983z8 extends AbstractC1970y8 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f9162E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f9163F;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f9164C;

    /* JADX INFO: renamed from: D */
    public long f9165D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9163F = sparseIntArray;
        sparseIntArray.put(R.id.data_value_tv, 1);
        sparseIntArray.put(R.id.data_time_tv, 2);
    }

    public C1983z8(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[2], (TextView) objArr[1]);
        this.f9165D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9164C = constraintLayout;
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
            this.f9165D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9165D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9165D = 1L;
        }
        m4545E();
    }

    public C1983z8(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f9162E, f9163F));
    }
}
