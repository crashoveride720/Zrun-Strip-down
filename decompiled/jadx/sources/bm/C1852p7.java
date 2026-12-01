package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import cm.C2262h1;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RoundCornerProgressBar;
import p770z1.C20936a;

/* JADX INFO: renamed from: bm.p7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1852p7 extends AbstractC1839o7 {

    /* JADX INFO: renamed from: O */
    public static final AbstractC0901o.i f8578O = null;

    /* JADX INFO: renamed from: P */
    public static final SparseIntArray f8579P;

    /* JADX INFO: renamed from: N */
    public long f8580N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8579P = sparseIntArray;
        sparseIntArray.put(R.id.frame_icon, 2);
        sparseIntArray.put(R.id.step_unit_tv, 3);
        sparseIntArray.put(R.id.weather_icon, 4);
        sparseIntArray.put(R.id.weather_value_tv, 5);
        sparseIntArray.put(R.id.target_step_tv, 6);
        sparseIntArray.put(R.id.progress_bar, 7);
        sparseIntArray.put(R.id.calories_iv, 8);
        sparseIntArray.put(R.id.calories_value_tv, 9);
        sparseIntArray.put(R.id.distance_icon_iv, 10);
        sparseIntArray.put(R.id.distance_value_tv, 11);
    }

    public C1852p7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[8], (TextView) objArr[9], (ImageView) objArr[10], (TextView) objArr[11], (AppCompatImageView) objArr[2], (RoundCornerProgressBar) objArr[7], (LinearLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[3], (TextView) objArr[6], (AppCompatImageView) objArr[4], (TextView) objArr[5]);
        this.f8580N = -1L;
        this.f8525G.setTag(null);
        this.f8526H.setTag(null);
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
        if (3 != i10) {
            return false;
        }
        m8475Q((C2262h1) obj);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m8475Q(C2262h1 c2262h1) {
        this.f8531M = c2262h1;
        synchronized (this) {
            this.f8580N |= 1;
        }
        notifyPropertyChanged(3);
        super.m4545E();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        String strValueOf;
        synchronized (this) {
            j10 = this.f8580N;
            this.f8580N = 0L;
        }
        C2262h1 c2262h1 = this.f8531M;
        long j11 = j10 & 3;
        if (j11 != 0) {
            strValueOf = String.valueOf(c2262h1 != null ? c2262h1.m9445a() : 0);
        } else {
            strValueOf = null;
        }
        if (j11 != 0) {
            C20936a.m98117b(this.f8526H, strValueOf);
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8580N != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8580N = 2L;
        }
        m4545E();
    }

    public C1852p7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 12, f8578O, f8579P));
    }
}
