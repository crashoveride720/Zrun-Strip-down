package p657ud;

import com.google.android.gms.internal.ads.uk3;
import java.util.Objects;

/* JADX INFO: renamed from: ud.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C19059h implements uk3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC19062k f96663a;

    public C19059h(RunnableC19062k runnableC19062k) {
        Objects.requireNonNull(runnableC19062k);
        this.f96663a = runnableC19062k;
    }

    @Override // com.google.android.gms.internal.ads.uk3
    /* JADX INFO: renamed from: a */
    public final void mo56617a(int i10, long j10, String str) {
        this.f96663a.m92414o().m56159f(i10, System.currentTimeMillis() - j10, str);
    }

    @Override // com.google.android.gms.internal.ads.uk3
    /* JADX INFO: renamed from: b */
    public final void mo56618b(int i10, long j10) {
        this.f96663a.m92414o().mo56155b(i10, System.currentTimeMillis() - j10);
    }
}
