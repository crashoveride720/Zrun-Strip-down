package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.p5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1850p5 extends AbstractC1837o5 {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f8570I = null;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f8571J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f8572G;

    /* JADX INFO: renamed from: H */
    public long f8573H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8571J = sparseIntArray;
        sparseIntArray.put(R.id.home_bar, 1);
        sparseIntArray.put(R.id.info_setting_rl, 2);
        sparseIntArray.put(R.id.reset_rl, 3);
        sparseIntArray.put(R.id.video_converter_rl, 4);
        sparseIntArray.put(R.id.feedback_rl, 5);
        sparseIntArray.put(R.id.about_rl, 6);
    }

    public C1850p5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (RelativeLayout) objArr[6], (RelativeLayout) objArr[5], (RelativeLayout) objArr[1], (RelativeLayout) objArr[2], (RelativeLayout) objArr[3], (RelativeLayout) objArr[4]);
        this.f8573H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8572G = constraintLayout;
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
            this.f8573H = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8573H != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8573H = 1L;
        }
        m4545E();
    }

    public C1850p5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f8570I, f8571J));
    }
}
