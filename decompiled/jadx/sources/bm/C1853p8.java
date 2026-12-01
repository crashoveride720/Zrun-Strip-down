package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.p8 */
/* JADX INFO: loaded from: classes5.dex */
public class C1853p8 extends AbstractC1840o8 {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f8581F = null;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f8582G;

    /* JADX INFO: renamed from: E */
    public long f8583E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8582G = sparseIntArray;
        sparseIntArray.put(R.id.color_border, 1);
        sparseIntArray.put(R.id.color_view, 2);
    }

    public C1853p8(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (View) objArr[1], (FrameLayout) objArr[0], (View) objArr[2]);
        this.f8583E = -1L;
        this.f8533B.setTag(null);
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
        if (1 != i10) {
            return false;
        }
        m8476Q((Boolean) obj);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m8476Q(Boolean bool) {
        this.f8535D = bool;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f8583E = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8583E != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8583E = 2L;
        }
        m4545E();
    }

    public C1853p8(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f8581F, f8582G));
    }
}
