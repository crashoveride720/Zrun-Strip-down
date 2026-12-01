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

/* JADX INFO: renamed from: bm.d */
/* JADX INFO: loaded from: classes5.dex */
public class C1680d extends AbstractC1666c {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f7644I;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f7645J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f7646G;

    /* JADX INFO: renamed from: H */
    public long f7647H;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(7);
        f7644I = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7645J = sparseIntArray;
        sparseIntArray.put(R.id.logo_iv, 2);
        sparseIntArray.put(R.id.app_version_name_tv, 3);
        sparseIntArray.put(R.id.app_version_code_tv, 4);
        sparseIntArray.put(R.id.privacy_policy_rl, 5);
        sparseIntArray.put(R.id.service_rl, 6);
    }

    public C1680d(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[4], (TextView) objArr[3], (ImageView) objArr[2], (RelativeLayout) objArr[5], (RelativeLayout) objArr[6], (AbstractC1939w3) objArr[1]);
        this.f7647H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7646G = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7539F);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8368O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7647H |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8368O((AbstractC1939w3) obj, i11);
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
            this.f7647H = 0L;
        }
        AbstractC0901o.m4534m(this.f7539F);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7647H != 0) {
                    return true;
                }
                return this.f7539F.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7647H = 2L;
        }
        this.f7539F.mo4560w();
        m4545E();
    }

    public C1680d(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f7644I, f7645J));
    }
}
