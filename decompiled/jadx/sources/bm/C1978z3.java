package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.z3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1978z3 extends AbstractC1965y3 {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f9143I;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f9144J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f9145G;

    /* JADX INFO: renamed from: H */
    public long f9146H;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(7);
        f9143I = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9144J = sparseIntArray;
        sparseIntArray.put(R.id.current_version_rl, 2);
        sparseIntArray.put(R.id.version_tv, 3);
        sparseIntArray.put(R.id.current_mac_rl, 4);
        sparseIntArray.put(R.id.device_mac_tv, 5);
        sparseIntArray.put(R.id.check_version_btn, 6);
    }

    public C1978z3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ThemeButton) objArr[6], (RelativeLayout) objArr[4], (RelativeLayout) objArr[2], (TextView) objArr[5], (AbstractC1939w3) objArr[1], (TextView) objArr[3]);
        this.f9146H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9145G = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f9097E);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8547O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f9146H |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8547O((AbstractC1939w3) obj, i11);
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
            this.f9146H = 0L;
        }
        AbstractC0901o.m4534m(this.f9097E);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f9146H != 0) {
                    return true;
                }
                return this.f9097E.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9146H = 2L;
        }
        this.f9097E.mo4560w();
        m4545E();
    }

    public C1978z3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f9143I, f9144J));
    }
}
