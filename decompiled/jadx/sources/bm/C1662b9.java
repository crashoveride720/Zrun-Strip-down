package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.b9 */
/* JADX INFO: loaded from: classes5.dex */
public class C1662b9 extends AbstractC1648a9 {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f7520F = null;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f7521G;

    /* JADX INFO: renamed from: E */
    public long f7522E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7521G = sparseIntArray;
        sparseIntArray.put(R.id.device_img, 1);
        sparseIntArray.put(R.id.device_name_tv, 2);
        sparseIntArray.put(R.id.device_mac_tv, 3);
    }

    public C1662b9(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[2]);
        this.f7522E = -1L;
        this.f7464B.setTag(null);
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
            this.f7522E = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7522E != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7522E = 1L;
        }
        m4545E();
    }

    public C1662b9(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f7520F, f7521G));
    }
}
