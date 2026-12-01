package bm;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.r3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1874r3 extends AbstractC1861q3 {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8668G;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8669H;

    /* JADX INFO: renamed from: E */
    public final ConstraintLayout f8670E;

    /* JADX INFO: renamed from: F */
    public long f8671F;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(5);
        f8668G = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8669H = sparseIntArray;
        sparseIntArray.put(R.id.top_cl, 2);
        sparseIntArray.put(R.id.tab_layout, 3);
        sparseIntArray.put(R.id.pager, 4);
    }

    public C1874r3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ViewPager2) objArr[4], (TabLayout) objArr[3], (AbstractC1939w3) objArr[1], (ConstraintLayout) objArr[2]);
        this.f8671F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8670E = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8621C);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8492O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8671F |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8492O((AbstractC1939w3) obj, i11);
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
            this.f8671F = 0L;
        }
        AbstractC0901o.m4534m(this.f8621C);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8671F != 0) {
                    return true;
                }
                return this.f8621C.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8671F = 2L;
        }
        this.f8621C.mo4560w();
        m4545E();
    }

    public C1874r3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f8668G, f8669H));
    }
}
