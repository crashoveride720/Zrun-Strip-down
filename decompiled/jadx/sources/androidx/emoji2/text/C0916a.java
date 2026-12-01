package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p592r1.C17969e;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.emoji2.text.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0916a {

    /* JADX INFO: renamed from: androidx.emoji2.text.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final b f4014a;

        public a(b bVar) {
            this.f4014a = bVar == null ? m4658e() : bVar;
        }

        /* JADX INFO: renamed from: e */
        public static b m4658e() {
            return Build.VERSION.SDK_INT >= 28 ? new d() : new c();
        }

        /* JADX INFO: renamed from: a */
        public final C0918c.c m4659a(Context context, C17969e c17969e) {
            if (c17969e == null) {
                return null;
            }
            return new C0920e(context, c17969e);
        }

        /* JADX INFO: renamed from: b */
        public final List<List<byte[]>> m4660b(Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        /* JADX INFO: renamed from: c */
        public C0918c.c m4661c(Context context) {
            return m4659a(context, m4665h(context));
        }

        /* JADX INFO: renamed from: d */
        public final C17969e m4662d(ProviderInfo providerInfo, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new C17969e(str, str2, "emojicompat-emoji-font", m4660b(this.f4014a.mo4667b(packageManager, str2)));
        }

        /* JADX INFO: renamed from: f */
        public final boolean m4663f(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        public final ProviderInfo m4664g(PackageManager packageManager) {
            Iterator<ResolveInfo> it = this.f4014a.mo4668c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfoMo4666a = this.f4014a.mo4666a(it.next());
                if (m4663f(providerInfoMo4666a)) {
                    return providerInfoMo4666a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: h */
        public C17969e m4665h(Context context) {
            PackageManager packageManager = context.getPackageManager();
            C18595i.m90008h(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoM4664g = m4664g(packageManager);
            if (providerInfoM4664g == null) {
                return null;
            }
            try {
                return m4662d(providerInfoM4664g, packageManager);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public ProviderInfo mo4666a(ResolveInfo resolveInfo) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public Signature[] mo4667b(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        /* JADX INFO: renamed from: c */
        public List<ResolveInfo> mo4668c(PackageManager packageManager, Intent intent, int i10) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.a$c */
    public static class c extends b {
        @Override // androidx.emoji2.text.C0916a.b
        /* JADX INFO: renamed from: a */
        public ProviderInfo mo4666a(ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.C0916a.b
        /* JADX INFO: renamed from: c */
        public List<ResolveInfo> mo4668c(PackageManager packageManager, Intent intent, int i10) {
            return packageManager.queryIntentContentProviders(intent, i10);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.a$d */
    public static class d extends c {
        @Override // androidx.emoji2.text.C0916a.b
        /* JADX INFO: renamed from: b */
        public Signature[] mo4667b(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0920e m4657a(Context context) {
        return (C0920e) new a(null).m4661c(context);
    }
}
