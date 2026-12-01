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

/* JADX INFO: renamed from: bm.x7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1956x7 extends AbstractC1943w7 {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f9050G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f9051H;

    /* JADX INFO: renamed from: F */
    public long f9052F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9051H = sparseIntArray;
        sparseIntArray.put(R.id.img_rl, 1);
        sparseIntArray.put(R.id.ai_style_iv, 2);
        sparseIntArray.put(R.id.selected_icon, 3);
        sparseIntArray.put(R.id.style_name_tv, 4);
    }

    public C1956x7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ConstraintLayout) objArr[0], (ImageView) objArr[2], (RelativeLayout) objArr[1], (ImageView) objArr[3], (TextView) objArr[4]);
        this.f9052F = -1L;
        this.f8992A.setTag(null);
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
            this.f9052F = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9052F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9052F = 1L;
        }
        m4545E();
    }

    public C1956x7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f9050G, f9051H));
    }
}
