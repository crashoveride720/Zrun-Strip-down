package bm;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.p4 */
/* JADX INFO: loaded from: classes5.dex */
public class C1849p4 extends AbstractC1836o4 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8566E;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8567F;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f8568C;

    /* JADX INFO: renamed from: D */
    public long f8569D;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(3);
        f8566E = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8567F = sparseIntArray;
        sparseIntArray.put(R.id.f69571rv, 2);
    }

    public C1849p4(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (RecyclerView) objArr[2], (AbstractC1939w3) objArr[1]);
        this.f8569D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8568C = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8506B);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8474O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8569D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8474O((AbstractC1939w3) obj, i11);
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
            this.f8569D = 0L;
        }
        AbstractC0901o.m4534m(this.f8506B);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8569D != 0) {
                    return true;
                }
                return this.f8506B.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8569D = 2L;
        }
        this.f8506B.mo4560w();
        m4545E();
    }

    public C1849p4(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f8566E, f8567F));
    }
}
