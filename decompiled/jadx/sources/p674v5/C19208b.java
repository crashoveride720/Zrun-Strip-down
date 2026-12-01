package p674v5;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.C0762c1;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: v5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C19208b extends RecyclerView.AbstractC1122d0 {
    public C19208b(FrameLayout frameLayout) {
        super(frameLayout);
    }

    /* JADX INFO: renamed from: a */
    public static C19208b m92765a(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(C0762c1.m4012l());
        frameLayout.setSaveEnabled(false);
        return new C19208b(frameLayout);
    }

    /* JADX INFO: renamed from: j */
    public FrameLayout m92766j() {
        return (FrameLayout) this.itemView;
    }
}
