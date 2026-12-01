package bm;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.t */
/* JADX INFO: loaded from: classes5.dex */
public class C1896t extends AbstractC1883s {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8761E;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8762F;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f8763C;

    /* JADX INFO: renamed from: D */
    public long f8764D;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(3);
        f8761E = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8762F = sparseIntArray;
        sparseIntArray.put(R.id.rv_permission_list, 2);
    }

    public C1896t(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (RecyclerView) objArr[2], (AbstractC1939w3) objArr[1]);
        this.f8764D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8763C = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8702B);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8501O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8764D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8501O((AbstractC1939w3) obj, i11);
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
            this.f8764D = 0L;
        }
        AbstractC0901o.m4534m(this.f8702B);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8764D != 0) {
                    return true;
                }
                return this.f8702B.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8764D = 2L;
        }
        this.f8702B.mo4560w();
        m4545E();
    }

    public C1896t(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f8761E, f8762F));
    }
}
