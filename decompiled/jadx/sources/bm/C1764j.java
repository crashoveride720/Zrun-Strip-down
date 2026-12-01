package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.j */
/* JADX INFO: loaded from: classes5.dex */
public class C1764j extends AbstractC1750i {

    /* JADX INFO: renamed from: N */
    public static final AbstractC0901o.i f8177N;

    /* JADX INFO: renamed from: O */
    public static final SparseIntArray f8178O;

    /* JADX INFO: renamed from: L */
    public final RelativeLayout f8179L;

    /* JADX INFO: renamed from: M */
    public long f8180M;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(12);
        f8177N = iVar;
        iVar.m4562a(1, new String[]{"activity_toolbar"}, new int[]{3}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8178O = sparseIntArray;
        sparseIntArray.put(R.id.voice_recording_layout, 2);
        sparseIntArray.put(R.id.spoken_lang_bar, 4);
        sparseIntArray.put(R.id.tv_train_lang, 5);
        sparseIntArray.put(R.id.container, 6);
        sparseIntArray.put(R.id.f69571rv, 7);
        sparseIntArray.put(R.id.iv_keyboard, 8);
        sparseIntArray.put(R.id.et_input, 9);
        sparseIntArray.put(R.id.iv_send, 10);
        sparseIntArray.put(R.id.voice_tip_tv, 11);
    }

    public C1764j(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (RelativeLayout) objArr[6], (EditText) objArr[9], (ImageView) objArr[8], (ImageView) objArr[10], (LinearLayoutCompat) objArr[1], (RecyclerView) objArr[7], (LinearLayout) objArr[4], (AbstractC1939w3) objArr[3], (TextView) objArr[5], (View) objArr[2], (TextView) objArr[11]);
        this.f8180M = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f8179L = relativeLayout;
        relativeLayout.setTag(null);
        this.f8077E.setTag(null);
        m4546G(this.f8080H);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8417O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8180M |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8417O((AbstractC1939w3) obj, i11);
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
            this.f8180M = 0L;
        }
        AbstractC0901o.m4534m(this.f8080H);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8180M != 0) {
                    return true;
                }
                return this.f8080H.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8180M = 2L;
        }
        this.f8080H.mo4560w();
        m4545E();
    }

    public C1764j(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 12, f8177N, f8178O));
    }
}
