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

/* JADX INFO: renamed from: bm.b0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1653b0 extends AbstractC1639a0 {

    /* JADX INFO: renamed from: c0 */
    public static final AbstractC0901o.i f7486c0;

    /* JADX INFO: renamed from: d0 */
    public static final SparseIntArray f7487d0;

    /* JADX INFO: renamed from: a0 */
    public final ConstraintLayout f7488a0;

    /* JADX INFO: renamed from: b0 */
    public long f7489b0;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(27);
        f7486c0 = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7487d0 = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 2);
        sparseIntArray.put(R.id.data_1_ll, 3);
        sparseIntArray.put(R.id.avg_1, 4);
        sparseIntArray.put(R.id.avg_2, 5);
        sparseIntArray.put(R.id.data_2_ll, 6);
        sparseIntArray.put(R.id.avg_3, 7);
        sparseIntArray.put(R.id.avg_4, 8);
        sparseIntArray.put(R.id.chart_rl, 9);
        sparseIntArray.put(R.id.chart_detail_blood_fat, 10);
        sparseIntArray.put(R.id.linearLayout2, 11);
        sparseIntArray.put(R.id.min_tv, 12);
        sparseIntArray.put(R.id.max_tv, 13);
        sparseIntArray.put(R.id.linearLayout4, 14);
        sparseIntArray.put(R.id.min_tv_1, 15);
        sparseIntArray.put(R.id.max_tv_1, 16);
        sparseIntArray.put(R.id.linearLayout5, 17);
        sparseIntArray.put(R.id.min_tv_2, 18);
        sparseIntArray.put(R.id.max_tv_2, 19);
        sparseIntArray.put(R.id.linearLayout6, 20);
        sparseIntArray.put(R.id.min_tv_3, 21);
        sparseIntArray.put(R.id.max_tv_3, 22);
        sparseIntArray.put(R.id.data_details_entrance, 23);
        sparseIntArray.put(R.id.data_time_tv, 24);
        sparseIntArray.put(R.id.content_ll, 25);
        sparseIntArray.put(R.id.reference_ll, 26);
    }

    public C1653b0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[7], (TextView) objArr[8], (LineChart) objArr[10], (RelativeLayout) objArr[9], (RelativeLayout) objArr[25], (LinearLayout) objArr[3], (LinearLayout) objArr[6], (RelativeLayout) objArr[23], (TextView) objArr[24], (DatePickerView) objArr[2], (LinearLayout) objArr[11], (LinearLayout) objArr[14], (LinearLayout) objArr[17], (LinearLayout) objArr[20], (TextView) objArr[13], (TextView) objArr[16], (TextView) objArr[19], (TextView) objArr[22], (TextView) objArr[12], (TextView) objArr[15], (TextView) objArr[18], (TextView) objArr[21], (RelativeLayout) objArr[26], (AbstractC1939w3) objArr[1]);
        this.f7489b0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7488a0 = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7389Z);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8351O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7489b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8351O((AbstractC1939w3) obj, i11);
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
            this.f7489b0 = 0L;
        }
        AbstractC0901o.m4534m(this.f7389Z);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7489b0 != 0) {
                    return true;
                }
                return this.f7389Z.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7489b0 = 2L;
        }
        this.f7389Z.mo4560w();
        m4545E();
    }

    public C1653b0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 27, f7486c0, f7487d0));
    }
}
