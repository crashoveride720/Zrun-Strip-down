package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.n1 */
/* JADX INFO: loaded from: classes5.dex */
public class C1820n1 extends AbstractC1807m1 {

    /* JADX INFO: renamed from: U */
    public static final AbstractC0901o.i f8439U;

    /* JADX INFO: renamed from: V */
    public static final SparseIntArray f8440V;

    /* JADX INFO: renamed from: S */
    public final ConstraintLayout f8441S;

    /* JADX INFO: renamed from: T */
    public long f8442T;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(19);
        f8439U = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8440V = sparseIntArray;
        sparseIntArray.put(R.id.device_wifi_ll, 2);
        sparseIntArray.put(R.id.current_language_tv, 3);
        sparseIntArray.put(R.id.switch_iv, 4);
        sparseIntArray.put(R.id.target_language_tv, 5);
        sparseIntArray.put(R.id.center_ll, 6);
        sparseIntArray.put(R.id.start_convert_btn, 7);
        sparseIntArray.put(R.id.translating_container, 8);
        sparseIntArray.put(R.id.original_header, 9);
        sparseIntArray.put(R.id.original_scroll, 10);
        sparseIntArray.put(R.id.original_text, 11);
        sparseIntArray.put(R.id.translation_header, 12);
        sparseIntArray.put(R.id.volume_iv, 13);
        sparseIntArray.put(R.id.translation_scroll, 14);
        sparseIntArray.put(R.id.translation_text, 15);
        sparseIntArray.put(R.id.timer_tv, 16);
        sparseIntArray.put(R.id.end_btn, 17);
        sparseIntArray.put(R.id.end_hint_tv, 18);
    }

    public C1820n1(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LinearLayout) objArr[6], (TextView) objArr[3], (LinearLayout) objArr[2], (ImageView) objArr[17], (TextView) objArr[18], (LinearLayout) objArr[9], (ScrollView) objArr[10], (TextView) objArr[11], (TextView) objArr[7], (ImageView) objArr[4], (TextView) objArr[5], (TextView) objArr[16], (AbstractC1939w3) objArr[1], (ConstraintLayout) objArr[8], (LinearLayout) objArr[12], (ScrollView) objArr[14], (TextView) objArr[15], (ImageView) objArr[13]);
        this.f8442T = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8441S = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8385M);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8455O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8442T |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8455O((AbstractC1939w3) obj, i11);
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
            this.f8442T = 0L;
        }
        AbstractC0901o.m4534m(this.f8385M);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8442T != 0) {
                    return true;
                }
                return this.f8385M.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8442T = 2L;
        }
        this.f8385M.mo4560w();
        m4545E();
    }

    public C1820n1(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 19, f8439U, f8440V));
    }
}
