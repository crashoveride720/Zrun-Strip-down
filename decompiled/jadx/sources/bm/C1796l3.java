package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.l3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1796l3 extends AbstractC1782k3 {

    /* JADX INFO: renamed from: M */
    public static final AbstractC0901o.i f8322M;

    /* JADX INFO: renamed from: N */
    public static final SparseIntArray f8323N;

    /* JADX INFO: renamed from: K */
    public final ConstraintLayout f8324K;

    /* JADX INFO: renamed from: L */
    public long f8325L;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(11);
        f8322M = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8323N = sparseIntArray;
        sparseIntArray.put(R.id.card_month, 2);
        sparseIntArray.put(R.id.ll_pick_month, 3);
        sparseIntArray.put(R.id.tv_year_month, 4);
        sparseIntArray.put(R.id.tv_sport_count, 5);
        sparseIntArray.put(R.id.tv_total_distance, 6);
        sparseIntArray.put(R.id.tv_total_duration, 7);
        sparseIntArray.put(R.id.tv_total_calories, 8);
        sparseIntArray.put(R.id.rv_records, 9);
        sparseIntArray.put(R.id.tv_empty, 10);
    }

    public C1796l3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (CardView) objArr[2], (LinearLayout) objArr[3], (RecyclerView) objArr[9], (AbstractC1939w3) objArr[1], (TextView) objArr[10], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[4]);
        this.f8325L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8324K = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8257D);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8438O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8325L |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8438O((AbstractC1939w3) obj, i11);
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
            this.f8325L = 0L;
        }
        AbstractC0901o.m4534m(this.f8257D);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8325L != 0) {
                    return true;
                }
                return this.f8257D.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8325L = 2L;
        }
        this.f8257D.mo4560w();
        m4545E();
    }

    public C1796l3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 11, f8322M, f8323N));
    }
}
