package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import com.google.android.gms.common.internal.C8690k;
import com.hjq.permissions.Permission;
import java.util.concurrent.Callable;
import p641te.C18881c;
import p781zd.C21147d1;

/* JADX INFO: loaded from: classes4.dex */
public final class h30 {

    /* JADX INFO: renamed from: a */
    public final Context f49076a;

    public h30(Context context) {
        C8690k.m45798j(context, "Context can not be null");
        this.f49076a = context;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m50151a() {
        Context context = this.f49076a;
        return ((Boolean) C21147d1.m98796a(context, new Callable() { // from class: com.google.android.gms.internal.ads.g30
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return Boolean.valueOf("mounted".equals(Environment.getExternalStorageState()));
            }
        })).booleanValue() && C18881c.m91789a(context).m91782a(Permission.WRITE_EXTERNAL_STORAGE) == 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m50152b() {
        return m50153c(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m50153c(Intent intent) {
        C8690k.m45798j(intent, "Intent can not be null");
        return !this.f49076a.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }
}
