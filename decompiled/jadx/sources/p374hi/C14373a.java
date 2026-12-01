package p374hi;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: hi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C14373a extends AbstractC14374b {

    /* JADX INFO: renamed from: v */
    public final float f79069v;

    public C14373a(RecyclerView.AbstractC1126h abstractC1126h, float f10) {
        super(abstractC1126h);
        this.f79069v = f10;
    }

    @Override // p374hi.AbstractC14374b
    /* JADX INFO: renamed from: b */
    public Animator[] mo75153b(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "alpha", this.f79069v, 1.0f)};
    }

    public C14373a(RecyclerView.AbstractC1126h abstractC1126h) {
        this(abstractC1126h, LlmConfig.TEMPERATURE_MIN);
    }
}
