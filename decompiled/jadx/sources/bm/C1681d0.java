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

/* JADX INFO: renamed from: bm.d0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1681d0 extends AbstractC1667c0 {

    /* JADX INFO: renamed from: N */
    public static final AbstractC0901o.i f7648N;

    /* JADX INFO: renamed from: O */
    public static final SparseIntArray f7649O;

    /* JADX INFO: renamed from: L */
    public final ConstraintLayout f7650L;

    /* JADX INFO: renamed from: M */
    public long f7651M;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(12);
        f7648N = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7649O = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 2);
        sparseIntArray.put(R.id.chart_rl, 3);
        sparseIntArray.put(R.id.chart_detail_blood_sugar, 4);
        sparseIntArray.put(R.id.linearLayout2, 5);
        sparseIntArray.put(R.id.min_tv, 6);
        sparseIntArray.put(R.id.max_tv, 7);
        sparseIntArray.put(R.id.data_details_entrance, 8);
        sparseIntArray.put(R.id.data_time_tv, 9);
        sparseIntArray.put(R.id.content_ll, 10);
        sparseIntArray.put(R.id.reference_ll, 11);
    }

    public C1681d0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LineChart) objArr[4], (RelativeLayout) objArr[3], (RelativeLayout) objArr[10], (RelativeLayout) objArr[8], (TextView) objArr[9], (DatePickerView) objArr[2], (LinearLayout) objArr[5], (TextView) objArr[7], (TextView) objArr[6], (RelativeLayout) objArr[11], (AbstractC1939w3) objArr[1]);
        this.f7651M = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7650L = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7550K);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8369O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7651M |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8369O((AbstractC1939w3) obj, i11);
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
            this.f7651M = 0L;
        }
        AbstractC0901o.m4534m(this.f7550K);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7651M != 0) {
                    return true;
                }
                return this.f7550K.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7651M = 2L;
        }
        this.f7550K.mo4560w();
        m4545E();
    }

    public C1681d0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 12, f7648N, f7649O));
    }
}
