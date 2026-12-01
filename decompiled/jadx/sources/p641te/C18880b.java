package p641te;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Process;
import p630t1.C18590d;
import se.C18476o;

/* JADX INFO: renamed from: te.b */
/* JADX INFO: loaded from: classes3.dex */
public class C18880b {

    /* JADX INFO: renamed from: a */
    public final Context f95979a;

    public C18880b(Context context) {
        this.f95979a = context;
    }

    /* JADX INFO: renamed from: a */
    public int m91782a(String str) {
        return this.f95979a.checkCallingOrSelfPermission(str);
    }

    /* JADX INFO: renamed from: b */
    public int m91783b(String str, String str2) {
        return this.f95979a.getPackageManager().checkPermission(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public ApplicationInfo m91784c(String str, int i10) throws PackageManager.NameNotFoundException {
        return this.f95979a.getPackageManager().getApplicationInfo(str, i10);
    }

    /* JADX INFO: renamed from: d */
    public CharSequence m91785d(String str) throws PackageManager.NameNotFoundException {
        Context context = this.f95979a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    /* JADX INFO: renamed from: e */
    public C18590d<CharSequence, Drawable> m91786e(String str) throws PackageManager.NameNotFoundException {
        Context context = this.f95979a;
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
        return C18590d.m89998a(context.getPackageManager().getApplicationLabel(applicationInfo), context.getPackageManager().getApplicationIcon(applicationInfo));
    }

    /* JADX INFO: renamed from: f */
    public PackageInfo m91787f(String str, int i10) throws PackageManager.NameNotFoundException {
        return this.f95979a.getPackageManager().getPackageInfo(str, i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m91788g() {
        if (Binder.getCallingUid() == Process.myUid()) {
            return C18879a.m91781a(this.f95979a);
        }
        if (!C18476o.m89658c()) {
            return false;
        }
        Context context = this.f95979a;
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }
}
