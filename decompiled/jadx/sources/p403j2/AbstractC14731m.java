package p403j2;

import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: j2.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14731m extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final Fragment f80347a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC14731m(Fragment fragment, String str) {
        super(str);
        fragment.getClass();
        this.f80347a = fragment;
    }

    /* JADX INFO: renamed from: a */
    public final Fragment m76458a() {
        return this.f80347a;
    }
}
