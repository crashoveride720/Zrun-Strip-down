package p403j2;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: j2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C14732n extends AbstractC14731m {

    /* JADX INFO: renamed from: b */
    public final ViewGroup f80348b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14732n(Fragment fragment, ViewGroup viewGroup) {
        super(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
        fragment.getClass();
        viewGroup.getClass();
        this.f80348b = viewGroup;
    }
}
