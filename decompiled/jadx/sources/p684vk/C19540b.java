package p684vk;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.videocropliblib.R$id;
import com.zijun.videocropliblib.widget.CropFrameView;
import com.zijun.videocropliblib.widget.TimelineSeekBar;
import p788zk.C21270k;
import uk.C19096a;

/* JADX INFO: renamed from: vk.b */
/* JADX INFO: loaded from: classes5.dex */
public class C19540b extends AbstractC19539a {

    /* JADX INFO: renamed from: S */
    public static final AbstractC0901o.i f98047S = null;

    /* JADX INFO: renamed from: T */
    public static final SparseIntArray f98048T;

    /* JADX INFO: renamed from: Q */
    public final ConstraintLayout f98049Q;

    /* JADX INFO: renamed from: R */
    public long f98050R;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f98048T = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.toolbar_title, 2);
        sparseIntArray.put(R$id.video_container, 3);
        sparseIntArray.put(R$id.video_preview, 4);
        sparseIntArray.put(R$id.crop_frame_view, 5);
        sparseIntArray.put(R$id.loading_progress, 6);
        sparseIntArray.put(R$id.info_panel, 7);
        sparseIntArray.put(R$id.crop_area_text, 8);
        sparseIntArray.put(R$id.time_range_text, 9);
        sparseIntArray.put(R$id.timeline_container, 10);
        sparseIntArray.put(R$id.timeline_seekbar, 11);
        sparseIntArray.put(R$id.button_panel, 12);
        sparseIntArray.put(R$id.btn_reset, 13);
        sparseIntArray.put(R$id.btn_preview, 14);
        sparseIntArray.put(R$id.btn_confirm, 15);
    }

    public C19540b(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (Button) objArr[15], (Button) objArr[14], (Button) objArr[13], (LinearLayout) objArr[12], (TextView) objArr[8], (CropFrameView) objArr[5], (LinearLayout) objArr[7], (ProgressBar) objArr[6], (TextView) objArr[9], (LinearLayout) objArr[10], (TimelineSeekBar) objArr[11], (Toolbar) objArr[1], (TextView) objArr[2], (FrameLayout) objArr[3], (VideoView) objArr[4]);
        this.f98050R = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f98049Q = constraintLayout;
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
        if (C19096a.f96780a != i10) {
            return false;
        }
        mo93775O((C21270k) obj);
        return true;
    }

    @Override // p684vk.AbstractC19539a
    /* JADX INFO: renamed from: O */
    public void mo93775O(C21270k c21270k) {
        this.f98046P = c21270k;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f98050R = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f98050R != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f98050R = 2L;
        }
        m4545E();
    }

    public C19540b(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 16, f98047S, f98048T));
    }
}
