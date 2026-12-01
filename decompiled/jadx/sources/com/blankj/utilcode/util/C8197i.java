package com.blankj.utilcode.util;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import androidx.lifecycle.AbstractC1035j;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.blankj.utilcode.util.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C8197i implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: g */
    public static final C8197i f39717g = new C8197i();

    /* JADX INFO: renamed from: h */
    public static final Activity f39718h = new Activity();

    /* JADX INFO: renamed from: a */
    public final LinkedList<Activity> f39719a = new LinkedList<>();

    /* JADX INFO: renamed from: b */
    public final List<C8196h.c> f39720b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    public final Map<Activity, List<C8196h.a>> f39721c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public int f39722d = 0;

    /* JADX INFO: renamed from: e */
    public int f39723e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f39724f = false;

    /* JADX INFO: renamed from: com.blankj.utilcode.util.i$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f39725a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8196h.a f39726b;

        public a(Activity activity, C8196h.a aVar) {
            this.f39725a = activity;
            this.f39726b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C8197i.this.m43484e(this.f39725a, this.f39726b);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.i$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f39728a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8196h.a f39729b;

        public b(Activity activity, C8196h.a aVar) {
            this.f39728a = activity;
            this.f39729b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C8197i.this.m43499t(this.f39728a, this.f39729b);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.i$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f39731a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f39732b;

        public c(Activity activity, Object obj) {
            this.f39731a = activity;
            this.f39732b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Window window = this.f39731a.getWindow();
                if (window != null) {
                    window.setSoftInputMode(((Integer) this.f39732b).intValue());
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m43481u() {
        if (ValueAnimator.areAnimatorsEnabled()) {
            return;
        }
        try {
            Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
            declaredField.setAccessible(true);
            if (((Float) declaredField.get(null)).floatValue() == LlmConfig.TEMPERATURE_MIN) {
                declaredField.set(null, Float.valueOf(1.0f));
                Log.i("UtilsActivityLifecycle", "setAnimatorsEnabled: Animators are enabled now!");
            }
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (NoSuchFieldException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m43482c(Activity activity, C8196h.a aVar) {
        if (activity == null || aVar == null) {
            return;
        }
        C8198j.m43506E(new a(activity, aVar));
    }

    /* JADX INFO: renamed from: d */
    public void m43483d(C8196h.a aVar) {
        m43482c(f39718h, aVar);
    }

    /* JADX INFO: renamed from: e */
    public final void m43484e(Activity activity, C8196h.a aVar) {
        List<C8196h.a> copyOnWriteArrayList = this.f39721c.get(activity);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f39721c.put(activity, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(aVar)) {
            return;
        }
        copyOnWriteArrayList.add(aVar);
    }

    /* JADX INFO: renamed from: f */
    public final void m43485f(Activity activity, AbstractC1035j.a aVar) {
        m43486g(activity, aVar, this.f39721c.get(activity));
        m43486g(activity, aVar, this.f39721c.get(f39718h));
    }

    /* JADX INFO: renamed from: g */
    public final void m43486g(Activity activity, AbstractC1035j.a aVar, List<C8196h.a> list) {
        if (list == null) {
            return;
        }
        for (C8196h.a aVar2 : list) {
            aVar2.m43476g(activity, aVar);
            if (aVar.equals(AbstractC1035j.a.ON_CREATE)) {
                aVar2.mo43353a(activity);
            } else if (aVar.equals(AbstractC1035j.a.ON_START)) {
                aVar2.m43474e(activity);
            } else if (aVar.equals(AbstractC1035j.a.ON_RESUME)) {
                aVar2.m43473d(activity);
            } else if (aVar.equals(AbstractC1035j.a.ON_PAUSE)) {
                aVar2.m43472c(activity);
            } else if (aVar.equals(AbstractC1035j.a.ON_STOP)) {
                aVar2.m43475f(activity);
            } else if (aVar.equals(AbstractC1035j.a.ON_DESTROY)) {
                aVar2.m43471b(activity);
            }
        }
        if (aVar.equals(AbstractC1035j.a.ON_DESTROY)) {
            this.f39721c.remove(activity);
        }
    }

    /* JADX INFO: renamed from: h */
    public final List<Activity> m43487h() {
        LinkedList linkedList = new LinkedList();
        Activity activity = null;
        try {
            Object objM43489j = m43489j();
            if (objM43489j != null) {
                Field declaredField = objM43489j.getClass().getDeclaredField("mActivities");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(objM43489j);
                if (obj instanceof Map) {
                    for (Object obj2 : ((Map) obj).values()) {
                        Class<?> cls = obj2.getClass();
                        Field declaredField2 = cls.getDeclaredField("activity");
                        declaredField2.setAccessible(true);
                        Activity activity2 = (Activity) declaredField2.get(obj2);
                        if (activity == null) {
                            Field declaredField3 = cls.getDeclaredField("paused");
                            declaredField3.setAccessible(true);
                            if (declaredField3.getBoolean(obj2)) {
                                linkedList.addFirst(activity2);
                            } else {
                                activity = activity2;
                            }
                        } else {
                            linkedList.addFirst(activity2);
                        }
                    }
                    if (activity != null) {
                        linkedList.addFirst(activity);
                    }
                }
            }
        } catch (Exception e10) {
            Log.e("UtilsActivityLifecycle", "getActivitiesByReflect: " + e10.getMessage());
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: i */
    public List<Activity> m43488i() {
        if (!this.f39719a.isEmpty()) {
            return new LinkedList(this.f39719a);
        }
        this.f39719a.addAll(m43487h());
        return new LinkedList(this.f39719a);
    }

    /* JADX INFO: renamed from: j */
    public final Object m43489j() {
        Object objM43490k = m43490k();
        return objM43490k != null ? objM43490k : m43491l();
    }

    /* JADX INFO: renamed from: k */
    public final Object m43490k() {
        try {
            Field declaredField = Class.forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception e10) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticField: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final Object m43491l() {
        try {
            return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
        } catch (Exception e10) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticMethod: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public Application m43492m() {
        Object objInvoke;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objM43489j = m43489j();
            if (objM43489j == null || (objInvoke = cls.getMethod("getApplication", null).invoke(objM43489j, null)) == null) {
                return null;
            }
            return (Application) objInvoke;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m43493n(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: renamed from: o */
    public boolean m43494o() {
        return !this.f39724f;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.f39719a.size() == 0) {
            m43495p(activity, true);
        }
        C8191c.m43372a(activity);
        m43481u();
        m43500v(activity);
        m43485f(activity, AbstractC1035j.a.ON_CREATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f39719a.remove(activity);
        C8198j.m43515e(activity);
        m43485f(activity, AbstractC1035j.a.ON_DESTROY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m43485f(activity, AbstractC1035j.a.ON_PAUSE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m43500v(activity);
        if (this.f39724f) {
            this.f39724f = false;
            m43495p(activity, true);
        }
        m43496q(activity, false);
        m43485f(activity, AbstractC1035j.a.ON_RESUME);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (!this.f39724f) {
            m43500v(activity);
        }
        int i10 = this.f39723e;
        if (i10 < 0) {
            this.f39723e = i10 + 1;
        } else {
            this.f39722d++;
        }
        m43485f(activity, AbstractC1035j.a.ON_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.f39723e--;
        } else {
            int i10 = this.f39722d - 1;
            this.f39722d = i10;
            if (i10 <= 0) {
                this.f39724f = true;
                m43495p(activity, false);
            }
        }
        m43496q(activity, true);
        m43485f(activity, AbstractC1035j.a.ON_STOP);
    }

    /* JADX INFO: renamed from: p */
    public final void m43495p(Activity activity, boolean z10) {
        if (this.f39720b.isEmpty()) {
            return;
        }
        for (C8196h.c cVar : this.f39720b) {
            if (z10) {
                cVar.m43477a(activity);
            } else {
                cVar.m43478b(activity);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m43496q(Activity activity, boolean z10) {
        try {
            if (z10) {
                Window window = activity.getWindow();
                window.getDecorView().setTag(-123, Integer.valueOf(window.getAttributes().softInputMode));
                window.setSoftInputMode(3);
                return;
            }
            Object tag = activity.getWindow().getDecorView().getTag(-123);
            if (tag instanceof Integer) {
                C8198j.m43507F(new c(activity, tag), 100L);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: r */
    public void m43497r(Activity activity, C8196h.a aVar) {
        if (activity == null || aVar == null) {
            return;
        }
        C8198j.m43506E(new b(activity, aVar));
    }

    /* JADX INFO: renamed from: s */
    public void m43498s(C8196h.a aVar) {
        m43497r(f39718h, aVar);
    }

    /* JADX INFO: renamed from: t */
    public final void m43499t(Activity activity, C8196h.a aVar) {
        List<C8196h.a> list = this.f39721c.get(activity);
        if (list == null || list.isEmpty()) {
            return;
        }
        list.remove(aVar);
    }

    /* JADX INFO: renamed from: v */
    public final void m43500v(Activity activity) {
        boolean zContains = this.f39719a.contains(activity);
        LinkedList<Activity> linkedList = this.f39719a;
        if (!zContains) {
            linkedList.addFirst(activity);
        } else {
            if (linkedList.getFirst().equals(activity)) {
                return;
            }
            this.f39719a.remove(activity);
            this.f39719a.addFirst(activity);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m43501w(Application application) {
        this.f39719a.clear();
        application.unregisterActivityLifecycleCallbacks(this);
    }
}
