package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.google.android.material.card.MaterialCardView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.v7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1930v7 extends AbstractC1917u7 {

    /* JADX INFO: renamed from: D */
    public static final AbstractC0901o.i f8910D = null;

    /* JADX INFO: renamed from: E */
    public static final SparseIntArray f8911E;

    /* JADX INFO: renamed from: B */
    public final MaterialCardView f8912B;

    /* JADX INFO: renamed from: C */
    public long f8913C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8911E = sparseIntArray;
        sparseIntArray.put(R.id.iv_result, 1);
    }

    public C1930v7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[1]);
        this.f8913C = -1L;
        MaterialCardView materialCardView = (MaterialCardView) objArr[0];
        this.f8912B = materialCardView;
        materialCardView.setTag(null);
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
            this.f8913C = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8913C != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8913C = 1L;
        }
        m4545E();
    }

    public C1930v7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 2, f8910D, f8911E));
    }
}
