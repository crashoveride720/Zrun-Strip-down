package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import cn.C2328c2;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.d5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1686d5 extends AbstractC1672c5 {

    /* JADX INFO: renamed from: e0 */
    public static final AbstractC0901o.i f7668e0 = null;

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f7669f0;

    /* JADX INFO: renamed from: c0 */
    public final NestedScrollView f7670c0;

    /* JADX INFO: renamed from: d0 */
    public long f7671d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7669f0 = sparseIntArray;
        sparseIntArray.put(R.id.preview_frame, 1);
        sparseIntArray.put(R.id.preview_card, 2);
        sparseIntArray.put(R.id.preview_container, 3);
        sparseIntArray.put(R.id.preview_text, 4);
        sparseIntArray.put(R.id.duration_layout, 5);
        sparseIntArray.put(R.id.duration_value, 6);
        sparseIntArray.put(R.id.divider1, 7);
        sparseIntArray.put(R.id.text_label, 8);
        sparseIntArray.put(R.id.danmaku_input, 9);
        sparseIntArray.put(R.id.divider2, 10);
        sparseIntArray.put(R.id.font_size_label, 11);
        sparseIntArray.put(R.id.font_size_container, 12);
        sparseIntArray.put(R.id.font_size_indicator, 13);
        sparseIntArray.put(R.id.font_size_small, 14);
        sparseIntArray.put(R.id.font_size_medium, 15);
        sparseIntArray.put(R.id.font_size_large, 16);
        sparseIntArray.put(R.id.font_size_extra_large, 17);
        sparseIntArray.put(R.id.divider3, 18);
        sparseIntArray.put(R.id.font_color_label, 19);
        sparseIntArray.put(R.id.font_color_rv, 20);
        sparseIntArray.put(R.id.divider4, 21);
        sparseIntArray.put(R.id.bg_color_label, 22);
        sparseIntArray.put(R.id.bg_color_rv, 23);
        sparseIntArray.put(R.id.divider5, 24);
        sparseIntArray.put(R.id.history_container, 25);
        sparseIntArray.put(R.id.history_rv, 26);
        sparseIntArray.put(R.id.syncButton, 27);
    }

    public C1686d5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[22], (RecyclerView) objArr[23], (EditText) objArr[9], (View) objArr[7], (View) objArr[10], (View) objArr[18], (View) objArr[21], (View) objArr[24], (LinearLayout) objArr[5], (TextView) objArr[6], (TextView) objArr[19], (RecyclerView) objArr[20], (FrameLayout) objArr[12], (TextView) objArr[17], (View) objArr[13], (TextView) objArr[11], (TextView) objArr[16], (TextView) objArr[15], (TextView) objArr[14], (LinearLayout) objArr[25], (RecyclerView) objArr[26], (CardView) objArr[2], (FrameLayout) objArr[3], (FrameLayout) objArr[1], (TextView) objArr[4], (ThemeButton) objArr[27], (TextView) objArr[8]);
        this.f7671d0 = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f7670c0 = nestedScrollView;
        nestedScrollView.setTag(null);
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
        m8374O((C2328c2) obj);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m8374O(C2328c2 c2328c2) {
        this.f7604b0 = c2328c2;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f7671d0 = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7671d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7671d0 = 2L;
        }
        m4545E();
    }

    public C1686d5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 28, f7668e0, f7669f0));
    }
}
