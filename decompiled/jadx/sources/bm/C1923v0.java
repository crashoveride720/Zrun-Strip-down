package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;

/* JADX INFO: renamed from: bm.v0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1923v0 extends AbstractC1910u0 {

    /* JADX INFO: renamed from: C */
    public static final AbstractC0901o.i f8882C = null;

    /* JADX INFO: renamed from: D */
    public static final SparseIntArray f8883D = null;

    /* JADX INFO: renamed from: A */
    public final RelativeLayout f8884A;

    /* JADX INFO: renamed from: B */
    public long f8885B;

    public C1923v0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0);
        this.f8885B = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f8884A = relativeLayout;
        relativeLayout.setTag(null);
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
            this.f8885B = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8885B != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8885B = 1L;
        }
        m4545E();
    }

    public C1923v0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 1, f8882C, f8883D));
    }
}
