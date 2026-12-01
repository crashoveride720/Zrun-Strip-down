package p501o;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import java.util.ArrayList;
import java.util.List;
import p037c.InterfaceC2065a;
import p037c.InterfaceC2066b;

/* JADX INFO: renamed from: o.c */
/* JADX INFO: loaded from: classes.dex */
public class C16618c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2066b f86370a;

    /* JADX INFO: renamed from: b */
    public final ComponentName f86371b;

    /* JADX INFO: renamed from: c */
    public final Context f86372c;

    /* JADX INFO: renamed from: o.c$a */
    public class a extends InterfaceC2065a.a {

        /* JADX INFO: renamed from: a */
        public Handler f86373a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16617b f86374b;

        /* JADX INFO: renamed from: o.c$a$a, reason: collision with other inner class name */
        public class RunnableC21747a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Bundle f86376a;

            public RunnableC21747a(Bundle bundle) {
                this.f86376a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.m83273j(this.f86376a);
            }
        }

        /* JADX INFO: renamed from: o.c$a$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f86378a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Bundle f86379b;

            public b(int i10, Bundle bundle) {
                this.f86378a = i10;
                this.f86379b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.mo48530g(this.f86378a, this.f86379b);
            }
        }

        /* JADX INFO: renamed from: o.c$a$c */
        public class c implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f86381a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Bundle f86382b;

            public c(String str, Bundle bundle) {
                this.f86381a = str;
                this.f86382b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.mo48526a(this.f86381a, this.f86382b);
            }
        }

        /* JADX INFO: renamed from: o.c$a$d */
        public class d implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Bundle f86384a;

            public d(Bundle bundle) {
                this.f86384a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.mo48529e(this.f86384a);
            }
        }

        /* JADX INFO: renamed from: o.c$a$e */
        public class e implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f86386a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Bundle f86387b;

            public e(String str, Bundle bundle) {
                this.f86386a = str;
                this.f86387b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.mo48531h(this.f86386a, this.f86387b);
            }
        }

        /* JADX INFO: renamed from: o.c$a$f */
        public class f implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f86389a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Uri f86390b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ boolean f86391c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Bundle f86392d;

            public f(int i10, Uri uri, boolean z10, Bundle bundle) {
                this.f86389a = i10;
                this.f86390b = uri;
                this.f86391c = z10;
                this.f86392d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.mo48532i(this.f86389a, this.f86390b, this.f86391c, this.f86392d);
            }
        }

        /* JADX INFO: renamed from: o.c$a$g */
        public class g implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f86394a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f86395b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Bundle f86396c;

            public g(int i10, int i11, Bundle bundle) {
                this.f86394a = i10;
                this.f86395b = i11;
                this.f86396c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.mo48528d(this.f86394a, this.f86395b, this.f86396c);
            }
        }

        /* JADX INFO: renamed from: o.c$a$h */
        public class h implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Bundle f86398a;

            public h(Bundle bundle) {
                this.f86398a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.m83274k(this.f86398a);
            }
        }

        /* JADX INFO: renamed from: o.c$a$i */
        public class i implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f86400a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f86401b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ int f86402c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ int f86403d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f86404e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ Bundle f86405f;

            public i(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
                this.f86400a = i10;
                this.f86401b = i11;
                this.f86402c = i12;
                this.f86403d = i13;
                this.f86404e = i14;
                this.f86405f = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.m83271c(this.f86400a, this.f86401b, this.f86402c, this.f86403d, this.f86404e, this.f86405f);
            }
        }

        /* JADX INFO: renamed from: o.c$a$j */
        public class j implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Bundle f86407a;

            public j(Bundle bundle) {
                this.f86407a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f86374b.m83272f(this.f86407a);
            }
        }

        public a(C16617b c16617b) {
            this.f86374b = c16617b;
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: H1 */
        public Bundle mo8807H1(String str, Bundle bundle) throws RemoteException {
            C16617b c16617b = this.f86374b;
            if (c16617b == null) {
                return null;
            }
            return c16617b.mo48527b(str, bundle);
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: H2 */
        public void mo8808H2(String str, Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new c(str, bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: I5 */
        public void mo8809I5(String str, Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new e(str, bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: J4 */
        public void mo8810J4(Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new j(bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: K5 */
        public void mo8811K5(Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new d(bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: N4 */
        public void mo8812N4(Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new RunnableC21747a(bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: N5 */
        public void mo8813N5(int i10, Uri uri, boolean z10, Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new f(i10, uri, z10, bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: P2 */
        public void mo8814P2(Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new h(bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: V4 */
        public void mo8815V4(int i10, int i11, Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new g(i10, i11, bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: l1 */
        public void mo8816l1(int i10, int i11, int i12, int i13, int i14, Bundle bundle) throws RemoteException {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new i(i10, i11, i12, i13, i14, bundle));
        }

        @Override // p037c.InterfaceC2065a
        /* JADX INFO: renamed from: r5 */
        public void mo8817r5(int i10, Bundle bundle) {
            if (this.f86374b == null) {
                return;
            }
            this.f86373a.post(new b(i10, bundle));
        }
    }

    public C16618c(InterfaceC2066b interfaceC2066b, ComponentName componentName, Context context) {
        this.f86370a = interfaceC2066b;
        this.f86371b = componentName;
        this.f86372c = context;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83275a(Context context, String str, AbstractServiceConnectionC16620e abstractServiceConnectionC16620e) {
        abstractServiceConnectionC16620e.m83294b(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, abstractServiceConnectionC16620e, 33);
    }

    /* JADX INFO: renamed from: c */
    public static String m83276c(Context context, List<String> list) {
        return m83277d(context, list, false);
    }

    /* JADX INFO: renamed from: d */
    public static String m83277d(Context context, List<String> list, boolean z10) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList<>() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(BNWebViewClient.URL_HTTP_PREFIX));
        if (!z10 && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2065a.a m83278b(C16617b c16617b) {
        return new a(c16617b);
    }

    /* JADX INFO: renamed from: e */
    public C16621f m83279e(C16617b c16617b) {
        return m83280f(c16617b, null);
    }

    /* JADX INFO: renamed from: f */
    public final C16621f m83280f(C16617b c16617b, PendingIntent pendingIntent) {
        boolean zMo8823E1;
        InterfaceC2065a.a aVarM83278b = m83278b(c16617b);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zMo8823E1 = this.f86370a.mo8822C0(aVarM83278b, bundle);
            } else {
                zMo8823E1 = this.f86370a.mo8823E1(aVarM83278b);
            }
            if (zMo8823E1) {
                return new C16621f(this.f86370a, aVarM83278b, this.f86371b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m83281g(long j10) {
        try {
            return this.f86370a.mo8824E4(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
