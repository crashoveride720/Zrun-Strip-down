package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.github.mikephil.charting.charts.LineChart;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.j3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1768j3 extends AbstractC1754i3 {

    /* JADX INFO: renamed from: h0 */
    public static final AbstractC0901o.i f8193h0;

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f8194i0;

    /* JADX INFO: renamed from: f0 */
    public final ConstraintLayout f8195f0;

    /* JADX INFO: renamed from: g0 */
    public long f8196g0;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(32);
        f8193h0 = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8194i0 = sparseIntArray;
        sparseIntArray.put(R.id.ll_tabs, 2);
        sparseIntArray.put(R.id.tab_track, 3);
        sparseIntArray.put(R.id.tv_tab_track, 4);
        sparseIntArray.put(R.id.indicator_track, 5);
        sparseIntArray.put(R.id.tab_chart, 6);
        sparseIntArray.put(R.id.tv_tab_chart, 7);
        sparseIntArray.put(R.id.indicator_chart, 8);
        sparseIntArray.put(R.id.tab_detail, 9);
        sparseIntArray.put(R.id.tv_tab_detail, 10);
        sparseIntArray.put(R.id.indicator_detail, 11);
        sparseIntArray.put(R.id.page_track, 12);
        sparseIntArray.put(R.id.fl_map_container, 13);
        sparseIntArray.put(R.id.tv_no_track, 14);
        sparseIntArray.put(R.id.tv_distance, 15);
        sparseIntArray.put(R.id.tv_time, 16);
        sparseIntArray.put(R.id.tv_duration, 17);
        sparseIntArray.put(R.id.tv_pace, 18);
        sparseIntArray.put(R.id.tv_calories, 19);
        sparseIntArray.put(R.id.page_chart, 20);
        sparseIntArray.put(R.id.tv_avg_speed, 21);
        sparseIntArray.put(R.id.tv_max_speed, 22);
        sparseIntArray.put(R.id.chart_speed, 23);
        sparseIntArray.put(R.id.ll_km_speed, 24);
        sparseIntArray.put(R.id.tv_no_chart, 25);
        sparseIntArray.put(R.id.page_detail, 26);
        sparseIntArray.put(R.id.tv_detail_time, 27);
        sparseIntArray.put(R.id.tv_detail_distance, 28);
        sparseIntArray.put(R.id.tv_detail_duration, 29);
        sparseIntArray.put(R.id.tv_detail_pace, 30);
        sparseIntArray.put(R.id.tv_detail_calories, 31);
    }

    public C1768j3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LineChart) objArr[23], (FrameLayout) objArr[13], (View) objArr[8], (View) objArr[11], (View) objArr[5], (LinearLayout) objArr[24], (LinearLayout) objArr[2], (LinearLayout) objArr[20], (ScrollView) objArr[26], (LinearLayout) objArr[12], (LinearLayout) objArr[6], (LinearLayout) objArr[9], (LinearLayout) objArr[3], (AbstractC1939w3) objArr[1], (TextView) objArr[21], (TextView) objArr[19], (TextView) objArr[31], (TextView) objArr[28], (TextView) objArr[29], (TextView) objArr[30], (TextView) objArr[27], (TextView) objArr[15], (TextView) objArr[17], (TextView) objArr[22], (TextView) objArr[25], (TextView) objArr[14], (TextView) objArr[18], (TextView) objArr[7], (TextView) objArr[10], (TextView) objArr[4], (TextView) objArr[16]);
        this.f8196g0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8195f0 = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8104N);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8420O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8196g0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8420O((AbstractC1939w3) obj, i11);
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
            this.f8196g0 = 0L;
        }
        AbstractC0901o.m4534m(this.f8104N);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8196g0 != 0) {
                    return true;
                }
                return this.f8104N.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8196g0 = 2L;
        }
        this.f8104N.mo4560w();
        m4545E();
    }

    public C1768j3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 32, f8193h0, f8194i0));
    }
}
