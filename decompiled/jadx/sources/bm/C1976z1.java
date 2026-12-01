package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.AdView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.z1 */
/* JADX INFO: loaded from: classes5.dex */
public class C1976z1 extends AbstractC1963y1 {

    /* JADX INFO: renamed from: P */
    public static final AbstractC0901o.i f9135P;

    /* JADX INFO: renamed from: Q */
    public static final SparseIntArray f9136Q;

    /* JADX INFO: renamed from: N */
    public final ConstraintLayout f9137N;

    /* JADX INFO: renamed from: O */
    public long f9138O;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(14);
        f9135P = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9136Q = sparseIntArray;
        sparseIntArray.put(R.id.tab_container, 2);
        sparseIntArray.put(R.id.tab_massive, 3);
        sparseIntArray.put(R.id.tab_vip, 4);
        sparseIntArray.put(R.id.content_container, 5);
        sparseIntArray.put(R.id.smart_refresh_layout, 6);
        sparseIntArray.put(R.id.f69571rv, 7);
        sparseIntArray.put(R.id.vip_container, 8);
        sparseIntArray.put(R.id.vip_locked_layout, 9);
        sparseIntArray.put(R.id.btn_unlock_vip, 10);
        sparseIntArray.put(R.id.vip_refresh_layout, 11);
        sparseIntArray.put(R.id.vip_rv, 12);
        sparseIntArray.put(R.id.adView, 13);
    }

    public C1976z1(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (AdView) objArr[13], (TextView) objArr[10], (FrameLayout) objArr[5], (RecyclerView) objArr[7], (SmartRefreshLayout) objArr[6], (LinearLayout) objArr[2], (TextView) objArr[3], (TextView) objArr[4], (AbstractC1939w3) objArr[1], (ConstraintLayout) objArr[8], (FrameLayout) objArr[9], (SmartRefreshLayout) objArr[11], (RecyclerView) objArr[12]);
        this.f9138O = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9137N = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f9086I);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8545O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f9138O |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8545O((AbstractC1939w3) obj, i11);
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
            this.f9138O = 0L;
        }
        AbstractC0901o.m4534m(this.f9086I);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f9138O != 0) {
                    return true;
                }
                return this.f9086I.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9138O = 2L;
        }
        this.f9086I.mo4560w();
        m4545E();
    }

    public C1976z1(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 14, f9135P, f9136Q));
    }
}
