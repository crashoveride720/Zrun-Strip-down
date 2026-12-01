package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DialShapeImageView;

/* JADX INFO: renamed from: bm.l9 */
/* JADX INFO: loaded from: classes5.dex */
public class C1802l9 extends AbstractC1788k9 {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f8344F = null;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f8345G;

    /* JADX INFO: renamed from: D */
    public final ConstraintLayout f8346D;

    /* JADX INFO: renamed from: E */
    public long f8347E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8345G = sparseIntArray;
        sparseIntArray.put(R.id.dial_iv, 1);
        sparseIntArray.put(R.id.bt_rl, 2);
        sparseIntArray.put(R.id.describe_tv, 3);
    }

    public C1802l9(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (RelativeLayout) objArr[2], (TextView) objArr[3], (DialShapeImageView) objArr[1]);
        this.f8347E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8346D = constraintLayout;
        constraintLayout.setTag(null);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        return false;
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
            this.f8347E = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8347E != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8347E = 1L;
        }
        m4545E();
    }

    public C1802l9(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f8344F, f8345G));
    }
}
