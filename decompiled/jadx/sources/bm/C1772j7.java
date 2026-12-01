package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.j7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1772j7 extends AbstractC1758i7 {

    /* JADX INFO: renamed from: L */
    public static final AbstractC0901o.i f8208L = null;

    /* JADX INFO: renamed from: M */
    public static final SparseIntArray f8209M;

    /* JADX INFO: renamed from: K */
    public long f8210K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8209M = sparseIntArray;
        sparseIntArray.put(R.id.home_sport_icon, 1);
        sparseIntArray.put(R.id.sport_history_tv, 2);
        sparseIntArray.put(R.id.big_sport_icon, 3);
        sparseIntArray.put(R.id.sport_type_tv, 4);
        sparseIntArray.put(R.id.sport_time_tv, 5);
        sparseIntArray.put(R.id.sport_distance_tv, 6);
        sparseIntArray.put(R.id.km_unit_tv, 7);
        sparseIntArray.put(R.id.sport_speed_tv, 8);
        sparseIntArray.put(R.id.sport_duration_tv, 9);
    }

    public C1772j7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[3], (ImageView) objArr[1], (TextView) objArr[7], (CardView) objArr[0], (TextView) objArr[6], (TextView) objArr[9], (TextView) objArr[2], (TextView) objArr[8], (TextView) objArr[5], (TextView) objArr[4]);
        this.f8210K = -1L;
        this.f8146D.setTag(null);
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
            this.f8210K = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8210K != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8210K = 1L;
        }
        m4545E();
    }

    public C1772j7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 10, f8208L, f8209M));
    }
}
