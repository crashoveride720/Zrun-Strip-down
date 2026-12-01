package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.x3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1952x3 extends AbstractC1939w3 {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f9035G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f9036H;

    /* JADX INFO: renamed from: F */
    public long f9037F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9036H = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_title, 1);
        sparseIntArray.put(R.id.right_icon, 2);
        sparseIntArray.put(R.id.right_tv, 3);
        sparseIntArray.put(R.id.right_tv_1, 4);
    }

    public C1952x3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[2], (TextView) objArr[3], (TextView) objArr[4], (Toolbar) objArr[0], (TextView) objArr[1]);
        this.f9037F = -1L;
        this.f8961D.setTag(null);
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
            this.f9037F = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9037F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9037F = 1L;
        }
        m4545E();
    }

    public C1952x3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f9035G, f9036H));
    }
}
