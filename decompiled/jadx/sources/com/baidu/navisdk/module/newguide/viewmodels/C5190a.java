package com.baidu.navisdk.module.newguide.viewmodels;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1013a;
import androidx.lifecycle.C1068z0;
import java.lang.reflect.InvocationTargetException;
import p430k5.C15236a;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.viewmodels.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5190a {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.viewmodels.a$a */
    public static class a extends C1068z0.d {

        /* JADX INFO: renamed from: a */
        private Bundle f25294a;

        /* JADX INFO: renamed from: b */
        private Application f25295b;

        public a(Application application, Bundle bundle) {
            this.f25294a = bundle;
            this.f25295b = application;
        }

        @Override // androidx.lifecycle.C1068z0.d, androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls) {
            if (!C1013a.class.isAssignableFrom(cls)) {
                return (T) super.create(cls);
            }
            try {
                return cls.getConstructor(Application.class, Bundle.class).newInstance(this.f25295b, this.f25294a);
            } catch (IllegalAccessException e10) {
                C15236a.m78871a("Cannot create an instance of ", cls, e10);
                return null;
            } catch (InstantiationException e11) {
                C15236a.m78871a("Cannot create an instance of ", cls, e11);
                return null;
            } catch (NoSuchMethodException e12) {
                C15236a.m78871a("Cannot create an instance of ", cls, e12);
                return null;
            } catch (InvocationTargetException e13) {
                C15236a.m78871a("Cannot create an instance of ", cls, e13);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static Application m24563a(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        C18248r0.m88772a("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C1068z0 m24565b(FragmentActivity fragmentActivity, Bundle bundle) {
        return new C1068z0(fragmentActivity.getViewModelStore(), m24564a(fragmentActivity, bundle));
    }

    /* JADX INFO: renamed from: a */
    public static a m24564a(FragmentActivity fragmentActivity, Bundle bundle) {
        return new a(m24563a(fragmentActivity), bundle);
    }
}
