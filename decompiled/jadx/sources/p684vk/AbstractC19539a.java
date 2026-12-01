package p684vk;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.AbstractC0901o;
import com.zijun.videocropliblib.widget.CropFrameView;
import com.zijun.videocropliblib.widget.TimelineSeekBar;
import p788zk.C21270k;

/* JADX INFO: renamed from: vk.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC19539a extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final Button f98031A;

    /* JADX INFO: renamed from: B */
    public final Button f98032B;

    /* JADX INFO: renamed from: C */
    public final Button f98033C;

    /* JADX INFO: renamed from: D */
    public final LinearLayout f98034D;

    /* JADX INFO: renamed from: E */
    public final TextView f98035E;

    /* JADX INFO: renamed from: F */
    public final CropFrameView f98036F;

    /* JADX INFO: renamed from: G */
    public final LinearLayout f98037G;

    /* JADX INFO: renamed from: H */
    public final ProgressBar f98038H;

    /* JADX INFO: renamed from: I */
    public final TextView f98039I;

    /* JADX INFO: renamed from: J */
    public final LinearLayout f98040J;

    /* JADX INFO: renamed from: K */
    public final TimelineSeekBar f98041K;

    /* JADX INFO: renamed from: L */
    public final Toolbar f98042L;

    /* JADX INFO: renamed from: M */
    public final TextView f98043M;

    /* JADX INFO: renamed from: N */
    public final FrameLayout f98044N;

    /* JADX INFO: renamed from: O */
    public final VideoView f98045O;

    /* JADX INFO: renamed from: P */
    public C21270k f98046P;

    public AbstractC19539a(Object obj, View view, int i10, Button button, Button button2, Button button3, LinearLayout linearLayout, TextView textView, CropFrameView cropFrameView, LinearLayout linearLayout2, ProgressBar progressBar, TextView textView2, LinearLayout linearLayout3, TimelineSeekBar timelineSeekBar, Toolbar toolbar, TextView textView3, FrameLayout frameLayout, VideoView videoView) {
        super(obj, view, i10);
        this.f98031A = button;
        this.f98032B = button2;
        this.f98033C = button3;
        this.f98034D = linearLayout;
        this.f98035E = textView;
        this.f98036F = cropFrameView;
        this.f98037G = linearLayout2;
        this.f98038H = progressBar;
        this.f98039I = textView2;
        this.f98040J = linearLayout3;
        this.f98041K = timelineSeekBar;
        this.f98042L = toolbar;
        this.f98043M = textView3;
        this.f98044N = frameLayout;
        this.f98045O = videoView;
    }

    /* JADX INFO: renamed from: O */
    public abstract void mo93775O(C21270k c21270k);
}
