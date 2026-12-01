package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.n0 */
/* JADX INFO: loaded from: classes5.dex */
public class C1819n0 extends AbstractC1806m0 {

    /* JADX INFO: renamed from: Q */
    public static final AbstractC0901o.i f8435Q;

    /* JADX INFO: renamed from: R */
    public static final SparseIntArray f8436R;

    /* JADX INFO: renamed from: O */
    public final ConstraintLayout f8437O;

    /* JADX INFO: renamed from: P */
    public long f8438P;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(15);
        f8435Q = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8436R = sparseIntArray;
        sparseIntArray.put(R.id.cv_card_push_bg, 2);
        sparseIntArray.put(R.id.iv_business_card, 3);
        sparseIntArray.put(R.id.bind_title_tv, 4);
        sparseIntArray.put(R.id.bind_step1_tv, 5);
        sparseIntArray.put(R.id.bind_step2_tv, 6);
        sparseIntArray.put(R.id.bind_step3_tv, 7);
        sparseIntArray.put(R.id.bind_step4_tv, 8);
        sparseIntArray.put(R.id.notice_title_tv, 9);
        sparseIntArray.put(R.id.notice_step1_tv, 10);
        sparseIntArray.put(R.id.notice_step2_tv, 11);
        sparseIntArray.put(R.id.notice_step3_tv, 12);
        sparseIntArray.put(R.id.notice_step4_tv, 13);
        sparseIntArray.put(R.id.bind_card, 14);
    }

    public C1819n0(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ThemeButton) objArr[14], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[4], (CardView) objArr[2], (ImageView) objArr[3], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[13], (TextView) objArr[9], (AbstractC1939w3) objArr[1]);
        this.f8438P = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8437O = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8372N);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8454O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8438P |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8454O((AbstractC1939w3) obj, i11);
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
            this.f8438P = 0L;
        }
        AbstractC0901o.m4534m(this.f8372N);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8438P != 0) {
                    return true;
                }
                return this.f8372N.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8438P = 2L;
        }
        this.f8372N.mo4560w();
        m4545E();
    }

    public C1819n0(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 15, f8435Q, f8436R));
    }
}
