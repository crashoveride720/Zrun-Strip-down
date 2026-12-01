package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.j1 */
/* JADX INFO: loaded from: classes5.dex */
public class C1766j1 extends AbstractC1752i1 {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f8185F = null;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f8186G;

    /* JADX INFO: renamed from: D */
    public final ConstraintLayout f8187D;

    /* JADX INFO: renamed from: E */
    public long f8188E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8186G = sparseIntArray;
        sparseIntArray.put(R.id.f_content, 1);
        sparseIntArray.put(R.id.fl_sync_overlay, 2);
        sparseIntArray.put(R.id.bnv, 3);
    }

    public C1766j1(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (BottomNavigationView) objArr[3], (FrameLayout) objArr[1], (FrameLayout) objArr[2]);
        this.f8188E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8187D = constraintLayout;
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
            this.f8188E = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8188E != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8188E = 1L;
        }
        m4545E();
    }

    public C1766j1(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f8185F, f8186G));
    }
}
