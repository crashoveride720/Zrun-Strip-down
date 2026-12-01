package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Switch;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.v1 */
/* JADX INFO: loaded from: classes5.dex */
public class C1924v1 extends AbstractC1911u1 {

    /* JADX INFO: renamed from: L */
    public static final AbstractC0901o.i f8886L;

    /* JADX INFO: renamed from: M */
    public static final SparseIntArray f8887M;

    /* JADX INFO: renamed from: J */
    public final ConstraintLayout f8888J;

    /* JADX INFO: renamed from: K */
    public long f8889K;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(10);
        f8886L = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8887M = sparseIntArray;
        sparseIntArray.put(R.id.log_switch, 2);
        sparseIntArray.put(R.id.test_mode_switch, 3);
        sparseIntArray.put(R.id.wa_env_row, 4);
        sparseIntArray.put(R.id.wa_env_switch, 5);
        sparseIntArray.put(R.id.share_logs_rl, 6);
        sparseIntArray.put(R.id.share_sdk_logs_rl, 7);
        sparseIntArray.put(R.id.clear_logs_rl, 8);
        sparseIntArray.put(R.id.rv_log_files, 9);
    }

    public C1924v1(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (RelativeLayout) objArr[8], (Switch) objArr[2], (RecyclerView) objArr[9], (RelativeLayout) objArr[6], (RelativeLayout) objArr[7], (Switch) objArr[3], (AbstractC1939w3) objArr[1], (RelativeLayout) objArr[4], (Switch) objArr[5]);
        this.f8889K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8888J = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8835G);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8517O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8889K |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8517O((AbstractC1939w3) obj, i11);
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
            this.f8889K = 0L;
        }
        AbstractC0901o.m4534m(this.f8835G);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8889K != 0) {
                    return true;
                }
                return this.f8835G.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8889K = 2L;
        }
        this.f8835G.mo4560w();
        m4545E();
    }

    public C1924v1(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 10, f8886L, f8887M));
    }
}
