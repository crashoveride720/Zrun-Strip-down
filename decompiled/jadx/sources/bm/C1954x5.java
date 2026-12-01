package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.x5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1954x5 extends AbstractC1941w5 {

    /* JADX INFO: renamed from: N */
    public static final AbstractC0901o.i f9042N = null;

    /* JADX INFO: renamed from: O */
    public static final SparseIntArray f9043O;

    /* JADX INFO: renamed from: L */
    public final ConstraintLayout f9044L;

    /* JADX INFO: renamed from: M */
    public long f9045M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9043O = sparseIntArray;
        sparseIntArray.put(R.id.translate_btn, 1);
        sparseIntArray.put(R.id.translation_indicator_layout, 2);
        sparseIntArray.put(R.id.translation_language_tv, 3);
        sparseIntArray.put(R.id.cancel_translation_btn, 4);
        sparseIntArray.put(R.id.convert_tv, 5);
        sparseIntArray.put(R.id.summary_tv, 6);
        sparseIntArray.put(R.id.summary_scroll_view, 7);
        sparseIntArray.put(R.id.s_title_tv, 8);
        sparseIntArray.put(R.id.s_content_tv, 9);
        sparseIntArray.put(R.id.translated_tv, 10);
        sparseIntArray.put(R.id.f69571rv, 11);
    }

    public C1954x5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[4], (TextView) objArr[5], (RecyclerView) objArr[11], (TextView) objArr[9], (TextView) objArr[8], (NestedScrollView) objArr[7], (TextView) objArr[6], (ImageView) objArr[1], (TextView) objArr[10], (LinearLayout) objArr[2], (TextView) objArr[3]);
        this.f9045M = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f9044L = constraintLayout;
        constraintLayout.setTag(null);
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
            this.f9045M = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f9045M != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9045M = 1L;
        }
        m4545E();
    }

    public C1954x5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 12, f9042N, f9043O));
    }
}
