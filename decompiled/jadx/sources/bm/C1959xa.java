package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import cm.C2300w0;
import com.zijun.zrun.R;
import p770z1.C20936a;

/* JADX INFO: renamed from: bm.xa */
/* JADX INFO: loaded from: classes5.dex */
public class C1959xa extends AbstractC1946wa {

    /* JADX INFO: renamed from: O */
    public static final AbstractC0901o.i f9060O = null;

    /* JADX INFO: renamed from: P */
    public static final SparseIntArray f9061P;

    /* JADX INFO: renamed from: N */
    public long f9062N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9061P = sparseIntArray;
        sparseIntArray.put(R.id.btn_play, 8);
        sparseIntArray.put(R.id.line_iv, 9);
        sparseIntArray.put(R.id.btn_edit, 10);
        sparseIntArray.put(R.id.btn_delete, 11);
    }

    public C1959xa(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ImageView) objArr[11], (ImageView) objArr[10], (ImageView) objArr[8], (ConstraintLayout) objArr[0], (ImageView) objArr[9], (ProgressBar) objArr[4], (Group) objArr[7], (TextView) objArr[5], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[6]);
        this.f9062N = -1L;
        this.f9004D.setTag(null);
        this.f9006F.setTag(null);
        this.f9007G.setTag(null);
        this.f9008H.setTag(null);
        this.f9009I.setTag(null);
        this.f9010J.setTag(null);
        this.f9011K.setTag(null);
        this.f9012L.setTag(null);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8535R((C2300w0) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (5 != i10) {
            return false;
        }
        mo8530Q((C2300w0) obj);
        return true;
    }

    @Override // bm.AbstractC1946wa
    /* JADX INFO: renamed from: Q */
    public void mo8530Q(C2300w0 c2300w0) {
        m4552M(0, c2300w0);
        this.f9013M = c2300w0;
        synchronized (this) {
            this.f9062N |= 1;
        }
        notifyPropertyChanged(5);
        super.m4545E();
    }

    /* JADX INFO: renamed from: R */
    public final boolean m8535R(C2300w0 c2300w0, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f9062N |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        int i10;
        String str;
        String strM9615b;
        String strM9616e;
        int iM9619h;
        boolean zM9620i;
        String strM9614a;
        synchronized (this) {
            j10 = this.f9062N;
            this.f9062N = 0L;
        }
        C2300w0 c2300w0 = this.f9013M;
        long j11 = j10 & 3;
        int i11 = 0;
        String strM9621j = null;
        if (j11 != 0) {
            if (c2300w0 != null) {
                strM9621j = c2300w0.m9621j();
                strM9615b = c2300w0.m9615b();
                strM9616e = c2300w0.m9616e();
                zM9620i = c2300w0.m9620i();
                strM9614a = c2300w0.m9614a();
                iM9619h = c2300w0.m9619h();
            } else {
                iM9619h = 0;
                zM9620i = false;
                strM9615b = null;
                strM9616e = null;
                strM9614a = null;
            }
            if (j11 != 0) {
                j10 |= zM9620i ? 8L : 4L;
            }
            i11 = iM9619h;
            i10 = zM9620i ? 0 : 8;
            str = strM9621j;
            strM9621j = strM9614a;
        } else {
            i10 = 0;
            str = null;
            strM9615b = null;
            strM9616e = null;
        }
        if ((j10 & 3) != 0) {
            this.f9006F.setProgress(i11);
            this.f9007G.setVisibility(i10);
            C20936a.m98117b(this.f9008H, strM9621j);
            C20936a.m98117b(this.f9009I, strM9615b);
            C20936a.m98117b(this.f9010J, strM9616e);
            C20936a.m98117b(this.f9011K, str);
            C20936a.m98117b(this.f9012L, strM9616e);
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9062N != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9062N = 2L;
        }
        m4545E();
    }

    public C1959xa(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 12, f9060O, f9061P));
    }
}
