package bm;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.z2 */
/* JADX INFO: loaded from: classes5.dex */
public class C1977z2 extends AbstractC1964y2 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f9139E;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f9140F;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f9141C;

    /* JADX INFO: renamed from: D */
    public long f9142D;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(3);
        f9139E = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9140F = sparseIntArray;
        sparseIntArray.put(R.id.f69571rv, 2);
    }

    public C1977z2(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (RecyclerView) objArr[2], (AbstractC1939w3) objArr[1]);
        this.f9142D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9141C = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f9092B);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8546O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f9142D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8546O((AbstractC1939w3) obj, i11);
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
            this.f9142D = 0L;
        }
        AbstractC0901o.m4534m(this.f9092B);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f9142D != 0) {
                    return true;
                }
                return this.f9092B.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9142D = 2L;
        }
        this.f9092B.mo4560w();
        m4545E();
    }

    public C1977z2(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f9139E, f9140F));
    }
}
