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
import com.zijun.zrun.p266ui.view.CircleProgressView;

/* JADX INFO: renamed from: bm.f3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1712f3 extends AbstractC1698e3 {

    /* JADX INFO: renamed from: q0 */
    public static final AbstractC0901o.i f7853q0 = null;

    /* JADX INFO: renamed from: r0 */
    public static final SparseIntArray f7854r0;

    /* JADX INFO: renamed from: o0 */
    public final ConstraintLayout f7855o0;

    /* JADX INFO: renamed from: p0 */
    public long f7856p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7854r0 = sparseIntArray;
        sparseIntArray.put(R.id.ll_gps, 1);
        sparseIntArray.put(R.id.tv_gps, 2);
        sparseIntArray.put(R.id.v_gps_bar1, 3);
        sparseIntArray.put(R.id.v_gps_bar2, 4);
        sparseIntArray.put(R.id.v_gps_bar3, 5);
        sparseIntArray.put(R.id.tv_sport_type, 6);
        sparseIntArray.put(R.id.btn_setting, 7);
        sparseIntArray.put(R.id.ll_distance, 8);
        sparseIntArray.put(R.id.tv_distance, 9);
        sparseIntArray.put(R.id.ll_duration, 10);
        sparseIntArray.put(R.id.tv_duration, 11);
        sparseIntArray.put(R.id.ll_sub_data, 12);
        sparseIntArray.put(R.id.tv_pace, 13);
        sparseIntArray.put(R.id.tv_calories, 14);
        sparseIntArray.put(R.id.ll_controls, 15);
        sparseIntArray.put(R.id.btn_map, 16);
        sparseIntArray.put(R.id.btn_pause_resume, 17);
        sparseIntArray.put(R.id.fl_stop, 18);
        sparseIntArray.put(R.id.pb_stop, 19);
        sparseIntArray.put(R.id.btn_stop, 20);
        sparseIntArray.put(R.id.btn_lock, 21);
        sparseIntArray.put(R.id.ll_long_press_hint, 22);
        sparseIntArray.put(R.id.tv_long_press_hint, 23);
        sparseIntArray.put(R.id.fl_map_overlay, 24);
        sparseIntArray.put(R.id.fl_map_container, 25);
        sparseIntArray.put(R.id.btn_close_map, 26);
        sparseIntArray.put(R.id.btn_locate, 27);
        sparseIntArray.put(R.id.tv_map_duration, 28);
        sparseIntArray.put(R.id.tv_map_pace, 29);
        sparseIntArray.put(R.id.tv_map_calories, 30);
        sparseIntArray.put(R.id.fl_lock_layer, 31);
        sparseIntArray.put(R.id.tv_lock_distance, 32);
        sparseIntArray.put(R.id.tv_lock_duration, 33);
        sparseIntArray.put(R.id.tv_lock_pace, 34);
        sparseIntArray.put(R.id.tv_lock_calories, 35);
        sparseIntArray.put(R.id.cl_unlock, 36);
        sparseIntArray.put(R.id.pb_unlock, 37);
        sparseIntArray.put(R.id.btn_unlock, 38);
        sparseIntArray.put(R.id.fl_countdown, 39);
        sparseIntArray.put(R.id.tv_countdown, 40);
    }

    public C1712f3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[26], (ImageView) objArr[27], (ImageView) objArr[21], (ImageView) objArr[16], (ImageView) objArr[17], (ImageView) objArr[7], (ImageView) objArr[20], (ImageView) objArr[38], (ConstraintLayout) objArr[36], (FrameLayout) objArr[39], (FrameLayout) objArr[31], (FrameLayout) objArr[25], (FrameLayout) objArr[24], (ConstraintLayout) objArr[18], (ConstraintLayout) objArr[15], (LinearLayout) objArr[8], (LinearLayout) objArr[10], (LinearLayout) objArr[1], (LinearLayout) objArr[22], (LinearLayout) objArr[12], (CircleProgressView) objArr[19], (CircleProgressView) objArr[37], (TextView) objArr[14], (TextView) objArr[40], (TextView) objArr[9], (TextView) objArr[11], (TextView) objArr[2], (TextView) objArr[35], (TextView) objArr[32], (TextView) objArr[33], (TextView) objArr[34], (TextView) objArr[23], (TextView) objArr[30], (TextView) objArr[28], (TextView) objArr[29], (TextView) objArr[13], (TextView) objArr[6], (View) objArr[3], (View) objArr[4], (View) objArr[5]);
        this.f7856p0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7855o0 = constraintLayout;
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
            this.f7856p0 = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7856p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7856p0 = 1L;
        }
        m4545E();
    }

    public C1712f3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 41, f7853q0, f7854r0));
    }
}
