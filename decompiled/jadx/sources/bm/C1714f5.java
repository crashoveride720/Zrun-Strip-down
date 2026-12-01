package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.f5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1714f5 extends AbstractC1700e5 {

    /* JADX INFO: renamed from: U */
    public static final AbstractC0901o.i f7861U = null;

    /* JADX INFO: renamed from: V */
    public static final SparseIntArray f7862V;

    /* JADX INFO: renamed from: S */
    public final ConstraintLayout f7863S;

    /* JADX INFO: renamed from: T */
    public long f7864T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7862V = sparseIntArray;
        sparseIntArray.put(R.id.frameLayout, 1);
        sparseIntArray.put(R.id.home_device_bar, 2);
        sparseIntArray.put(R.id.exit_icon, 3);
        sparseIntArray.put(R.id.device_disconnected_state_layout, 4);
        sparseIntArray.put(R.id.device_add_device_layout, 5);
        sparseIntArray.put(R.id.device_connected_state_layout, 6);
        sparseIntArray.put(R.id.device_name_tv, 7);
        sparseIntArray.put(R.id.device_version_tv, 8);
        sparseIntArray.put(R.id.device_mac_tv, 9);
        sparseIntArray.put(R.id.device_state_icon, 10);
        sparseIntArray.put(R.id.connect_state_tv, 11);
        sparseIntArray.put(R.id.device_battery_icon, 12);
        sparseIntArray.put(R.id.device_battery_tv, 13);
        sparseIntArray.put(R.id.device_img, 14);
        sparseIntArray.put(R.id.dividing_line, 15);
        sparseIntArray.put(R.id.textView, 16);
        sparseIntArray.put(R.id.dial_rv, 17);
        sparseIntArray.put(R.id.f69571rv, 18);
    }

    public C1714f5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[11], (RelativeLayout) objArr[5], (ImageView) objArr[12], (TextView) objArr[13], (LinearLayout) objArr[6], (LinearLayout) objArr[4], (ImageView) objArr[14], (TextView) objArr[9], (TextView) objArr[7], (ImageView) objArr[10], (TextView) objArr[8], (RecyclerView) objArr[17], (View) objArr[15], (AppCompatImageView) objArr[3], (FrameLayout) objArr[1], (RelativeLayout) objArr[2], (RecyclerView) objArr[18], (TextView) objArr[16]);
        this.f7864T = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7863S = constraintLayout;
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
            this.f7864T = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7864T != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7864T = 1L;
        }
        m4545E();
    }

    public C1714f5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 19, f7861U, f7862V));
    }
}
