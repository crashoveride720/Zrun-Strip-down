package com.google.android.gms.internal.ads;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class c34 {

    /* JADX INFO: renamed from: a */
    public static final ClipData f45061a = ClipData.newIntent("", new Intent());

    /* JADX INFO: renamed from: a */
    public static PendingIntent m47571a(Context context, int i10, Intent intent, int i11, int i12) {
        return PendingIntent.getActivity(context, 0, m47573c(intent, 201326592, 0), 201326592);
    }

    /* JADX INFO: renamed from: b */
    public static PendingIntent m47572b(Context context, int i10, Intent intent, int i11, int i12) {
        return PendingIntent.getService(context, 0, m47573c(intent, 1140850688, 0), 1140850688);
    }

    /* JADX INFO: renamed from: c */
    public static Intent m47573c(Intent intent, int i10, int i11) {
        g64.m49631b((i10 & 88) == 0, "Cannot set any dangerous parts of intent to be mutable.");
        g64.m49631b((i10 & 1) == 0 || m47574d(0, 3), "Cannot use Intent.FILL_IN_ACTION unless the action is marked as mutable.");
        g64.m49631b((i10 & 2) == 0 || m47574d(0, 5), "Cannot use Intent.FILL_IN_DATA unless the data is marked as mutable.");
        g64.m49631b((i10 & 4) == 0 || m47574d(0, 9), "Cannot use Intent.FILL_IN_CATEGORIES unless the category is marked as mutable.");
        g64.m49631b((i10 & 128) == 0 || m47574d(0, 17), "Cannot use Intent.FILL_IN_CLIP_DATA unless the clip data is marked as mutable.");
        g64.m49631b(intent.getComponent() != null, "Must set component on Intent.");
        if (m47574d(0, 1)) {
            g64.m49631b(!m47574d(i10, 67108864), "Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE is set.");
        } else {
            g64.m49631b(m47574d(i10, 67108864), "Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if no parts of intent are mutable.");
        }
        Intent intent2 = new Intent(intent);
        if (!m47574d(i10, 67108864)) {
            if (intent2.getPackage() == null) {
                intent2.setPackage(intent2.getComponent().getPackageName());
            }
            if (!m47574d(0, 3) && intent2.getAction() == null) {
                intent2.setAction("");
            }
            if (!m47574d(0, 9) && intent2.getCategories() == null) {
                intent2.addCategory("");
            }
            if (!m47574d(0, 5) && intent2.getData() == null) {
                intent2.setDataAndType(Uri.EMPTY, "*/*");
            }
            if (!m47574d(0, 17) && intent2.getClipData() == null) {
                intent2.setClipData(f45061a);
            }
        }
        return intent2;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m47574d(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
