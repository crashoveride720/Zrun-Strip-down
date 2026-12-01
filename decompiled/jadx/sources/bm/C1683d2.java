package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.github.mikephil.charting.charts.LineChart;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;

/* JADX INFO: renamed from: bm.d2 */
/* JADX INFO: loaded from: classes5.dex */
public class C1683d2 extends AbstractC1669c2 {

    /* JADX INFO: renamed from: N */
    public static final AbstractC0901o.i f7656N;

    /* JADX INFO: renamed from: O */
    public static final SparseIntArray f7657O;

    /* JADX INFO: renamed from: L */
    public final ConstraintLayout f7658L;

    /* JADX INFO: renamed from: M */
    public long f7659M;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(12);
        f7656N = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7657O = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 2);
        sparseIntArray.put(R.id.met_value_layout, 3);
        sparseIntArray.put(R.id.met_time_tv, 4);
        sparseIntArray.put(R.id.met_value_tv, 5);
        sparseIntArray.put(R.id.chart_rl, 6);
        sparseIntArray.put(R.id.chart_detail_met, 7);
        sparseIntArray.put(R.id.data_details_entrance, 8);
        sparseIntArray.put(R.id.data_time_tv, 9);
        sparseIntArray.put(R.id.met_level_layout, 10);
        sparseIntArray.put(R.id.met_info_layout, 11);
    }

    public C1683d2(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LineChart) objArr[7], (RelativeLayout) objArr[6], (RelativeLayout) objArr[8], (TextView) objArr[9], (DatePickerView) objArr[2], (LinearLayout) objArr[11], (LinearLayout) objArr[10], (TextView) objArr[4], (LinearLayout) objArr[3], (TextView) objArr[5], (AbstractC1939w3) objArr[1]);
        this.f7659M = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7658L = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7569K);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8371O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7659M |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8371O((AbstractC1939w3) obj, i11);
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
            this.f7659M = 0L;
        }
        AbstractC0901o.m4534m(this.f7569K);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7659M != 0) {
                    return true;
                }
                return this.f7569K.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7659M = 2L;
        }
        this.f7569K.mo4560w();
        m4545E();
    }

    public C1683d2(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 12, f7656N, f7657O));
    }
}
