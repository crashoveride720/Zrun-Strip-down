package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.t7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1904t7 extends AbstractC1891s7 {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f8793I = null;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f8794J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f8795G;

    /* JADX INFO: renamed from: H */
    public long f8796H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8794J = sparseIntArray;
        sparseIntArray.put(R.id.title_tv, 1);
        sparseIntArray.put(R.id.input_et, 2);
        sparseIntArray.put(R.id.view, 3);
        sparseIntArray.put(R.id.fail_ll, 4);
        sparseIntArray.put(R.id.cancel_btn, 5);
        sparseIntArray.put(R.id.sure_btn, 6);
    }

    public C1904t7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[5], (LinearLayout) objArr[4], (EditText) objArr[2], (TextView) objArr[6], (TextView) objArr[1], (View) objArr[3]);
        this.f8796H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8795G = constraintLayout;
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
            this.f8796H = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8796H != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8796H = 1L;
        }
        m4545E();
    }

    public C1904t7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f8793I, f8794J));
    }
}
