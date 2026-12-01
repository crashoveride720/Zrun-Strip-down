package p781zd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: renamed from: zd.h1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21163h1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21167i1 f102817a;

    public C21163h1(C21167i1 c21167i1) {
        Objects.requireNonNull(c21167i1);
        this.f102817a = c21167i1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f102817a.m98880d(context, intent);
    }
}
