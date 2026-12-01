package p432k7;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p676v7.C19239x;

/* JADX INFO: renamed from: k7.b */
/* JADX INFO: loaded from: classes.dex */
public class C15246b {

    /* JADX INFO: renamed from: a */
    public final List<C15265u> f82404a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m78903a(C15265u c15265u) {
        this.f82404a.add(c15265u);
    }

    /* JADX INFO: renamed from: b */
    public void m78904b(Path path) {
        for (int size = this.f82404a.size() - 1; size >= 0; size--) {
            C19239x.m92868b(path, this.f82404a.get(size));
        }
    }
}
