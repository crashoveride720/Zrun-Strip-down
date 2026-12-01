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

/* JADX INFO: renamed from: bm.l2 */
/* JADX INFO: loaded from: classes5.dex */
public class C1795l2 extends AbstractC1781k2 {

    /* JADX INFO: renamed from: J */
    public static final AbstractC0901o.i f8318J = null;

    /* JADX INFO: renamed from: K */
    public static final SparseIntArray f8319K;

    /* JADX INFO: renamed from: H */
    public final ConstraintLayout f8320H;

    /* JADX INFO: renamed from: I */
    public long f8321I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8319K = sparseIntArray;
        sparseIntArray.put(R.id.logo_iv, 1);
        sparseIntArray.put(R.id.welcome_content_tv, 2);
        sparseIntArray.put(R.id.app_content_tv, 3);
        sparseIntArray.put(R.id.describe_tv, 4);
        sparseIntArray.put(R.id.bt_ll, 5);
        sparseIntArray.put(R.id.close_btn, 6);
        sparseIntArray.put(R.id.agree_btn, 7);
    }

    public C1795l2(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[7], (TextView) objArr[3], (LinearLayout) objArr[5], (TextView) objArr[6], (TextView) objArr[4], (ImageView) objArr[1], (TextView) objArr[2]);
        this.f8321I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8320H = constraintLayout;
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
            this.f8321I = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8321I != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8321I = 1L;
        }
        m4545E();
    }

    public C1795l2(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 8, f8318J, f8319K));
    }
}
