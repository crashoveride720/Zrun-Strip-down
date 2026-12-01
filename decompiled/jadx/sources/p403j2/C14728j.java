package p403j2;

import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: j2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C14728j extends AbstractC14730l {

    /* JADX INFO: renamed from: b */
    public final Fragment f80344b;

    /* JADX INFO: renamed from: c */
    public final int f80345c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14728j(Fragment fragment, Fragment fragment2, int i10) {
        super(fragment, "Attempting to set target fragment " + fragment2 + " with request code " + i10 + " for fragment " + fragment);
        fragment.getClass();
        fragment2.getClass();
        this.f80344b = fragment2;
        this.f80345c = i10;
    }
}
