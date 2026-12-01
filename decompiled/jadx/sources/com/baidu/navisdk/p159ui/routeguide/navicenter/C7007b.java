package com.baidu.navisdk.p159ui.routeguide.navicenter;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.os.Bundle;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import java.util.Stack;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7007b {

    /* JADX INFO: renamed from: c */
    private static C7007b f34109c;

    /* JADX INFO: renamed from: a */
    private Activity f34110a = null;

    /* JADX INFO: renamed from: b */
    private final a<Fragment> f34111b = new a<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.b$a */
    public static class a<T> extends Stack<T> {
        @Override // java.util.Stack
        public T push(T t10) {
            if (!contains(t10)) {
                return (T) super.push(t10);
            }
            int size = size() - 1;
            while (size >= 0) {
                if (t10.equals(get(size))) {
                    remove(size);
                    break;
                }
                size--;
            }
            int size2 = size();
            if (size >= 1 && size < size2 && get(size - 1).equals(get(size))) {
                remove(size);
            }
            return (T) super.push(t10);
        }
    }

    private C7007b() {
    }

    /* JADX INFO: renamed from: b */
    public static C7007b m37235b() {
        if (f34109c == null) {
            synchronized (C7007b.class) {
                try {
                    if (f34109c == null) {
                        f34109c = new C7007b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f34109c;
    }

    /* JADX INFO: renamed from: a */
    public void m37237a() {
        if (this.f34111b.isEmpty()) {
            return;
        }
        Fragment fragmentPeek = this.f34111b.peek();
        this.f34111b.pop();
        if (fragmentPeek != null) {
            m37236b(fragmentPeek);
        }
        C6784b.m34169g0().m34205a((Bundle) null);
    }

    /* JADX INFO: renamed from: b */
    private void m37236b(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = this.f34110a.getFragmentManager().beginTransaction();
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.remove(fragment);
            try {
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37238a(Fragment fragment) {
        this.f34110a = C6784b.m34169g0().m34220c();
        this.f34111b.push(fragment);
        C6784b.m34169g0().m34193W();
    }

    /* JADX INFO: renamed from: a */
    public boolean m37239a(String str) {
        if (this.f34111b.empty()) {
            return false;
        }
        return this.f34111b.peek().getClass().getName().equals(str);
    }
}
