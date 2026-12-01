package p403j2;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: j2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C14722d extends AbstractC14731m {

    /* JADX INFO: renamed from: b */
    public final ViewGroup f80343b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14722d(Fragment fragment, ViewGroup viewGroup) {
        super(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + viewGroup);
        fragment.getClass();
        this.f80343b = viewGroup;
    }
}
