package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.p2 */
/* JADX INFO: loaded from: classes5.dex */
public class C1847p2 extends AbstractC1834o2 {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f8558H;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f8559I;

    /* JADX INFO: renamed from: F */
    public final ConstraintLayout f8560F;

    /* JADX INFO: renamed from: G */
    public long f8561G;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(6);
        f8558H = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8559I = sparseIntArray;
        sparseIntArray.put(R.id.iv_offline_download, 2);
        sparseIntArray.put(R.id.state, 3);
        sparseIntArray.put(R.id.f69571rv, 4);
        sparseIntArray.put(R.id.start_record_btn, 5);
    }

    public C1847p2(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ImageView) objArr[2], (RecyclerView) objArr[4], (TextView) objArr[5], (StateLayout) objArr[3], (AbstractC1939w3) objArr[1]);
        this.f8561G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8560F = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8501E);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8472O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8561G |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8472O((AbstractC1939w3) obj, i11);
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
            this.f8561G = 0L;
        }
        AbstractC0901o.m4534m(this.f8501E);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8561G != 0) {
                    return true;
                }
                return this.f8501E.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8561G = 2L;
        }
        this.f8501E.mo4560w();
        m4545E();
    }

    public C1847p2(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f8558H, f8559I));
    }
}
