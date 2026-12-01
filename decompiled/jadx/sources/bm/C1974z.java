package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.viewpager2.widget.ViewPager2;
import cn.C2427o0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.z */
/* JADX INFO: loaded from: classes5.dex */
public class C1974z extends AbstractC1961y {

    /* JADX INFO: renamed from: K */
    public static final AbstractC0901o.i f9127K = null;

    /* JADX INFO: renamed from: L */
    public static final SparseIntArray f9128L;

    /* JADX INFO: renamed from: I */
    public final ConstraintLayout f9129I;

    /* JADX INFO: renamed from: J */
    public long f9130J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9128L = sparseIntArray;
        sparseIntArray.put(R.id.tab_layout, 1);
        sparseIntArray.put(R.id.videoTab, 2);
        sparseIntArray.put(R.id.singleTab, 3);
        sparseIntArray.put(R.id.multiTab, 4);
        sparseIntArray.put(R.id.exit_icon, 5);
        sparseIntArray.put(R.id.connectionIcon, 6);
        sparseIntArray.put(R.id.viewPager, 7);
    }

    public C1974z(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[6], (AppCompatImageView) objArr[5], (TextView) objArr[4], (TextView) objArr[3], (LinearLayout) objArr[1], (TextView) objArr[2], (ViewPager2) objArr[7]);
        this.f9130J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9129I = constraintLayout;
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
        if (6 != i10) {
            return false;
        }
        m8544O((C2427o0) obj);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m8544O(C2427o0 c2427o0) {
        this.f9074H = c2427o0;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f9130J = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9130J != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9130J = 2L;
        }
        m4545E();
    }

    public C1974z(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 8, f9127K, f9128L));
    }
}
