package com.zijun.baidu.base;

import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.app.AbstractC0512g;
import androidx.appcompat.app.ActivityC0509d;
import androidx.core.view.C0808n1;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.C15526s;
import p467lq.C15836a;
import p583qj.C17709h;
import p700wa.C19685a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaiduBaseActivity<T extends AbstractC0901o> extends ActivityC0509d {
    private final String TAG = getClass().getSimpleName();
    public T mBind;

    public abstract int getLayoutID();

    public final T getMBind() {
        T t10 = this.mBind;
        if (t10 != null) {
            return t10;
        }
        C15526s.m79949m("mBind");
        return null;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public abstract void init();

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, InvocationTargetException {
        super.onCreate(bundle);
        setRequestedOrientation(1);
        AbstractC0512g.m1963N(1);
        C17709h.m86343k(this);
        C15836a.f84054a.m80962q(this.TAG).mo80953a("onCreate: " + this, new Object[0]);
        int layoutID = getLayoutID();
        if (layoutID != 0) {
            AbstractC0901o abstractC0901oM4510j = C0892g.m4510j(this, layoutID);
            abstractC0901oM4510j.getClass();
            setMBind(abstractC0901oM4510j);
        }
        C19685a.m94166e(this, 0, null, 3, null);
        C0808n1.m4222a(getWindow(), getWindow().getDecorView()).m3932b(true);
        init();
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C15836a.f84054a.m80962q(this.TAG).mo80953a("onDestroy: ", new Object[0]);
        if (this.mBind != null) {
            getMBind().m4550K();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m63284t0();
        return true;
    }

    public final void setMBind(T t10) {
        t10.getClass();
        this.mBind = t10;
    }

    public final void transparentSystemBar2(Window window) {
        window.getClass();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            window.getDecorView().setSystemUiVisibility(1536);
        }
    }
}
