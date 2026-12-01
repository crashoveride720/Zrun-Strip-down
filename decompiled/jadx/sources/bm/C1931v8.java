package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;

/* JADX INFO: renamed from: bm.v8 */
/* JADX INFO: loaded from: classes5.dex */
public class C1931v8 extends AbstractC1918u8 {

    /* JADX INFO: renamed from: C */
    public static final AbstractC0901o.i f8914C = null;

    /* JADX INFO: renamed from: D */
    public static final SparseIntArray f8915D = null;

    /* JADX INFO: renamed from: B */
    public long f8916B;

    public C1931v8(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[0]);
        this.f8916B = -1L;
        this.f8867A.setTag(null);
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
            this.f8916B = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8916B != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8916B = 1L;
        }
        m4545E();
    }

    public C1931v8(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 1, f8914C, f8915D));
    }
}
