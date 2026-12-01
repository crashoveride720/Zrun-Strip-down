package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.h5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1742h5 extends AbstractC1728g5 {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f8028I = null;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f8029J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f8030G;

    /* JADX INFO: renamed from: H */
    public long f8031H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8029J = sparseIntArray;
        sparseIntArray.put(R.id.frameLayout, 1);
        sparseIntArray.put(R.id.home_device_bar, 2);
        sparseIntArray.put(R.id.short_tv_iv, 3);
        sparseIntArray.put(R.id.tarot_cards_iv, 4);
        sparseIntArray.put(R.id.horoscope_iv, 5);
        sparseIntArray.put(R.id.game_iv, 6);
    }

    public C1742h5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (FrameLayout) objArr[1], (ImageView) objArr[6], (RelativeLayout) objArr[2], (ImageView) objArr[5], (ImageView) objArr[3], (ImageView) objArr[4]);
        this.f8031H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8030G = constraintLayout;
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
            this.f8031H = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8031H != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8031H = 1L;
        }
        m4545E();
    }

    public C1742h5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f8028I, f8029J));
    }
}
