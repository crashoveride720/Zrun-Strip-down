package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AbstractC1035j;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: com.blankj.utilcode.util.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C8196h {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    public static Application f39716a;

    /* JADX INFO: renamed from: com.blankj.utilcode.util.h$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public void mo43353a(Activity activity) {
        }

        /* JADX INFO: renamed from: b */
        public void m43471b(Activity activity) {
        }

        /* JADX INFO: renamed from: c */
        public void m43472c(Activity activity) {
        }

        /* JADX INFO: renamed from: d */
        public void m43473d(Activity activity) {
        }

        /* JADX INFO: renamed from: e */
        public void m43474e(Activity activity) {
        }

        /* JADX INFO: renamed from: f */
        public void m43475f(Activity activity) {
        }

        /* JADX INFO: renamed from: g */
        public void m43476g(Activity activity, AbstractC1035j.a aVar) {
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.h$b */
    public interface b<T> {
        void accept(T t10);
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.h$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void m43477a(Activity activity);

        /* JADX INFO: renamed from: b */
        void m43478b(Activity activity);
    }

    /* JADX INFO: renamed from: a */
    public static Application m43469a() {
        Application application = f39716a;
        if (application != null) {
            return application;
        }
        m43470b(C8198j.m43520j());
        if (f39716a == null) {
            C3582i.m15514a("reflect failed.");
            return null;
        }
        Log.i("Utils", C8198j.m43521k() + " reflect app success.");
        return f39716a;
    }

    /* JADX INFO: renamed from: b */
    public static void m43470b(Application application) {
        if (application == null) {
            Log.e("Utils", "app is null.");
            return;
        }
        Application application2 = f39716a;
        if (application2 == null) {
            f39716a = application;
            C8198j.m43529s(application);
            C8198j.m43503B();
        } else {
            if (application2.equals(application)) {
                return;
            }
            C8198j.m43508G(f39716a);
            f39716a = application;
            C8198j.m43529s(application);
        }
    }
}
