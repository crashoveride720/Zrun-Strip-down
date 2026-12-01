package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.core.view.InterfaceC0761c0;
import androidx.core.view.InterfaceC0846x;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.InterfaceC1018b1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p269d.ActivityC12919j;
import p269d.C12932w;
import p269d.InterfaceC12935z;
import p292e.InterfaceC13224b;
import p317f.AbstractC13453d;
import p317f.InterfaceC13454e;
import p382i1.AbstractC14459y;
import p382i1.C14437c;
import p382i1.C14445k;
import p382i1.C14457w;
import p382i1.InterfaceC14453s;
import p382i1.InterfaceC14454t;
import p402j1.InterfaceC14716b;
import p402j1.InterfaceC14717c;
import p430k5.C15239d;
import p430k5.InterfaceC15241f;
import p486n2.AbstractC16378a;
import p630t1.InterfaceC18587a;

/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ActivityC12919j implements C14437c.e {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final C1051r mFragmentLifecycleRegistry;
    final C1009y mFragments;
    boolean mResumed;
    boolean mStopped;

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentActivity$a */
    public class C0938a extends AbstractC0960a0<FragmentActivity> implements InterfaceC14716b, InterfaceC14717c, InterfaceC14453s, InterfaceC14454t, InterfaceC1018b1, InterfaceC12935z, InterfaceC13454e, InterfaceC15241f, InterfaceC0984l0, InterfaceC0846x {
        public C0938a() {
            super(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.InterfaceC0984l0
        /* JADX INFO: renamed from: a */
        public void mo4765a(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.onAttachFragment(fragment);
        }

        @Override // androidx.core.view.InterfaceC0846x
        public void addMenuProvider(InterfaceC0761c0 interfaceC0761c0) {
            FragmentActivity.this.addMenuProvider(interfaceC0761c0);
        }

        @Override // p402j1.InterfaceC14716b
        public void addOnConfigurationChangedListener(InterfaceC18587a<Configuration> interfaceC18587a) {
            FragmentActivity.this.addOnConfigurationChangedListener(interfaceC18587a);
        }

        @Override // p382i1.InterfaceC14453s
        public void addOnMultiWindowModeChangedListener(InterfaceC18587a<C14445k> interfaceC18587a) {
            FragmentActivity.this.addOnMultiWindowModeChangedListener(interfaceC18587a);
        }

        @Override // p382i1.InterfaceC14454t
        public void addOnPictureInPictureModeChangedListener(InterfaceC18587a<C14457w> interfaceC18587a) {
            FragmentActivity.this.addOnPictureInPictureModeChangedListener(interfaceC18587a);
        }

        @Override // p402j1.InterfaceC14717c
        public void addOnTrimMemoryListener(InterfaceC18587a<Integer> interfaceC18587a) {
            FragmentActivity.this.addOnTrimMemoryListener(interfaceC18587a);
        }

        @Override // androidx.fragment.app.AbstractC0960a0, androidx.fragment.app.AbstractC1007x
        /* JADX INFO: renamed from: c */
        public View mo4757c(int i10) {
            return FragmentActivity.this.findViewById(i10);
        }

        @Override // androidx.fragment.app.AbstractC0960a0, androidx.fragment.app.AbstractC1007x
        /* JADX INFO: renamed from: d */
        public boolean mo4758d() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p317f.InterfaceC13454e
        public AbstractC13453d getActivityResultRegistry() {
            return FragmentActivity.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.LifecycleOwner
        public AbstractC1035j getLifecycle() {
            return FragmentActivity.this.mFragmentLifecycleRegistry;
        }

        @Override // p269d.InterfaceC12935z
        public C12932w getOnBackPressedDispatcher() {
            return FragmentActivity.this.getOnBackPressedDispatcher();
        }

        @Override // p430k5.InterfaceC15241f
        public C15239d getSavedStateRegistry() {
            return FragmentActivity.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.InterfaceC1018b1
        public C1015a1 getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.AbstractC0960a0
        /* JADX INFO: renamed from: i */
        public void mo4766i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC0960a0
        /* JADX INFO: renamed from: k */
        public LayoutInflater mo4768k() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.AbstractC0960a0
        /* JADX INFO: renamed from: m */
        public boolean mo4769m(String str) {
            return C14437c.m75381t(FragmentActivity.this, str);
        }

        @Override // androidx.fragment.app.AbstractC0960a0
        /* JADX INFO: renamed from: p */
        public void mo4770p() {
            m4771q();
        }

        /* JADX INFO: renamed from: q */
        public void m4771q() {
            FragmentActivity.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.AbstractC0960a0
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public FragmentActivity mo4767j() {
            return FragmentActivity.this;
        }

        @Override // androidx.core.view.InterfaceC0846x
        public void removeMenuProvider(InterfaceC0761c0 interfaceC0761c0) {
            FragmentActivity.this.removeMenuProvider(interfaceC0761c0);
        }

        @Override // p402j1.InterfaceC14716b
        public void removeOnConfigurationChangedListener(InterfaceC18587a<Configuration> interfaceC18587a) {
            FragmentActivity.this.removeOnConfigurationChangedListener(interfaceC18587a);
        }

        @Override // p382i1.InterfaceC14453s
        public void removeOnMultiWindowModeChangedListener(InterfaceC18587a<C14445k> interfaceC18587a) {
            FragmentActivity.this.removeOnMultiWindowModeChangedListener(interfaceC18587a);
        }

        @Override // p382i1.InterfaceC14454t
        public void removeOnPictureInPictureModeChangedListener(InterfaceC18587a<C14457w> interfaceC18587a) {
            FragmentActivity.this.removeOnPictureInPictureModeChangedListener(interfaceC18587a);
        }

        @Override // p402j1.InterfaceC14717c
        public void removeOnTrimMemoryListener(InterfaceC18587a<Integer> interfaceC18587a) {
            FragmentActivity.this.removeOnTrimMemoryListener(interfaceC18587a);
        }
    }

    public FragmentActivity() {
        this.mFragments = C1009y.m5174b(new C0938a());
        this.mFragmentLifecycleRegistry = new C1051r(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        getSavedStateRegistry().m78880g(LIFECYCLE_TAG, new C15239d.c() { // from class: androidx.fragment.app.s
            @Override // p430k5.C15239d.c
            /* JADX INFO: renamed from: e */
            public final Bundle mo1958e() {
                return FragmentActivity.m4763v(this.f4382a);
            }
        });
        addOnConfigurationChangedListener(new InterfaceC18587a() { // from class: androidx.fragment.app.t
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                this.f4399a.mFragments.m5186m();
            }
        });
        addOnNewIntentListener(new InterfaceC18587a() { // from class: androidx.fragment.app.u
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                this.f4406a.mFragments.m5186m();
            }
        });
        addOnContextAvailableListener(new InterfaceC13224b() { // from class: androidx.fragment.app.v
            @Override // p292e.InterfaceC13224b
            /* JADX INFO: renamed from: a */
            public final void mo1959a(Context context) {
                this.f4413a.mFragments.m5175a(null);
            }
        });
    }

    private static boolean markState(FragmentManager fragmentManager, AbstractC1035j.b bVar) {
        boolean zMarkState = false;
        for (Fragment fragment : fragmentManager.m4898x0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zMarkState |= markState(fragment.getChildFragmentManager(), bVar);
                }
                C1002u0 c1002u0 = fragment.mViewLifecycleOwner;
                if (c1002u0 != null && c1002u0.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
                    fragment.mViewLifecycleOwner.m5164f(bVar);
                    zMarkState = true;
                }
                if (fragment.mLifecycleRegistry.mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
                    fragment.mLifecycleRegistry.m5342n(bVar);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Bundle m4763v(FragmentActivity fragmentActivity) {
        fragmentActivity.markFragmentsCreated();
        fragmentActivity.mFragmentLifecycleRegistry.m5337i(AbstractC1035j.a.ON_STOP);
        return new Bundle();
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.m5187n(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                AbstractC16378a.m82479b(this).mo82480a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.m5185l().m4836Y(str, fileDescriptor, printWriter, strArr);
        }
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.m5185l();
    }

    @Deprecated
    public AbstractC16378a getSupportLoaderManager() {
        return AbstractC16378a.m82479b(this);
    }

    public void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), AbstractC1035j.b.CREATED)) {
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.m5186m();
        super.onActivityResult(i10, i11, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.m5337i(AbstractC1035j.a.ON_CREATE);
        this.mFragments.m5178e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.m5179f();
        this.mFragmentLifecycleRegistry.m5337i(AbstractC1035j.a.ON_DESTROY);
    }

    @Override // p269d.ActivityC12919j, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.m5177d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.m5180g();
        this.mFragmentLifecycleRegistry.m5337i(AbstractC1035j.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.mFragments.m5186m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.m5186m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.m5184k();
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.m5337i(AbstractC1035j.a.ON_RESUME);
        this.mFragments.m5181h();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.m5186m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.m5176c();
        }
        this.mFragments.m5184k();
        this.mFragmentLifecycleRegistry.m5337i(AbstractC1035j.a.ON_START);
        this.mFragments.m5182i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m5186m();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.m5183j();
        this.mFragmentLifecycleRegistry.m5337i(AbstractC1035j.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(AbstractC14459y abstractC14459y) {
        C14437c.m75379r(this, abstractC14459y);
    }

    public void setExitSharedElementCallback(AbstractC14459y abstractC14459y) {
        C14437c.m75380s(this, abstractC14459y);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 == -1) {
            C14437c.m75382u(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i10, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            C14437c.m75383v(this, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        C14437c.m75375n(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        C14437c.m75376o(this);
    }

    public void supportStartPostponedEnterTransition() {
        C14437c.m75384w(this);
    }

    @Override // p382i1.C14437c.e
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i10) {
        startActivityFromFragment(fragment, intent, i10, (Bundle) null);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public FragmentActivity(int i10) {
        super(i10);
        this.mFragments = C1009y.m5174b(new C0938a());
        this.mFragmentLifecycleRegistry = new C1051r(this);
        this.mStopped = true;
        init();
    }
}
