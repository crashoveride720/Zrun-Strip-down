package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.xb */
/* JADX INFO: loaded from: classes5.dex */
public class C1960xb extends AbstractC1947wb {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f9063I = null;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f9064J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f9065G;

    /* JADX INFO: renamed from: H */
    public long f9066H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9064J = sparseIntArray;
        sparseIntArray.put(R.id.title_tv, 1);
        sparseIntArray.put(R.id.content_tv, 2);
        sparseIntArray.put(R.id.view, 3);
        sparseIntArray.put(R.id.fail_ll, 4);
        sparseIntArray.put(R.id.cancel_btn, 5);
        sparseIntArray.put(R.id.sure_btn, 6);
    }

    public C1960xb(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[5], (TextView) objArr[2], (LinearLayout) objArr[4], (TextView) objArr[6], (TextView) objArr[1], (View) objArr[3]);
        this.f9066H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9065G = constraintLayout;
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
            this.f9066H = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9066H != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9066H = 1L;
        }
        m4545E();
    }

    public C1960xb(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f9063I, f9064J));
    }
}
