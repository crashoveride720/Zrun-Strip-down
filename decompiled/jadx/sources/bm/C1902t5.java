package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.t5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1902t5 extends AbstractC1889s5 {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8785G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8786H;

    /* JADX INFO: renamed from: E */
    public final RelativeLayout f8787E;

    /* JADX INFO: renamed from: F */
    public long f8788F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8786H = sparseIntArray;
        sparseIntArray.put(R.id.convert_img, 1);
        sparseIntArray.put(R.id.title1, 2);
        sparseIntArray.put(R.id.title2, 3);
        sparseIntArray.put(R.id.convert_btn, 4);
    }

    public C1902t5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[4], (ImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.f8788F = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f8787E = relativeLayout;
        relativeLayout.setTag(null);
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
            this.f8788F = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8788F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8788F = 1L;
        }
        m4545E();
    }

    public C1902t5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f8785G, f8786H));
    }
}
