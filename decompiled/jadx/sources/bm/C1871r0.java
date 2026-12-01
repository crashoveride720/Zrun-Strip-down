package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.r0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1871r0 extends AbstractC1858q0 {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f8656I;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f8657J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f8658G;

    /* JADX INFO: renamed from: H */
    public long f8659H;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(7);
        f8656I = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8657J = sparseIntArray;
        sparseIntArray.put(R.id.state, 2);
        sparseIntArray.put(R.id.f69571rv, 3);
        sparseIntArray.put(R.id.sync_container, 4);
        sparseIntArray.put(R.id.sync_progress, 5);
        sparseIntArray.put(R.id.sync_text, 6);
    }

    public C1871r0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (RecyclerView) objArr[3], (StateLayout) objArr[2], (FrameLayout) objArr[4], (ProgressBar) objArr[5], (TextView) objArr[6], (AbstractC1939w3) objArr[1]);
        this.f8659H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8658G = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8609F);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8489O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8659H |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8489O((AbstractC1939w3) obj, i11);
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
            this.f8659H = 0L;
        }
        AbstractC0901o.m4534m(this.f8609F);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8659H != 0) {
                    return true;
                }
                return this.f8609F.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8659H = 2L;
        }
        this.f8609F.mo4560w();
        m4545E();
    }

    public C1871r0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f8656I, f8657J));
    }
}
