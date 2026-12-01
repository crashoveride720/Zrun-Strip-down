package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import cm.C2261h0;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import p789zl.C21316s0;

/* JADX INFO: renamed from: bm.n7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1826n7 extends AbstractC1813m7 {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8463G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8464H;

    /* JADX INFO: renamed from: F */
    public long f8465F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8464H = sparseIntArray;
        sparseIntArray.put(R.id.home_sport_icon, 2);
        sparseIntArray.put(R.id.data_name_tv, 3);
    }

    public C1826n7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[3], (TextView) objArr[1], (ImageView) objArr[2], (CardView) objArr[0]);
        this.f8465F = -1L;
        this.f8414B.setTag(null);
        this.f8416D.setTag(null);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8458R((C2261h0) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (3 != i10) {
            return false;
        }
        mo8443Q((C2261h0) obj);
        return true;
    }

    @Override // bm.AbstractC1813m7
    /* JADX INFO: renamed from: Q */
    public void mo8443Q(C2261h0 c2261h0) {
        m4552M(0, c2261h0);
        this.f8417E = c2261h0;
        synchronized (this) {
            this.f8465F |= 1;
        }
        notifyPropertyChanged(3);
        super.m4545E();
    }

    /* JADX INFO: renamed from: R */
    public final boolean m8458R(C2261h0 c2261h0, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8465F |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        synchronized (this) {
            j10 = this.f8465F;
            this.f8465F = 0L;
        }
        C2261h0 c2261h0 = this.f8417E;
        long j11 = j10 & 3;
        float fM9444a = (j11 == 0 || c2261h0 == null) ? LlmConfig.TEMPERATURE_MIN : c2261h0.m9444a();
        if (j11 != 0) {
            C21316s0.m99328b(this.f8414B, Float.valueOf(fM9444a));
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8465F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8465F = 2L;
        }
        m4545E();
    }

    public C1826n7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f8463G, f8464H));
    }
}
