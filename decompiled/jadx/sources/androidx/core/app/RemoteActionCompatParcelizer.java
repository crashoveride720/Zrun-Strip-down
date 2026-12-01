package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import p634t5.AbstractC18691b;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC18691b abstractC18691b) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f3676a = (IconCompat) abstractC18691b.m90754v(remoteActionCompat.f3676a, 1);
        remoteActionCompat.f3677b = abstractC18691b.m90744l(remoteActionCompat.f3677b, 2);
        remoteActionCompat.f3678c = abstractC18691b.m90744l(remoteActionCompat.f3678c, 3);
        remoteActionCompat.f3679d = (PendingIntent) abstractC18691b.m90750r(remoteActionCompat.f3679d, 4);
        remoteActionCompat.f3680e = abstractC18691b.m90740h(remoteActionCompat.f3680e, 5);
        remoteActionCompat.f3681f = abstractC18691b.m90740h(remoteActionCompat.f3681f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC18691b abstractC18691b) {
        abstractC18691b.m90756x(false, false);
        abstractC18691b.m90731M(remoteActionCompat.f3676a, 1);
        abstractC18691b.m90722D(remoteActionCompat.f3677b, 2);
        abstractC18691b.m90722D(remoteActionCompat.f3678c, 3);
        abstractC18691b.m90726H(remoteActionCompat.f3679d, 4);
        abstractC18691b.m90758z(remoteActionCompat.f3680e, 5);
        abstractC18691b.m90758z(remoteActionCompat.f3681f, 6);
    }
}
