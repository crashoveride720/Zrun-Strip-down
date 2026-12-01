package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.v9 */
/* JADX INFO: loaded from: classes5.dex */
public class C1932v9 extends AbstractC1919u9 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8917E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8918F;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f8919C;

    /* JADX INFO: renamed from: D */
    public long f8920D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8918F = sparseIntArray;
        sparseIntArray.put(R.id.videoSelectionArea, 1);
        sparseIntArray.put(R.id.image_icon, 2);
    }

    public C1932v9(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[2], (FrameLayout) objArr[1]);
        this.f8920D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8919C = constraintLayout;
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
            this.f8920D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8920D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8920D = 1L;
        }
        m4545E();
    }

    public C1932v9(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f8917E, f8918F));
    }
}
