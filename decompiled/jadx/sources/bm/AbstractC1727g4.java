package bm;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.databinding.AbstractC0901o;
import com.zijun.zrun.p266ui.video.edit.widget.CircleReferenceOverlay;
import com.zijun.zrun.p266ui.video.edit.widget.ScalableVideoContainer;
import com.zijun.zrun.p266ui.video.edit.widget.VideoTimelineView;
import p500nn.C16555j;

/* JADX INFO: renamed from: bm.g4 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1727g4 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final LinearLayout f7941A;

    /* JADX INFO: renamed from: B */
    public final TextView f7942B;

    /* JADX INFO: renamed from: C */
    public final TextView f7943C;

    /* JADX INFO: renamed from: D */
    public final ImageButton f7944D;

    /* JADX INFO: renamed from: E */
    public final CircleReferenceOverlay f7945E;

    /* JADX INFO: renamed from: F */
    public final TextView f7946F;

    /* JADX INFO: renamed from: G */
    public final ProgressBar f7947G;

    /* JADX INFO: renamed from: H */
    public final ScalableVideoContainer f7948H;

    /* JADX INFO: renamed from: I */
    public final TextView f7949I;

    /* JADX INFO: renamed from: J */
    public final AbstractC1939w3 f7950J;

    /* JADX INFO: renamed from: K */
    public final FrameLayout f7951K;

    /* JADX INFO: renamed from: L */
    public final VideoTimelineView f7952L;

    /* JADX INFO: renamed from: M */
    public final VideoView f7953M;

    /* JADX INFO: renamed from: N */
    public C16555j f7954N;

    public AbstractC1727g4(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView, TextView textView2, ImageButton imageButton, CircleReferenceOverlay circleReferenceOverlay, TextView textView3, ProgressBar progressBar, ScalableVideoContainer scalableVideoContainer, TextView textView4, AbstractC1939w3 abstractC1939w3, FrameLayout frameLayout, VideoTimelineView videoTimelineView, VideoView videoView) {
        super(obj, view, i10);
        this.f7941A = linearLayout;
        this.f7942B = textView;
        this.f7943C = textView2;
        this.f7944D = imageButton;
        this.f7945E = circleReferenceOverlay;
        this.f7946F = textView3;
        this.f7947G = progressBar;
        this.f7948H = scalableVideoContainer;
        this.f7949I = textView4;
        this.f7950J = abstractC1939w3;
        this.f7951K = frameLayout;
        this.f7952L = videoTimelineView;
        this.f7953M = videoView;
    }

    /* JADX INFO: renamed from: O */
    public abstract void mo8393O(C16555j c16555j);
}
