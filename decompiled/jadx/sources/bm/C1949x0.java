package bm;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;

/* JADX INFO: renamed from: bm.x0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1949x0 extends AbstractC1936w0 {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f9024F;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f9025G;

    /* JADX INFO: renamed from: D */
    public final ConstraintLayout f9026D;

    /* JADX INFO: renamed from: E */
    public long f9027E;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(4);
        f9024F = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9025G = sparseIntArray;
        sparseIntArray.put(R.id.date_picker, 2);
        sparseIntArray.put(R.id.f69571rv, 3);
    }

    public C1949x0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (DatePickerView) objArr[2], (RecyclerView) objArr[3], (AbstractC1939w3) objArr[1]);
        this.f9027E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9026D = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8935C);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8532O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f9027E |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8532O((AbstractC1939w3) obj, i11);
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
            this.f9027E = 0L;
        }
        AbstractC0901o.m4534m(this.f8935C);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f9027E != 0) {
                    return true;
                }
                return this.f8935C.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9027E = 2L;
        }
        this.f8935C.mo4560w();
        m4545E();
    }

    public C1949x0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f9024F, f9025G));
    }
}
