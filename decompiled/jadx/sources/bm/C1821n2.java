package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.camera.view.PreviewView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.n2 */
/* JADX INFO: loaded from: classes5.dex */
public class C1821n2 extends AbstractC1808m2 {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f8443H = null;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f8444I;

    /* JADX INFO: renamed from: F */
    public final FrameLayout f8445F;

    /* JADX INFO: renamed from: G */
    public long f8446G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8444I = sparseIntArray;
        sparseIntArray.put(R.id.preview_view, 1);
        sparseIntArray.put(R.id.back_btn, 2);
        sparseIntArray.put(R.id.scan_box, 3);
        sparseIntArray.put(R.id.scan_line, 4);
        sparseIntArray.put(R.id.flashlight_btn, 5);
    }

    public C1821n2(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageButton) objArr[2], (ImageButton) objArr[5], (PreviewView) objArr[1], (FrameLayout) objArr[3], (ImageView) objArr[4]);
        this.f8446G = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f8445F = frameLayout;
        frameLayout.setTag(null);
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
            this.f8446G = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8446G != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8446G = 1L;
        }
        m4545E();
    }

    public C1821n2(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f8443H, f8444I));
    }
}
