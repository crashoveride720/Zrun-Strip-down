package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.fa */
/* JADX INFO: loaded from: classes5.dex */
public class C1719fa extends AbstractC1705ea {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f7879E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f7880F;

    /* JADX INFO: renamed from: C */
    public final LinearLayout f7881C;

    /* JADX INFO: renamed from: D */
    public long f7882D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7880F = sparseIntArray;
        sparseIntArray.put(R.id.dial_iv, 1);
        sparseIntArray.put(R.id.dial_status_tv, 2);
    }

    public C1719fa(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[1], (TextView) objArr[2]);
        this.f7882D = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f7881C = linearLayout;
        linearLayout.setTag(null);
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
            this.f7882D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7882D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7882D = 1L;
        }
        m4545E();
    }

    public C1719fa(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f7879E, f7880F));
    }
}
