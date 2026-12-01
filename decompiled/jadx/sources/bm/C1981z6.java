package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.z6 */
/* JADX INFO: loaded from: classes5.dex */
public class C1981z6 extends AbstractC1968y6 {

    /* JADX INFO: renamed from: M */
    public static final AbstractC0901o.i f9155M = null;

    /* JADX INFO: renamed from: N */
    public static final SparseIntArray f9156N;

    /* JADX INFO: renamed from: K */
    public final LinearLayout f9157K;

    /* JADX INFO: renamed from: L */
    public long f9158L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9156N = sparseIntArray;
        sparseIntArray.put(R.id.sleep_card, 1);
        sparseIntArray.put(R.id.data_type_iv, 2);
        sparseIntArray.put(R.id.data_type_name_tv, 3);
        sparseIntArray.put(R.id.data_tv, 4);
        sparseIntArray.put(R.id.chart_iv, 5);
        sparseIntArray.put(R.id.heart_card, 6);
        sparseIntArray.put(R.id.data_type_iv_2, 7);
        sparseIntArray.put(R.id.data_type_name_tv_2, 8);
        sparseIntArray.put(R.id.data_tv_2, 9);
        sparseIntArray.put(R.id.chart_iv_1, 10);
    }

    public C1981z6(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[5], (ImageView) objArr[10], (TextView) objArr[4], (TextView) objArr[9], (ImageView) objArr[2], (ImageView) objArr[7], (TextView) objArr[3], (TextView) objArr[8], (CardView) objArr[6], (CardView) objArr[1]);
        this.f9158L = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f9157K = linearLayout;
        linearLayout.setTag(null);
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
            this.f9158L = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9158L != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9158L = 1L;
        }
        m4545E();
    }

    public C1981z6(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 11, f9155M, f9156N));
    }
}
