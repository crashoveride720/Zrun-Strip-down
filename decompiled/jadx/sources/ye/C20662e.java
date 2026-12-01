package ye;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.jieli.component.utils.SystemUtil;

/* JADX INFO: renamed from: ye.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C20662e {

    /* JADX INFO: renamed from: a */
    public static final int f101532a;

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    static {
        int i10 = Build.VERSION.SDK_INT;
        int i11 = SystemUtil.FLAG_MUTABLE;
        if (i10 < 31) {
            if (i10 >= 30) {
                String str = Build.VERSION.CODENAME;
                if (str.length() != 1 || str.charAt(0) < 'S' || str.charAt(0) > 'Z') {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
        }
        f101532a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static PendingIntent m97263a(Context context, int i10, Intent intent, int i11) {
        return PendingIntent.getActivity(context, i10, intent, i11);
    }
}
