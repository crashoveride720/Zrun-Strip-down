package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.j6 */
/* JADX INFO: loaded from: classes5.dex */
public class C1771j6 extends AbstractC1757i6 {

    /* JADX INFO: renamed from: T */
    public static final AbstractC0901o.i f8205T = null;

    /* JADX INFO: renamed from: U */
    public static final SparseIntArray f8206U;

    /* JADX INFO: renamed from: S */
    public long f8207S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8206U = sparseIntArray;
        sparseIntArray.put(R.id.fl_home_map, 1);
        sparseIntArray.put(R.id.ll_sport_header, 2);
        sparseIntArray.put(R.id.tv_tab_run, 3);
        sparseIntArray.put(R.id.tv_tab_walk, 4);
        sparseIntArray.put(R.id.tv_tab_ride, 5);
        sparseIntArray.put(R.id.tv_tab_climb, 6);
        sparseIntArray.put(R.id.btn_track, 7);
        sparseIntArray.put(R.id.ll_sport_stat, 8);
        sparseIntArray.put(R.id.tv_last_distance, 9);
        sparseIntArray.put(R.id.tv_month_total, 10);
        sparseIntArray.put(R.id.ll_mode_toggle, 11);
        sparseIntArray.put(R.id.tv_mode_outdoor, 12);
        sparseIntArray.put(R.id.tv_mode_indoor, 13);
        sparseIntArray.put(R.id.ll_sport_bottom, 14);
        sparseIntArray.put(R.id.btn_records, 15);
        sparseIntArray.put(R.id.btn_start, 16);
        sparseIntArray.put(R.id.btn_setting, 17);
    }

    public C1771j6(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[15], (ImageView) objArr[17], (TextView) objArr[16], (LinearLayout) objArr[7], (ConstraintLayout) objArr[0], (FrameLayout) objArr[1], (LinearLayout) objArr[11], (LinearLayout) objArr[14], (LinearLayout) objArr[2], (LinearLayout) objArr[8], (TextView) objArr[9], (TextView) objArr[13], (TextView) objArr[12], (TextView) objArr[10], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[4]);
        this.f8207S = -1L;
        this.f8129E.setTag(null);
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
            this.f8207S = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8207S != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8207S = 1L;
        }
        m4545E();
    }

    public C1771j6(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 18, f8205T, f8206U));
    }
}
