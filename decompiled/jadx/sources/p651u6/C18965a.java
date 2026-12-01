package p651u6;

import kotlin.jvm.internal.C15526s;
import p029b7.C1536q;
import p348g7.C13884g0;
import p490n6.C16410g0;

/* JADX INFO: renamed from: u6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18965a implements InterfaceC18967c<C16410g0> {
    @Override // p651u6.InterfaceC18967c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo92168a(C16410g0 c16410g0, C1536q c1536q) {
        if (!C15526s.m79938b(c16410g0.m82573c(), "android.resource")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c16410g0);
        sb2.append(':');
        sb2.append(C13884g0.m73652d(c1536q.m8121c().getResources().getConfiguration()));
        return sb2.toString();
    }
}
