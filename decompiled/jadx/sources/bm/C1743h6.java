package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
import com.zijun.zrun.p266ui.view.SleepPieChartView;
import com.zijun.zrun.p266ui.view.SleepWeekChart;

/* JADX INFO: renamed from: bm.h6 */
/* JADX INFO: loaded from: classes5.dex */
public class C1743h6 extends AbstractC1729g6 {

    /* JADX INFO: renamed from: T */
    public static final AbstractC0901o.i f8032T = null;

    /* JADX INFO: renamed from: U */
    public static final SparseIntArray f8033U;

    /* JADX INFO: renamed from: R */
    public final NestedScrollView f8034R;

    /* JADX INFO: renamed from: S */
    public long f8035S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8033U = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 2);
        sparseIntArray.put(R.id.sleep_week_chart, 3);
        sparseIntArray.put(R.id.data_details_ll, 4);
        sparseIntArray.put(R.id.sleep_scale_chart, 5);
        sparseIntArray.put(R.id.deep_sleep_duration, 6);
        sparseIntArray.put(R.id.light_sleep_duration, 7);
        sparseIntArray.put(R.id.awake_duration, 8);
        sparseIntArray.put(R.id.total_sleep_duration, 9);
        sparseIntArray.put(R.id.total_sleep_status, 10);
        sparseIntArray.put(R.id.deep_sleep_percentage, 11);
        sparseIntArray.put(R.id.deep_sleep_status, 12);
        sparseIntArray.put(R.id.light_sleep_percentage, 13);
        sparseIntArray.put(R.id.light_sleep_status, 14);
        sparseIntArray.put(R.id.awake_percentage, 15);
        sparseIntArray.put(R.id.awake_status, 16);
        sparseIntArray.put(R.id.content_ll, 17);
    }

    public C1743h6(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[8], (TextView) objArr[15], (TextView) objArr[16], (LinearLayout) objArr[17], (LinearLayout) objArr[4], (DatePickerView) objArr[2], (TextView) objArr[6], (TextView) objArr[11], (TextView) objArr[12], (RelativeLayout) objArr[1], (TextView) objArr[7], (TextView) objArr[13], (TextView) objArr[14], (SleepPieChartView) objArr[5], (SleepWeekChart) objArr[3], (TextView) objArr[9], (TextView) objArr[10]);
        this.f8035S = -1L;
        this.f7970J.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f8034R = nestedScrollView;
        nestedScrollView.setTag(null);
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
            this.f8035S = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8035S != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8035S = 1L;
        }
        m4545E();
    }

    public C1743h6(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 18, f8032T, f8033U));
    }
}
