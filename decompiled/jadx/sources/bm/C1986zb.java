package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.zb */
/* JADX INFO: loaded from: classes5.dex */
public class C1986zb extends AbstractC1973yb {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f9173G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f9174H;

    /* JADX INFO: renamed from: E */
    public final ConstraintLayout f9175E;

    /* JADX INFO: renamed from: F */
    public long f9176F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9174H = sparseIntArray;
        sparseIntArray.put(R.id.title_tv, 1);
        sparseIntArray.put(R.id.progress_tv, 2);
        sparseIntArray.put(R.id.progressBar, 3);
        sparseIntArray.put(R.id.tip_tv, 4);
    }

    public C1986zb(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ProgressBar) objArr[3], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[1]);
        this.f9176F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9175E = constraintLayout;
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
            this.f9176F = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9176F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9176F = 1L;
        }
        m4545E();
    }

    public C1986zb(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f9173G, f9174H));
    }
}
