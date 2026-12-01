package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.google.android.gms.ads.AdView;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.t0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1897t0 extends AbstractC1884s0 {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f8765H;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f8766I;

    /* JADX INFO: renamed from: F */
    public final ConstraintLayout f8767F;

    /* JADX INFO: renamed from: G */
    public long f8768G;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(6);
        f8765H = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8766I = sparseIntArray;
        sparseIntArray.put(R.id.preview_iv, 2);
        sparseIntArray.put(R.id.select_img_bt, 3);
        sparseIntArray.put(R.id.default_img_bt, 4);
        sparseIntArray.put(R.id.adView, 5);
    }

    public C1897t0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (AdView) objArr[5], (ThemeButton) objArr[4], (ImageView) objArr[2], (ThemeButton) objArr[3], (AbstractC1939w3) objArr[1]);
        this.f8768G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8767F = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8707E);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8502O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8768G |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8502O((AbstractC1939w3) obj, i11);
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
            this.f8768G = 0L;
        }
        AbstractC0901o.m4534m(this.f8707E);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8768G != 0) {
                    return true;
                }
                return this.f8707E.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8768G = 2L;
        }
        this.f8707E.mo4560w();
        m4545E();
    }

    public C1897t0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f8765H, f8766I));
    }
}
