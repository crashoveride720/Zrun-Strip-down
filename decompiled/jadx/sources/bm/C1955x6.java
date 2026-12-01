package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import cm.C2249d0;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import p789zl.C21316s0;

/* JADX INFO: renamed from: bm.x6 */
/* JADX INFO: loaded from: classes5.dex */
public class C1955x6 extends AbstractC1942w6 {

    /* JADX INFO: renamed from: N */
    public static final AbstractC0901o.i f9046N = null;

    /* JADX INFO: renamed from: O */
    public static final SparseIntArray f9047O;

    /* JADX INFO: renamed from: L */
    public final LinearLayout f9048L;

    /* JADX INFO: renamed from: M */
    public long f9049M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9047O = sparseIntArray;
        sparseIntArray.put(R.id.data_type_iv, 5);
        sparseIntArray.put(R.id.data_type_name_tv, 6);
        sparseIntArray.put(R.id.chart_iv, 7);
        sparseIntArray.put(R.id.data_type_iv_2, 8);
        sparseIntArray.put(R.id.data_type_name_tv_2, 9);
        sparseIntArray.put(R.id.chart_iv_1, 10);
    }

    public C1955x6(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (CardView) objArr[1], (CardView) objArr[3], (ImageView) objArr[7], (ImageView) objArr[10], (TextView) objArr[2], (TextView) objArr[4], (ImageView) objArr[5], (ImageView) objArr[8], (TextView) objArr[6], (TextView) objArr[9]);
        this.f9049M = -1L;
        this.f8981A.setTag(null);
        this.f8982B.setTag(null);
        this.f8985E.setTag(null);
        this.f8986F.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f9048L = linearLayout;
        linearLayout.setTag(null);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8534R((C2249d0) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (3 != i10) {
            return false;
        }
        mo8523Q((C2249d0) obj);
        return true;
    }

    @Override // bm.AbstractC1942w6
    /* JADX INFO: renamed from: Q */
    public void mo8523Q(C2249d0 c2249d0) {
        m4552M(0, c2249d0);
        this.f8991K = c2249d0;
        synchronized (this) {
            this.f9049M |= 1;
        }
        notifyPropertyChanged(3);
        super.m4545E();
    }

    /* JADX INFO: renamed from: R */
    public final boolean m8534R(C2249d0 c2249d0, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f9049M |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        float fM9391a;
        boolean zM9393e;
        boolean zM9394f;
        float fM9392b;
        synchronized (this) {
            j10 = this.f9049M;
            this.f9049M = 0L;
        }
        C2249d0 c2249d0 = this.f8991K;
        long j11 = j10 & 3;
        if (j11 == 0 || c2249d0 == null) {
            fM9391a = LlmConfig.TEMPERATURE_MIN;
            zM9393e = false;
            zM9394f = false;
            fM9392b = 0.0f;
        } else {
            zM9393e = c2249d0.m9393e();
            fM9391a = c2249d0.m9391a();
            zM9394f = c2249d0.m9394f();
            fM9392b = c2249d0.m9392b();
        }
        if (j11 != 0) {
            C21316s0.m99334h(this.f8981A, zM9393e);
            C21316s0.m99334h(this.f8982B, zM9394f);
            C21316s0.m99330d(this.f8985E, Float.valueOf(fM9391a));
            C21316s0.m99331e(this.f8986F, Float.valueOf(fM9392b));
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9049M != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9049M = 2L;
        }
        m4545E();
    }

    public C1955x6(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 11, f9046N, f9047O));
    }
}
