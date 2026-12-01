package p622s6;

import android.os.Build;
import p348g7.InterfaceC13883g;
import p508o6.InterfaceC16670j;
import p597r6.C18004g;
import p597r6.C18009l;

/* JADX INFO: renamed from: s6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18406c implements InterfaceC13883g {
    @Override // p348g7.InterfaceC13883g
    /* JADX INFO: renamed from: b */
    public InterfaceC16670j.a mo73648b() {
        return Build.VERSION.SDK_INT >= 28 ? new C18004g.a(false, 1, null) : new C18009l.a(false, 1, null);
    }
}
