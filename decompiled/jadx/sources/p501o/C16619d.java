package p501o;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import p402j1.C14715a;
import p490n6.C16412h0;

/* JADX INFO: renamed from: o.d */
/* JADX INFO: loaded from: classes.dex */
public final class C16619d {

    /* JADX INFO: renamed from: a */
    public final Intent f86409a;

    /* JADX INFO: renamed from: b */
    public final Bundle f86410b;

    /* JADX INFO: renamed from: o.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static ActivityOptions m83283a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: renamed from: o.d$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static String m83284a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: o.d$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static void m83285a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    public C16619d(Intent intent, Bundle bundle) {
        this.f86409a = intent;
        this.f86410b = bundle;
    }

    /* JADX INFO: renamed from: a */
    public void m83282a(Context context, Uri uri) {
        this.f86409a.setData(uri);
        C14715a.m76429j(context, this.f86409a, this.f86410b);
    }

    /* JADX INFO: renamed from: o.d$d */
    public static final class d {

        /* JADX INFO: renamed from: c */
        public ArrayList<Bundle> f86413c;

        /* JADX INFO: renamed from: d */
        public ActivityOptions f86414d;

        /* JADX INFO: renamed from: e */
        public ArrayList<Bundle> f86415e;

        /* JADX INFO: renamed from: f */
        public SparseArray<Bundle> f86416f;

        /* JADX INFO: renamed from: g */
        public Bundle f86417g;

        /* JADX INFO: renamed from: j */
        public boolean f86420j;

        /* JADX INFO: renamed from: a */
        public final Intent f86411a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b */
        public final C16616a.a f86412b = new C16616a.a();

        /* JADX INFO: renamed from: h */
        public int f86418h = 0;

        /* JADX INFO: renamed from: i */
        public boolean f86419i = true;

        public d(C16621f c16621f) {
            if (c16621f != null) {
                m83291f(c16621f);
            }
        }

        /* JADX INFO: renamed from: a */
        public C16619d m83286a() {
            if (!this.f86411a.hasExtra("android.support.customtabs.extra.SESSION")) {
                m83292g(null, null);
            }
            ArrayList<Bundle> arrayList = this.f86413c;
            if (arrayList != null) {
                this.f86411a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f86415e;
            if (arrayList2 != null) {
                this.f86411a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f86411a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f86419i);
            this.f86411a.putExtras(this.f86412b.m83270a().m83269a());
            Bundle bundle = this.f86417g;
            if (bundle != null) {
                this.f86411a.putExtras(bundle);
            }
            if (this.f86416f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f86416f);
                this.f86411a.putExtras(bundle2);
            }
            this.f86411a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f86418h);
            m83288c();
            if (Build.VERSION.SDK_INT >= 34) {
                m83293h();
            }
            ActivityOptions activityOptions = this.f86414d;
            return new C16619d(this.f86411a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        /* JADX INFO: renamed from: b */
        public d m83287b(int i10) {
            if (i10 < 0 || i10 > 2) {
                C16412h0.m82600a("Invalid value for the position argument");
                return null;
            }
            this.f86411a.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final void m83288c() {
            String strM83284a = b.m83284a();
            if (TextUtils.isEmpty(strM83284a)) {
                return;
            }
            Bundle bundleExtra = this.f86411a.hasExtra("com.android.browser.headers") ? this.f86411a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strM83284a);
            this.f86411a.putExtra("com.android.browser.headers", bundleExtra);
        }

        /* JADX INFO: renamed from: d */
        public d m83289d(int i10) {
            return m83290e(i10, 0);
        }

        /* JADX INFO: renamed from: e */
        public d m83290e(int i10, int i11) {
            if (i10 <= 0) {
                C16412h0.m82600a("Invalid value for the initialHeightPx argument");
                return null;
            }
            if (i11 < 0 || i11 > 2) {
                C16412h0.m82600a("Invalid value for the activityHeightResizeBehavior argument");
                return null;
            }
            this.f86411a.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i10);
            this.f86411a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", i11);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public d m83291f(C16621f c16621f) {
            this.f86411a.setPackage(c16621f.m83299e().getPackageName());
            m83292g(c16621f.m83298d(), c16621f.m83300f());
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final void m83292g(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f86411a.putExtras(bundle);
        }

        /* JADX INFO: renamed from: h */
        public final void m83293h() {
            if (this.f86414d == null) {
                this.f86414d = a.m83283a();
            }
            c.m83285a(this.f86414d, this.f86420j);
        }

        public d() {
        }
    }
}
