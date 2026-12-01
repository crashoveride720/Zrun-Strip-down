package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
import com.zijun.zrun.p266ui.view.HeartDayChart;

/* JADX INFO: renamed from: bm.h1 */
/* JADX INFO: loaded from: classes5.dex */
public class C1738h1 extends AbstractC1724g1 {

    /* JADX INFO: renamed from: P */
    public static final AbstractC0901o.i f8012P;

    /* JADX INFO: renamed from: Q */
    public static final SparseIntArray f8013Q;

    /* JADX INFO: renamed from: N */
    public final ConstraintLayout f8014N;

    /* JADX INFO: renamed from: O */
    public long f8015O;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(14);
        f8012P = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8013Q = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 2);
        sparseIntArray.put(R.id.heart_rate_chart, 3);
        sparseIntArray.put(R.id.summarize_ll, 4);
        sparseIntArray.put(R.id.latest_value_tv, 5);
        sparseIntArray.put(R.id.avg_value_tv, 6);
        sparseIntArray.put(R.id.max_value_tv, 7);
        sparseIntArray.put(R.id.min_value_tv, 8);
        sparseIntArray.put(R.id.image, 9);
        sparseIntArray.put(R.id.data_details_entrance, 10);
        sparseIntArray.put(R.id.data_time_tv, 11);
        sparseIntArray.put(R.id.content_ll, 12);
        sparseIntArray.put(R.id.measure_bt, 13);
    }

    public C1738h1(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[6], (RelativeLayout) objArr[12], (RelativeLayout) objArr[10], (TextView) objArr[11], (DatePickerView) objArr[2], (HeartDayChart) objArr[3], (ImageView) objArr[9], (TextView) objArr[5], (TextView) objArr[7], (Button) objArr[13], (TextView) objArr[8], (LinearLayout) objArr[4], (AbstractC1939w3) objArr[1]);
        this.f8015O = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8014N = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7911M);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8402O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8015O |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8402O((AbstractC1939w3) obj, i11);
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
            this.f8015O = 0L;
        }
        AbstractC0901o.m4534m(this.f7911M);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8015O != 0) {
                    return true;
                }
                return this.f7911M.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8015O = 2L;
        }
        this.f7911M.mo4560w();
        m4545E();
    }

    public C1738h1(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 14, f8012P, f8013Q));
    }
}
