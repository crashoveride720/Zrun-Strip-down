package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.mine.feedback.C12763a;

/* JADX INFO: renamed from: bm.d1 */
/* JADX INFO: loaded from: classes5.dex */
public class C1682d1 extends AbstractC1668c1 {

    /* JADX INFO: renamed from: K */
    public static final AbstractC0901o.i f7652K;

    /* JADX INFO: renamed from: L */
    public static final SparseIntArray f7653L;

    /* JADX INFO: renamed from: I */
    public final ConstraintLayout f7654I;

    /* JADX INFO: renamed from: J */
    public long f7655J;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(8);
        f7652K = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7653L = sparseIntArray;
        sparseIntArray.put(R.id.content_scroll, 2);
        sparseIntArray.put(R.id.feedback_hint, 3);
        sparseIntArray.put(R.id.feedback_input_layout, 4);
        sparseIntArray.put(R.id.feedback_input, 5);
        sparseIntArray.put(R.id.char_count, 6);
        sparseIntArray.put(R.id.send_button, 7);
    }

    public C1682d1(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[6], (NestedScrollView) objArr[2], (TextView) objArr[3], (TextInputEditText) objArr[5], (TextInputLayout) objArr[4], (MaterialButton) objArr[7], (AbstractC1939w3) objArr[1]);
        this.f7655J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7654I = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7557G);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: P */
    private boolean m8370P(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7655J |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8370P((AbstractC1939w3) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: H */
    public void mo4547H(LifecycleOwner lifecycleOwner) {
        super.mo4547H(lifecycleOwner);
        this.f7557G.mo4547H(lifecycleOwner);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (6 != i10) {
            return false;
        }
        mo8359O((C12763a) obj);
        return true;
    }

    @Override // bm.AbstractC1668c1
    /* JADX INFO: renamed from: O */
    public void mo8359O(C12763a c12763a) {
        this.f7558H = c12763a;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f7655J = 0L;
        }
        AbstractC0901o.m4534m(this.f7557G);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7655J != 0) {
                    return true;
                }
                return this.f7557G.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7655J = 4L;
        }
        this.f7557G.mo4560w();
        m4545E();
    }

    public C1682d1(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 8, f7652K, f7653L));
    }
}
