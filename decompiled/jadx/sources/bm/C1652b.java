package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RangeProgressBar;

/* JADX INFO: renamed from: bm.b */
/* JADX INFO: loaded from: classes5.dex */
public class C1652b extends AbstractC1638a {

    /* JADX INFO: renamed from: L */
    public static final AbstractC0901o.i f7482L;

    /* JADX INFO: renamed from: M */
    public static final SparseIntArray f7483M;

    /* JADX INFO: renamed from: J */
    public final ConstraintLayout f7484J;

    /* JADX INFO: renamed from: K */
    public long f7485K;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(10);
        f7482L = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7483M = sparseIntArray;
        sparseIntArray.put(R.id.chart_ll, 2);
        sparseIntArray.put(R.id.data_value_tv, 3);
        sparseIntArray.put(R.id.data_tip_tv, 4);
        sparseIntArray.put(R.id.rang_progress_bar, 5);
        sparseIntArray.put(R.id.data_details_entrance, 6);
        sparseIntArray.put(R.id.data_time_tv, 7);
        sparseIntArray.put(R.id.content_ll, 8);
        sparseIntArray.put(R.id.measure_bt, 9);
    }

    public C1652b(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LinearLayout) objArr[2], (LinearLayout) objArr[8], (RelativeLayout) objArr[6], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[3], (Button) objArr[9], (RangeProgressBar) objArr[5], (AbstractC1939w3) objArr[1]);
        this.f7485K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7484J = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7363I);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8350O((AbstractC1939w3) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        return true;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m8350O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7485K |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f7485K = 0L;
        }
        AbstractC0901o.m4534m(this.f7363I);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7485K != 0) {
                    return true;
                }
                return this.f7363I.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7485K = 2L;
        }
        this.f7363I.mo4560w();
        m4545E();
    }

    public C1652b(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 10, f7482L, f7483M));
    }
}
