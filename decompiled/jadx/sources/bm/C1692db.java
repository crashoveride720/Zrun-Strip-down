package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.db */
/* JADX INFO: loaded from: classes5.dex */
public class C1692db extends AbstractC1678cb {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f7688G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f7689H;

    /* JADX INFO: renamed from: F */
    public long f7690F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7689H = sparseIntArray;
        sparseIntArray.put(R.id.dot_indicator, 1);
        sparseIntArray.put(R.id.date_tv, 2);
        sparseIntArray.put(R.id.week_tag_tv, 3);
        sparseIntArray.put(R.id.content_tv, 4);
    }

    public C1692db(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[4], (TextView) objArr[2], (View) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[3]);
        this.f7690F = -1L;
        this.f7639D.setTag(null);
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
            this.f7690F = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7690F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7690F = 1L;
        }
        m4545E();
    }

    public C1692db(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f7688G, f7689H));
    }
}
