package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.pb */
/* JADX INFO: loaded from: classes5.dex */
public class C1856pb extends AbstractC1843ob {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8591E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8592F;

    /* JADX INFO: renamed from: D */
    public long f8593D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8592F = sparseIntArray;
        sparseIntArray.put(R.id.bg_img, 1);
        sparseIntArray.put(R.id.delete_bt, 2);
    }

    public C1856pb(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[1], (ImageView) objArr[2], (FrameLayout) objArr[0]);
        this.f8593D = -1L;
        this.f8545C.setTag(null);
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
            this.f8593D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8593D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8593D = 1L;
        }
        m4545E();
    }

    public C1856pb(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f8591E, f8592F));
    }
}
