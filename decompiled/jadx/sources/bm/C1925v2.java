package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.v2 */
/* JADX INFO: loaded from: classes5.dex */
public class C1925v2 extends AbstractC1912u2 {

    /* JADX INFO: renamed from: J */
    public static final AbstractC0901o.i f8890J;

    /* JADX INFO: renamed from: K */
    public static final SparseIntArray f8891K;

    /* JADX INFO: renamed from: H */
    public final ConstraintLayout f8892H;

    /* JADX INFO: renamed from: I */
    public long f8893I;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(8);
        f8890J = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8891K = sparseIntArray;
        sparseIntArray.put(R.id.f69571rv, 2);
        sparseIntArray.put(R.id.bottom_area, 3);
        sparseIntArray.put(R.id.et_input, 4);
        sparseIntArray.put(R.id.btn_send, 5);
        sparseIntArray.put(R.id.hint_tv, 6);
        sparseIntArray.put(R.id.voice_btn, 7);
    }

    public C1925v2(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LinearLayout) objArr[3], (Button) objArr[5], (EditText) objArr[4], (TextView) objArr[6], (RecyclerView) objArr[2], (AbstractC1939w3) objArr[1], (FrameLayout) objArr[7]);
        this.f8893I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8892H = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8843F);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8518O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8893I |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8518O((AbstractC1939w3) obj, i11);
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
            this.f8893I = 0L;
        }
        AbstractC0901o.m4534m(this.f8843F);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8893I != 0) {
                    return true;
                }
                return this.f8843F.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8893I = 2L;
        }
        this.f8843F.mo4560w();
        m4545E();
    }

    public C1925v2(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 8, f8890J, f8891K));
    }
}
