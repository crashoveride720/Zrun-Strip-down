package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.n */
/* JADX INFO: loaded from: classes5.dex */
public class C1818n extends AbstractC1805m {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f8431H;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f8432I;

    /* JADX INFO: renamed from: F */
    public final ConstraintLayout f8433F;

    /* JADX INFO: renamed from: G */
    public long f8434G;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(6);
        f8431H = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8432I = sparseIntArray;
        sparseIntArray.put(R.id.history_tv, 2);
        sparseIntArray.put(R.id.history_rv, 3);
        sparseIntArray.put(R.id.tip_ll, 4);
        sparseIntArray.put(R.id.f69571rv, 5);
    }

    public C1818n(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (RecyclerView) objArr[3], (TextView) objArr[2], (RecyclerView) objArr[5], (LinearLayout) objArr[4], (AbstractC1939w3) objArr[1]);
        this.f8434G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8433F = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8358E);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8453O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8434G |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8453O((AbstractC1939w3) obj, i11);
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
            this.f8434G = 0L;
        }
        AbstractC0901o.m4534m(this.f8358E);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8434G != 0) {
                    return true;
                }
                return this.f8358E.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8434G = 2L;
        }
        this.f8358E.mo4560w();
        m4545E();
    }

    public C1818n(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f8431H, f8432I));
    }
}
