package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
import com.zijun.zrun.p266ui.view.StepMonthChart;

/* JADX INFO: renamed from: bm.n6 */
/* JADX INFO: loaded from: classes5.dex */
public class C1825n6 extends AbstractC1812m6 {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f8459I = null;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f8460J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f8461G;

    /* JADX INFO: renamed from: H */
    public long f8462H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8460J = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 1);
        sparseIntArray.put(R.id.step_month_chart, 2);
        sparseIntArray.put(R.id.step_data_meter, 3);
        sparseIntArray.put(R.id.distance_tv, 4);
        sparseIntArray.put(R.id.time_tv, 5);
        sparseIntArray.put(R.id.kcal_tv, 6);
    }

    public C1825n6(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (DatePickerView) objArr[1], (TextView) objArr[4], (TextView) objArr[6], (LinearLayout) objArr[3], (StepMonthChart) objArr[2], (TextView) objArr[5]);
        this.f8462H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8461G = constraintLayout;
        constraintLayout.setTag(null);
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
            this.f8462H = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8462H != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8462H = 1L;
        }
        m4545E();
    }

    public C1825n6(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f8459I, f8460J));
    }
}
