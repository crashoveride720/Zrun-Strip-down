package p403j2;

import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: j2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C14719a extends AbstractC14731m {

    /* JADX INFO: renamed from: b */
    public final String f80324b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14719a(Fragment fragment, String str) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        fragment.getClass();
        str.getClass();
        this.f80324b = str;
    }
}
