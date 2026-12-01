package p781zd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: renamed from: zd.z1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21223z1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21148d2 f102954a;

    public /* synthetic */ C21223z1(C21148d2 c21148d2, byte[] bArr) {
        Objects.requireNonNull(c21148d2);
        this.f102954a = c21148d2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (Objects.equals(intent.getAction(), "android.intent.action.USER_PRESENT")) {
            this.f102954a.m98858X(true);
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.f102954a.m98858X(false);
        }
    }
}
