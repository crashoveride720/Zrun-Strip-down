package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.l0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1793l0 extends AbstractC1779k0 {

    /* JADX INFO: renamed from: J */
    public static final AbstractC0901o.i f8310J;

    /* JADX INFO: renamed from: K */
    public static final SparseIntArray f8311K;

    /* JADX INFO: renamed from: H */
    public final ConstraintLayout f8312H;

    /* JADX INFO: renamed from: I */
    public long f8313I;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(8);
        f8310J = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8311K = sparseIntArray;
        sparseIntArray.put(R.id.wallet_rl, 2);
        sparseIntArray.put(R.id.wallet_iv, 3);
        sparseIntArray.put(R.id.wallet_tv, 4);
        sparseIntArray.put(R.id.carte_rl, 5);
        sparseIntArray.put(R.id.carte_iv, 6);
        sparseIntArray.put(R.id.carte_tv, 7);
    }

    public C1793l0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ImageView) objArr[6], (RelativeLayout) objArr[5], (TextView) objArr[7], (AbstractC1939w3) objArr[1], (ImageView) objArr[3], (RelativeLayout) objArr[2], (TextView) objArr[4]);
        this.f8313I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8312H = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8241D);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8436O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8313I |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8436O((AbstractC1939w3) obj, i11);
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
            this.f8313I = 0L;
        }
        AbstractC0901o.m4534m(this.f8241D);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8313I != 0) {
                    return true;
                }
                return this.f8241D.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8313I = 2L;
        }
        this.f8241D.mo4560w();
        m4545E();
    }

    public C1793l0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 8, f8310J, f8311K));
    }
}
