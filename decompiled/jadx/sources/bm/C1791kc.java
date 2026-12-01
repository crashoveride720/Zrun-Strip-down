package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.kc */
/* JADX INFO: loaded from: classes5.dex */
public class C1791kc extends AbstractC1777jc {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f8302H = null;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f8303I;

    /* JADX INFO: renamed from: F */
    public final ConstraintLayout f8304F;

    /* JADX INFO: renamed from: G */
    public long f8305G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8303I = sparseIntArray;
        sparseIntArray.put(R.id.title_center_anchor, 1);
        sparseIntArray.put(R.id.content_cc, 2);
        sparseIntArray.put(R.id.code_et, 3);
        sparseIntArray.put(R.id.confirm_btn, 4);
        sparseIntArray.put(R.id.title_tv, 5);
    }

    public C1791kc(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (EditText) objArr[3], (TextView) objArr[4], (ConstraintLayout) objArr[2], (Space) objArr[1], (TextView) objArr[5]);
        this.f8305G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8304F = constraintLayout;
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
            this.f8305G = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8305G != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8305G = 1L;
        }
        m4545E();
    }

    public C1791kc(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f8302H, f8303I));
    }
}
