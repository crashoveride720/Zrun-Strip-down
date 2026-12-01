package p374hi;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: hi.c */
/* JADX INFO: loaded from: classes2.dex */
public class C14375c extends AbstractC14374b {
    public C14375c(RecyclerView.AbstractC1126h abstractC1126h) {
        super(abstractC1126h);
    }

    @Override // p374hi.AbstractC14374b
    /* JADX INFO: renamed from: b */
    public Animator[] mo75153b(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "translationY", view.getMeasuredHeight(), LlmConfig.TEMPERATURE_MIN)};
    }
}
