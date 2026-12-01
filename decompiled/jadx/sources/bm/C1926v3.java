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
import com.github.mikephil.charting.charts.LineChart;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;

/* JADX INFO: renamed from: bm.v3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1926v3 extends AbstractC1913u3 {

    /* JADX INFO: renamed from: M */
    public static final AbstractC0901o.i f8894M;

    /* JADX INFO: renamed from: N */
    public static final SparseIntArray f8895N;

    /* JADX INFO: renamed from: K */
    public final ConstraintLayout f8896K;

    /* JADX INFO: renamed from: L */
    public long f8897L;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(11);
        f8894M = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8895N = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 2);
        sparseIntArray.put(R.id.chart_rl, 3);
        sparseIntArray.put(R.id.chart_detail_temp, 4);
        sparseIntArray.put(R.id.linearLayout2, 5);
        sparseIntArray.put(R.id.min_tv, 6);
        sparseIntArray.put(R.id.max_tv, 7);
        sparseIntArray.put(R.id.data_details_entrance, 8);
        sparseIntArray.put(R.id.data_time_tv, 9);
        sparseIntArray.put(R.id.measure_bt, 10);
    }

    public C1926v3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LineChart) objArr[4], (RelativeLayout) objArr[3], (RelativeLayout) objArr[8], (TextView) objArr[9], (DatePickerView) objArr[2], (LinearLayout) objArr[5], (TextView) objArr[7], (Button) objArr[10], (TextView) objArr[6], (AbstractC1939w3) objArr[1]);
        this.f8897L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8896K = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8854J);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8519O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8897L |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8519O((AbstractC1939w3) obj, i11);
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
            this.f8897L = 0L;
        }
        AbstractC0901o.m4534m(this.f8854J);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8897L != 0) {
                    return true;
                }
                return this.f8854J.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8897L = 2L;
        }
        this.f8854J.mo4560w();
        m4545E();
    }

    public C1926v3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 11, f8894M, f8895N));
    }
}
