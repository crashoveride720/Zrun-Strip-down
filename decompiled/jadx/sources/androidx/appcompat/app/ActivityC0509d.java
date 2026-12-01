package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.C0604c1;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C1021c1;
import androidx.lifecycle.C1024d1;
import p269d.C12911b0;
import p292e.InterfaceC13224b;
import p382i1.C14437c;
import p382i1.C14446l;
import p382i1.C14460z;
import p400j.AbstractC14702b;
import p430k5.C15239d;
import p430k5.C15242g;
import p566q1.C17541k;

/* JADX INFO: renamed from: androidx.appcompat.app.d */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC0509d extends FragmentActivity implements InterfaceC0510e, C14460z.a {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private AbstractC0512g mDelegate;
    private Resources mResources;

    /* JADX INFO: renamed from: androidx.appcompat.app.d$a */
    public class a implements C15239d.c {
        public a() {
        }

        @Override // p430k5.C15239d.c
        /* JADX INFO: renamed from: e */
        public Bundle mo1958e() {
            Bundle bundle = new Bundle();
            ActivityC0509d.this.getDelegate().mo1795D(bundle);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.d$b */
    public class b implements InterfaceC13224b {
        public b() {
        }

        @Override // p292e.InterfaceC13224b
        /* JADX INFO: renamed from: a */
        public void mo1959a(Context context) {
            AbstractC0512g delegate = ActivityC0509d.this.getDelegate();
            delegate.mo1875v();
            delegate.mo1882z(ActivityC0509d.this.getSavedStateRegistry().m78875b(ActivityC0509d.DELEGATE_TAG));
        }
    }

    public ActivityC0509d() {
        initDelegate();
    }

    private void initDelegate() {
        getSavedStateRegistry().m78880g(DELEGATE_TAG, new a());
        addOnContextAvailableListener(new b());
    }

    private void initViewTreeOwners() {
        C1021c1.m5260a(getWindow().getDecorView(), this);
        C1024d1.m5262a(getWindow().getDecorView(), this);
        C15242g.m78888a(getWindow().getDecorView(), this);
        C12911b0.m69755a(getWindow().getDecorView(), this);
    }

    private boolean performMenuItemShortcut(KeyEvent keyEvent) {
        return false;
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().mo1845e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(getDelegate().mo1855i(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC0506a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo1923f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // p382i1.ActivityC14444j, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0506a supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.mo1932o(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i10) {
        return (T) getDelegate().mo1860l(i10);
    }

    public AbstractC0512g getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = AbstractC0512g.m1969j(this, this);
        }
        return this.mDelegate;
    }

    public InterfaceC0507b getDrawerToggleDelegate() {
        return getDelegate().mo1866p();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return getDelegate().mo1870s();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mResources == null && C0604c1.m2520d()) {
            this.mResources = new C0604c1(this, super.getResources());
        }
        Resources resources = this.mResources;
        return resources == null ? super.getResources() : resources;
    }

    public AbstractC0506a getSupportActionBar() {
        return getDelegate().mo1873u();
    }

    @Override // p382i1.C14460z.a
    public Intent getSupportParentActivityIntent() {
        return C14446l.m75419a(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().mo1877w();
    }

    @Override // p269d.ActivityC12919j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getDelegate().mo1880y(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(C14460z c14460z) {
        c14460z.m75585g(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().mo1789A();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (performMenuItemShortcut(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public void onLocalesChanged(C17541k c17541k) {
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        AbstractC0506a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.mo1926i() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    public void onNightModeChanged(int i10) {
    }

    @Override // p269d.ActivityC12919j, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        getDelegate().mo1791B(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        getDelegate().mo1793C();
    }

    public void onPrepareSupportNavigateUpTaskStack(C14460z c14460z) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        getDelegate().mo1797E();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        getDelegate().mo1799F();
    }

    @Override // androidx.appcompat.app.InterfaceC0510e
    public void onSupportActionModeFinished(AbstractC14702b abstractC14702b) {
    }

    @Override // androidx.appcompat.app.InterfaceC0510e
    public void onSupportActionModeStarted(AbstractC14702b abstractC14702b) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        C14460z c14460zM75583i = C14460z.m75583i(this);
        onCreateSupportNavigateUpTaskStack(c14460zM75583i);
        onPrepareSupportNavigateUpTaskStack(c14460zM75583i);
        c14460zM75583i.m75587j();
        try {
            C14437c.m75374m(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        getDelegate().mo1819R(charSequence);
    }

    @Override // androidx.appcompat.app.InterfaceC0510e
    public AbstractC14702b onWindowStartingSupportActionMode(AbstractC14702b.a aVar) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC0506a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo1933p()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    public void setContentView(int i10) {
        initViewTreeOwners();
        getDelegate().mo1806K(i10);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().mo1815P(toolbar);
    }

    @Deprecated
    public void setSupportProgress(int i10) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z10) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z10) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z10) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        getDelegate().mo1817Q(i10);
    }

    public AbstractC14702b startSupportActionMode(AbstractC14702b.a aVar) {
        return getDelegate().mo1821S(aVar);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().mo1877w();
    }

    public void supportNavigateUpTo(Intent intent) {
        C14446l.m75423e(this, intent);
    }

    public boolean supportRequestWindowFeature(int i10) {
        return getDelegate().mo1803I(i10);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return C14446l.m75424f(this, intent);
    }

    public ActivityC0509d(int i10) {
        super(i10);
        initDelegate();
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    public void setContentView(View view) {
        initViewTreeOwners();
        getDelegate().mo1808L(view);
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().mo1810M(view, layoutParams);
    }
}
