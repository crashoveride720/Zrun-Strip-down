package bm;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.p */
/* JADX INFO: loaded from: classes5.dex */
public class C1844p extends AbstractC1831o {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8546G;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8547H;

    /* JADX INFO: renamed from: E */
    public final ConstraintLayout f8548E;

    /* JADX INFO: renamed from: F */
    public long f8549F;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(5);
        f8546G = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8547H = sparseIntArray;
        sparseIntArray.put(R.id.state, 2);
        sparseIntArray.put(R.id.f69571rv, 3);
        sparseIntArray.put(R.id.add_alarm_clock, 4);
    }

    public C1844p(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ThemeButton) objArr[4], (RecyclerView) objArr[3], (StateLayout) objArr[2], (AbstractC1939w3) objArr[1]);
        this.f8549F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8548E = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8483D);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8469O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8549F |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8469O((AbstractC1939w3) obj, i11);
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
            this.f8549F = 0L;
        }
        AbstractC0901o.m4534m(this.f8483D);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8549F != 0) {
                    return true;
                }
                return this.f8483D.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8549F = 2L;
        }
        this.f8483D.mo4560w();
        m4545E();
    }

    public C1844p(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f8546G, f8547H));
    }
}
