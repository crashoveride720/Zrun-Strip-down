package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.h9 */
/* JADX INFO: loaded from: classes5.dex */
public class C1746h9 extends AbstractC1732g9 {

    /* JADX INFO: renamed from: L */
    public static final AbstractC0901o.i f8042L = null;

    /* JADX INFO: renamed from: M */
    public static final SparseIntArray f8043M;

    /* JADX INFO: renamed from: J */
    public final ConstraintLayout f8044J;

    /* JADX INFO: renamed from: K */
    public long f8045K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8043M = sparseIntArray;
        sparseIntArray.put(R.id.device_card, 1);
        sparseIntArray.put(R.id.device_type_tv, 2);
        sparseIntArray.put(R.id.device_state_ll, 3);
        sparseIntArray.put(R.id.device_mac_tv, 4);
        sparseIntArray.put(R.id.mac_tv, 5);
        sparseIntArray.put(R.id.device_img_iv, 6);
        sparseIntArray.put(R.id.function_menu, 7);
        sparseIntArray.put(R.id.add_to_top_btn, 8);
        sparseIntArray.put(R.id.delete_device_btn, 9);
    }

    public C1746h9(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (LinearLayout) objArr[8], (LinearLayout) objArr[9], (ConstraintLayout) objArr[1], (ImageView) objArr[6], (TextView) objArr[4], (LinearLayout) objArr[3], (TextView) objArr[2], (LinearLayout) objArr[7], (TextView) objArr[5]);
        this.f8045K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8044J = constraintLayout;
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
            this.f8045K = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8045K != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8045K = 1L;
        }
        m4545E();
    }

    public C1746h9(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 10, f8042L, f8043M));
    }
}
