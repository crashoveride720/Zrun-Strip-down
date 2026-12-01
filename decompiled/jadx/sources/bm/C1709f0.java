package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.BloodPressureView;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.f0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1709f0 extends AbstractC1695e0 {

    /* JADX INFO: renamed from: M */
    public static final AbstractC0901o.i f7841M;

    /* JADX INFO: renamed from: N */
    public static final SparseIntArray f7842N;

    /* JADX INFO: renamed from: K */
    public final ConstraintLayout f7843K;

    /* JADX INFO: renamed from: L */
    public long f7844L;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(11);
        f7841M = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7842N = sparseIntArray;
        sparseIntArray.put(R.id.chart_ll, 2);
        sparseIntArray.put(R.id.bloodPressureView, 3);
        sparseIntArray.put(R.id.high_pressure_tv, 4);
        sparseIntArray.put(R.id.low_pressure_tv, 5);
        sparseIntArray.put(R.id.data_tip_tv, 6);
        sparseIntArray.put(R.id.data_details_entrance, 7);
        sparseIntArray.put(R.id.data_time_tv, 8);
        sparseIntArray.put(R.id.content_ll, 9);
        sparseIntArray.put(R.id.measure_bt, 10);
    }

    public C1709f0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (BloodPressureView) objArr[3], (LinearLayout) objArr[2], (LinearLayout) objArr[9], (RelativeLayout) objArr[7], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (ThemeButton) objArr[10], (AbstractC1939w3) objArr[1]);
        this.f7844L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7843K = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7722J);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8387O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7844L |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8387O((AbstractC1939w3) obj, i11);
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
            this.f7844L = 0L;
        }
        AbstractC0901o.m4534m(this.f7722J);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7844L != 0) {
                    return true;
                }
                return this.f7722J.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7844L = 2L;
        }
        this.f7722J.mo4560w();
        m4545E();
    }

    public C1709f0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 11, f7841M, f7842N));
    }
}
