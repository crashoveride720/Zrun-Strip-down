package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.r6 */
/* JADX INFO: loaded from: classes5.dex */
public class C1877r6 extends AbstractC1864q6 {

    /* JADX INFO: renamed from: D */
    public static final AbstractC0901o.i f8679D = null;

    /* JADX INFO: renamed from: E */
    public static final SparseIntArray f8680E;

    /* JADX INFO: renamed from: B */
    public final ConstraintLayout f8681B;

    /* JADX INFO: renamed from: C */
    public long f8682C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8680E = sparseIntArray;
        sparseIntArray.put(R.id.target_step_tv, 1);
    }

    public C1877r6(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[1]);
        this.f8682C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8681B = constraintLayout;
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
            this.f8682C = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8682C != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8682C = 1L;
        }
        m4545E();
    }

    public C1877r6(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 2, f8679D, f8680E));
    }
}
