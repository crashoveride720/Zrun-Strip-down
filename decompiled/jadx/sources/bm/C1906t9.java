package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.t9 */
/* JADX INFO: loaded from: classes5.dex */
public class C1906t9 extends AbstractC1893s9 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8801E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8802F;

    /* JADX INFO: renamed from: D */
    public long f8803D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8802F = sparseIntArray;
        sparseIntArray.put(R.id.font_size_text, 1);
    }

    public C1906t9(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (FrameLayout) objArr[0], (TextView) objArr[1]);
        this.f8803D = -1L;
        this.f8752A.setTag(null);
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
        m8508O((Boolean) obj);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m8508O(Boolean bool) {
        this.f8754C = bool;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f8803D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8803D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8803D = 2L;
        }
        m4545E();
    }

    public C1906t9(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 2, f8801E, f8802F));
    }
}
