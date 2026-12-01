package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.rb */
/* JADX INFO: loaded from: classes5.dex */
public class C1882rb extends AbstractC1869qb {

    /* JADX INFO: renamed from: D */
    public static final AbstractC0901o.i f8698D = null;

    /* JADX INFO: renamed from: E */
    public static final SparseIntArray f8699E;

    /* JADX INFO: renamed from: C */
    public long f8700C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8699E = sparseIntArray;
        sparseIntArray.put(R.id.bg_img, 1);
    }

    public C1882rb(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[1], (FrameLayout) objArr[0]);
        this.f8700C = -1L;
        this.f8651B.setTag(null);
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
            this.f8700C = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8700C != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8700C = 1L;
        }
        m4545E();
    }

    public C1882rb(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 2, f8698D, f8699E));
    }
}
