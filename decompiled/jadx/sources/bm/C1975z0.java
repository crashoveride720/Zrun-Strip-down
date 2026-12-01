package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.z0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1975z0 extends AbstractC1962y0 {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f9131F = null;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f9132G;

    /* JADX INFO: renamed from: D */
    public final ConstraintLayout f9133D;

    /* JADX INFO: renamed from: E */
    public long f9134E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9132G = sparseIntArray;
        sparseIntArray.put(R.id.frameLayout, 1);
        sparseIntArray.put(R.id.device_list_bar, 2);
        sparseIntArray.put(R.id.f69571rv, 3);
    }

    public C1975z0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (RelativeLayout) objArr[2], (FrameLayout) objArr[1], (RecyclerView) objArr[3]);
        this.f9134E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9133D = constraintLayout;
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
            this.f9134E = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9134E != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9134E = 1L;
        }
        m4545E();
    }

    public C1975z0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f9131F, f9132G));
    }
}
