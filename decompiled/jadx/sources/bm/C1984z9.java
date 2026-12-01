package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.z9 */
/* JADX INFO: loaded from: classes5.dex */
public class C1984z9 extends AbstractC1971y9 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f9166E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f9167F;

    /* JADX INFO: renamed from: D */
    public long f9168D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9167F = sparseIntArray;
        sparseIntArray.put(R.id.info_type_tv, 1);
        sparseIntArray.put(R.id.info_type_value_tv, 2);
    }

    public C1984z9(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ConstraintLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[2]);
        this.f9168D = -1L;
        this.f9118A.setTag(null);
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
            this.f9168D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9168D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9168D = 1L;
        }
        m4545E();
    }

    public C1984z9(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f9166E, f9167F));
    }
}
