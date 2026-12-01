package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.j8 */
/* JADX INFO: loaded from: classes5.dex */
public class C1773j8 extends AbstractC1759i8 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8211E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8212F;

    /* JADX INFO: renamed from: D */
    public long f8213D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8212F = sparseIntArray;
        sparseIntArray.put(R.id.preview_iv, 1);
        sparseIntArray.put(R.id.delete_iv, 2);
    }

    public C1773j8(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (FrameLayout) objArr[0], (ImageView) objArr[2], (ImageView) objArr[1]);
        this.f8213D = -1L;
        this.f8153A.setTag(null);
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
            this.f8213D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8213D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8213D = 1L;
        }
        m4545E();
    }

    public C1773j8(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f8211E, f8212F));
    }
}
