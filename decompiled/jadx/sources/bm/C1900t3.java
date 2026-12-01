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

/* JADX INFO: renamed from: bm.t3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1900t3 extends AbstractC1887s3 {

    /* JADX INFO: renamed from: O */
    public static final AbstractC0901o.i f8777O;

    /* JADX INFO: renamed from: P */
    public static final SparseIntArray f8778P;

    /* JADX INFO: renamed from: M */
    public final ConstraintLayout f8779M;

    /* JADX INFO: renamed from: N */
    public long f8780N;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(13);
        f8777O = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8778P = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 2);
        sparseIntArray.put(R.id.stress_value_layout, 3);
        sparseIntArray.put(R.id.stress_time_tv, 4);
        sparseIntArray.put(R.id.stress_value_tv, 5);
        sparseIntArray.put(R.id.chart_rl, 6);
        sparseIntArray.put(R.id.chart_detail_stress, 7);
        sparseIntArray.put(R.id.data_details_entrance, 8);
        sparseIntArray.put(R.id.data_time_tv, 9);
        sparseIntArray.put(R.id.stress_level_layout, 10);
        sparseIntArray.put(R.id.stress_info_layout, 11);
        sparseIntArray.put(R.id.measure_bt, 12);
    }

    public C1900t3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LineChart) objArr[7], (RelativeLayout) objArr[6], (RelativeLayout) objArr[8], (TextView) objArr[9], (DatePickerView) objArr[2], (Button) objArr[12], (LinearLayout) objArr[11], (LinearLayout) objArr[10], (TextView) objArr[4], (LinearLayout) objArr[3], (TextView) objArr[5], (AbstractC1939w3) objArr[1]);
        this.f8780N = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8779M = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8725L);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8505O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8780N |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8505O((AbstractC1939w3) obj, i11);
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
            this.f8780N = 0L;
        }
        AbstractC0901o.m4534m(this.f8725L);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8780N != 0) {
                    return true;
                }
                return this.f8725L.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8780N = 2L;
        }
        this.f8725L.mo4560w();
        m4545E();
    }

    public C1900t3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 13, f8777O, f8778P));
    }
}
