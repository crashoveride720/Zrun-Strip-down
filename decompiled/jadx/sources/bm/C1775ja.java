package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ja */
/* JADX INFO: loaded from: classes5.dex */
public class C1775ja extends AbstractC1761ia {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f8217H = null;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f8218I;

    /* JADX INFO: renamed from: F */
    public final ConstraintLayout f8219F;

    /* JADX INFO: renamed from: G */
    public long f8220G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8218I = sparseIntArray;
        sparseIntArray.put(R.id.iv_file_icon, 1);
        sparseIntArray.put(R.id.tv_file_name, 2);
        sparseIntArray.put(R.id.tv_file_info, 3);
        sparseIntArray.put(R.id.tv_file_time, 4);
        sparseIntArray.put(R.id.btn_share, 5);
    }

    public C1775ja(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageButton) objArr[5], (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[4]);
        this.f8220G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8219F = constraintLayout;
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
            this.f8220G = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8220G != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8220G = 1L;
        }
        m4545E();
    }

    public C1775ja(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f8217H, f8218I));
    }
}
