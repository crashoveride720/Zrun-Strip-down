package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Switch;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.n3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1822n3 extends AbstractC1809m3 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8447E;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8448F;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f8449C;

    /* JADX INFO: renamed from: D */
    public long f8450D;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(3);
        f8447E = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8448F = sparseIntArray;
        sparseIntArray.put(R.id.voice_switch, 2);
    }

    public C1822n3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (AbstractC1939w3) objArr[1], (Switch) objArr[2]);
        this.f8450D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8449C = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8396A);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8456O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8450D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8456O((AbstractC1939w3) obj, i11);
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
            this.f8450D = 0L;
        }
        AbstractC0901o.m4534m(this.f8396A);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8450D != 0) {
                    return true;
                }
                return this.f8396A.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8450D = 2L;
        }
        this.f8396A.mo4560w();
        m4545E();
    }

    public C1822n3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f8447E, f8448F));
    }
}
