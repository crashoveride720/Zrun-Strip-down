package com.therouter.inject;

import android.content.Context;
import androidx.annotation.Keep;
import com.therouter.inject.RouterInject;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000a.TheRouterServiceProvideInjecter;
import p583qj.C17712k;
import p662uj.C19088b;
import p662uj.C19094h;
import p662uj.InterfaceC19089c;
import tj.C18897f;
import tj.C18898g;

/* JADX INFO: loaded from: classes3.dex */
public final class RouterInject {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<InterfaceC19089c> f66441a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<InterfaceC19089c> f66442b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a */
    public static void m63921a(RouterInject routerInject, Context context) {
        routerInject.getClass();
        routerInject.m63926f(context);
    }

    @Keep
    public final void addInterceptor(InterfaceC19089c interfaceC19089c) {
        interfaceC19089c.getClass();
        this.f66442b.add(interfaceC19089c);
    }

    /* JADX INFO: renamed from: b */
    public final void m63922b(final Context context) {
        C17712k.m86364f(new Runnable() { // from class: uj.g
            @Override // java.lang.Runnable
            public final void run() {
                RouterInject.m63921a(this.f96776a, context);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final <T> T m63923c(Class<T> cls, Object... objArr) {
        Iterator<InterfaceC19089c> it = this.f66442b.iterator();
        T t10 = null;
        while (it.hasNext()) {
            t10 = (T) it.next().interception(cls, Arrays.copyOf(objArr, objArr.length));
            if (t10 != null) {
                C19094h.m92529c("mCustomInterceptors::===" + cls + "===" + t10.getClass().getSimpleName() + t10.hashCode(), null, 2, null);
                return t10;
            }
        }
        Iterator<InterfaceC19089c> it2 = this.f66441a.iterator();
        while (it2.hasNext()) {
            t10 = (T) it2.next().interception(cls, Arrays.copyOf(objArr, objArr.length));
            if (t10 != null) {
                C19094h.m92529c("interception::===" + cls + "===" + t10.getClass().getSimpleName() + t10.hashCode(), null, 2, null);
                break;
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: d */
    public final <T> T m63924d(Class<T> cls, Object... objArr) {
        cls.getClass();
        objArr.getClass();
        String str = "";
        for (Object obj : objArr) {
            str = ((Object) str) + obj + ", ";
        }
        C18897f.m91847c(new C18898g(cls + ".provider(" + ((Object) str) + ")"));
        T t10 = (T) C19094h.f96778a.m92522b(cls, Arrays.copyOf(objArr, objArr.length));
        if (t10 == null && (t10 = (T) m63923c(cls, Arrays.copyOf(objArr, objArr.length))) != null) {
            C19094h.f96778a.m92523c(cls, t10, Arrays.copyOf(objArr, objArr.length));
        }
        return t10;
    }

    /* JADX INFO: renamed from: e */
    public final void m63925e(Context context) {
        C19088b.m92513a(context);
        this.f66441a.addAll(C19088b.m92516d());
    }

    /* JADX INFO: renamed from: f */
    public final void m63926f(Context context) {
        TheRouterServiceProvideInjecter.m7d();
        if (TheRouterServiceProvideInjecter.asm) {
            return;
        }
        m63925e(context);
    }

    @Keep
    public final void privateAddInterceptor(InterfaceC19089c interfaceC19089c) {
        interfaceC19089c.getClass();
        this.f66441a.add(interfaceC19089c);
    }
}
