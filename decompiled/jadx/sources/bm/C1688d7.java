package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.d7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1688d7 extends AbstractC1674c7 {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f7676F = null;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f7677G;

    /* JADX INFO: renamed from: E */
    public long f7678E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7677G = sparseIntArray;
        sparseIntArray.put(R.id.home_sport_icon, 1);
        sparseIntArray.put(R.id.textView2, 2);
        sparseIntArray.put(R.id.data_type_tv, 3);
    }

    public C1688d7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[3], (ImageView) objArr[1], (CardView) objArr[0], (TextView) objArr[2]);
        this.f7678E = -1L;
        this.f7624C.setTag(null);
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
            this.f7678E = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7678E != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7678E = 1L;
        }
        m4545E();
    }

    public C1688d7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f7676F, f7677G));
    }
}
