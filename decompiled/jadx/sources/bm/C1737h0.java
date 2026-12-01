package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.h0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1737h0 extends AbstractC1723g0 {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8008G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8009H;

    /* JADX INFO: renamed from: E */
    public final ConstraintLayout f8010E;

    /* JADX INFO: renamed from: F */
    public long f8011F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8009H = sparseIntArray;
        sparseIntArray.put(R.id.previewView, 1);
        sparseIntArray.put(R.id.captureButton, 2);
        sparseIntArray.put(R.id.close_iv, 3);
        sparseIntArray.put(R.id.switch_camera_btn, 4);
    }

    public C1737h0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (Button) objArr[2], (ImageView) objArr[3], (PreviewView) objArr[1], (ImageView) objArr[4]);
        this.f8011F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8010E = constraintLayout;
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
            this.f8011F = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8011F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8011F = 1L;
        }
        m4545E();
    }

    public C1737h0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f8008G, f8009H));
    }
}
