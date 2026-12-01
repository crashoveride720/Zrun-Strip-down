package p403j2;

import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: j2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C14733o extends AbstractC14731m {

    /* JADX INFO: renamed from: b */
    public final Fragment f80349b;

    /* JADX INFO: renamed from: c */
    public final int f80350c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14733o(Fragment fragment, Fragment fragment2, int i10) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + fragment2 + " via container with ID " + i10 + " without using parent's childFragmentManager");
        fragment.getClass();
        fragment2.getClass();
        this.f80349b = fragment2;
        this.f80350c = i10;
    }
}
