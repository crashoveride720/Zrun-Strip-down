package p675v6;

import android.content.Context;
import android.content.res.Resources;
import p029b7.C1536q;
import p490n6.C16410g0;
import p490n6.C16414i0;

/* JADX INFO: renamed from: v6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C19214e implements InterfaceC19212c<Integer, C16410g0> {
    @Override // p675v6.InterfaceC19212c
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ C16410g0 mo92767a(Integer num, C1536q c1536q) {
        return m92772c(num.intValue(), c1536q);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m92771b(int i10, Context context) {
        try {
            return context.getResources().getResourceEntryName(i10) != null;
        } catch (Resources.NotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public C16410g0 m92772c(int i10, C1536q c1536q) {
        if (!m92771b(i10, c1536q.m8121c())) {
            return null;
        }
        return C16414i0.m82611j("android.resource://" + c1536q.m8121c().getPackageName() + '/' + i10, null, 1, null);
    }
}
