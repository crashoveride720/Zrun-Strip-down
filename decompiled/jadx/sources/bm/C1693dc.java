package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.dc */
/* JADX INFO: loaded from: classes5.dex */
public class C1693dc extends AbstractC1679cc {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f7691F = null;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f7692G;

    /* JADX INFO: renamed from: D */
    public final ConstraintLayout f7693D;

    /* JADX INFO: renamed from: E */
    public long f7694E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7692G = sparseIntArray;
        sparseIntArray.put(R.id.close_iv, 1);
        sparseIntArray.put(R.id.wheel_view, 2);
        sparseIntArray.put(R.id.ok_bt, 3);
    }

    public C1693dc(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[1], (ThemeButton) objArr[3], (WheelView) objArr[2]);
        this.f7694E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7693D = constraintLayout;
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
            this.f7694E = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7694E != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7694E = 1L;
        }
        m4545E();
    }

    public C1693dc(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f7691F, f7692G));
    }
}
