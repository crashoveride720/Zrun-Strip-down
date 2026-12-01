package p382i1;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import com.hjq.permissions.Permission;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p402j1.C14715a;

/* JADX INFO: renamed from: i1.c */
/* JADX INFO: loaded from: classes.dex */
public class C14437c extends C14715a {

    /* JADX INFO: renamed from: i1.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m75385a(Activity activity) {
            activity.finishAfterTransition();
        }

        /* JADX INFO: renamed from: b */
        public static void m75386b(Activity activity) {
            activity.postponeEnterTransition();
        }

        /* JADX INFO: renamed from: c */
        public static void m75387c(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        /* JADX INFO: renamed from: d */
        public static void m75388d(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        /* JADX INFO: renamed from: e */
        public static void m75389e(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: renamed from: i1.c$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m75390a(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        /* JADX INFO: renamed from: b */
        public static void m75391b(Activity activity, String[] strArr, int i10) {
            activity.requestPermissions(strArr, i10);
        }

        /* JADX INFO: renamed from: c */
        public static boolean m75392c(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: renamed from: i1.c$c */
    public static class c {
        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: a */
        public static boolean m75393a(Activity activity, String str) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    /* JADX INFO: renamed from: i1.c$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static boolean m75394a(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: renamed from: i1.c$e */
    public interface e {
        void validateRequestPermissionsRequestCode(int i10);
    }

    /* JADX INFO: renamed from: i1.c$f */
    public static class f extends SharedElementCallback {

        /* JADX INFO: renamed from: a */
        public final AbstractC14459y f79260a;

        public f(AbstractC14459y abstractC14459y) {
            this.f79260a = abstractC14459y;
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f79260a.m75576b(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f79260a.m75577c(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.f79260a.m75578d(list, map);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> list) {
            this.f79260a.m75579e(list);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.f79260a.m75580f(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.f79260a.m75581g(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementsArrived(List<String> list, List<View> list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.f79260a.m75582h(list, list2, new AbstractC14459y.a() { // from class: i1.d
                @Override // p382i1.AbstractC14459y.a
                public final void onSharedElementsReady() {
                    C14437c.b.m75390a(onSharedElementsReadyListener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m75373l(Activity activity) {
        if (activity.isFinishing() || C14440f.m75404i(activity)) {
            return;
        }
        activity.recreate();
    }

    /* JADX INFO: renamed from: m */
    public static void m75374m(Activity activity) {
        activity.finishAffinity();
    }

    /* JADX INFO: renamed from: n */
    public static void m75375n(Activity activity) {
        a.m75385a(activity);
    }

    /* JADX INFO: renamed from: o */
    public static void m75376o(Activity activity) {
        a.m75386b(activity);
    }

    /* JADX INFO: renamed from: p */
    public static void m75377p(final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: i1.b
                @Override // java.lang.Runnable
                public final void run() {
                    C14437c.m75373l(activity);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public static void m75378q(Activity activity, String[] strArr, int i10) {
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (TextUtils.isEmpty(strArr[i11])) {
                C14435a.m75372a("Permission request for permissions ", Arrays.toString(strArr), " must not contain null or empty values");
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i11], Permission.POST_NOTIFICATIONS)) {
                hashSet.add(Integer.valueOf(i11));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i12 = 0;
            for (int i13 = 0; i13 < strArr.length; i13++) {
                if (!hashSet.contains(Integer.valueOf(i13))) {
                    strArr2[i12] = strArr[i13];
                    i12++;
                }
            }
        }
        if (activity instanceof e) {
            ((e) activity).validateRequestPermissionsRequestCode(i10);
        }
        b.m75391b(activity, strArr, i10);
    }

    /* JADX INFO: renamed from: r */
    public static void m75379r(Activity activity, AbstractC14459y abstractC14459y) {
        a.m75387c(activity, abstractC14459y != null ? new f(abstractC14459y) : null);
    }

    /* JADX INFO: renamed from: s */
    public static void m75380s(Activity activity, AbstractC14459y abstractC14459y) {
        a.m75388d(activity, abstractC14459y != null ? new f(abstractC14459y) : null);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m75381t(Activity activity, String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33 && TextUtils.equals(Permission.POST_NOTIFICATIONS, str)) {
            return false;
        }
        if (i10 >= 32) {
            return d.m75394a(activity, str);
        }
        return i10 == 31 ? c.m75393a(activity, str) : b.m75392c(activity, str);
    }

    /* JADX INFO: renamed from: u */
    public static void m75382u(Activity activity, Intent intent, int i10, Bundle bundle) {
        activity.startActivityForResult(intent, i10, bundle);
    }

    /* JADX INFO: renamed from: v */
    public static void m75383v(Activity activity, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        activity.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    /* JADX INFO: renamed from: w */
    public static void m75384w(Activity activity) {
        a.m75389e(activity);
    }
}
