package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.b1 */
/* JADX INFO: loaded from: classes5.dex */
public class C1654b1 extends AbstractC1640a1 {

    /* JADX INFO: renamed from: T */
    public static final AbstractC0901o.i f7490T;

    /* JADX INFO: renamed from: U */
    public static final SparseIntArray f7491U;

    /* JADX INFO: renamed from: R */
    public final ConstraintLayout f7492R;

    /* JADX INFO: renamed from: S */
    public long f7493S;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(18);
        f7490T = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7491U = sparseIntArray;
        sparseIntArray.put(R.id.preview_container, 2);
        sparseIntArray.put(R.id.preview_iv, 3);
        sparseIntArray.put(R.id.preview_caption, 4);
        sparseIntArray.put(R.id.dial_name_tv, 5);
        sparseIntArray.put(R.id.free_tag, 6);
        sparseIntArray.put(R.id.dial_size_tv, 7);
        sparseIntArray.put(R.id.tv_remaining_space, 8);
        sparseIntArray.put(R.id.divider, 9);
        sparseIntArray.put(R.id.notice_title, 10);
        sparseIntArray.put(R.id.notice_num_1, 11);
        sparseIntArray.put(R.id.notice_tv_1, 12);
        sparseIntArray.put(R.id.notice_num_2, 13);
        sparseIntArray.put(R.id.notice_tv_2, 14);
        sparseIntArray.put(R.id.install_bt, 15);
        sparseIntArray.put(R.id.set_custom_bt, 16);
        sparseIntArray.put(R.id.delete_bt, 17);
    }

    public C1654b1(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ThemeButton) objArr[17], (TextView) objArr[5], (TextView) objArr[7], (View) objArr[9], (TextView) objArr[6], (ThemeButton) objArr[15], (TextView) objArr[11], (TextView) objArr[13], (TextView) objArr[10], (TextView) objArr[12], (TextView) objArr[14], (TextView) objArr[4], (FrameLayout) objArr[2], (ImageView) objArr[3], (ThemeButton) objArr[16], (AbstractC1939w3) objArr[1], (TextView) objArr[8]);
        this.f7493S = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7492R = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7405P);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8352O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7493S |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8352O((AbstractC1939w3) obj, i11);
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
            this.f7493S = 0L;
        }
        AbstractC0901o.m4534m(this.f7405P);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7493S != 0) {
                    return true;
                }
                return this.f7405P.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7493S = 2L;
        }
        this.f7405P.mo4560w();
        m4545E();
    }

    public C1654b1(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 18, f7490T, f7491U));
    }
}
