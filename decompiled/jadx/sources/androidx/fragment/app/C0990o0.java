package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.C0762c1;
import androidx.fragment.R$id;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1018b1;
import com.baidu.location.LocationConst;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.zijun.voicelib.llm.LlmConfig;
import p382i1.C14435a;
import p403j2.C14721c;

/* JADX INFO: renamed from: androidx.fragment.app.o0 */
/* JADX INFO: loaded from: classes.dex */
public class C0990o0 {

    /* JADX INFO: renamed from: a */
    public final C0966c0 f4338a;

    /* JADX INFO: renamed from: b */
    public final C0992p0 f4339b;

    /* JADX INFO: renamed from: c */
    public final Fragment f4340c;

    /* JADX INFO: renamed from: d */
    public boolean f4341d = false;

    /* JADX INFO: renamed from: e */
    public int f4342e = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.o0$a */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f4343a;

        public a(View view) {
            this.f4343a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f4343a.removeOnAttachStateChangeListener(this);
            C0762c1.m4013l0(this.f4343a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o0$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4345a;

        static {
            int[] iArr = new int[AbstractC1035j.b.values().length];
            f4345a = iArr;
            try {
                iArr[AbstractC1035j.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4345a[AbstractC1035j.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4345a[AbstractC1035j.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4345a[AbstractC1035j.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C0990o0(C0966c0 c0966c0, C0992p0 c0992p0, ClassLoader classLoader, C1011z c1011z, Bundle bundle) {
        this.f4338a = c0966c0;
        this.f4339b = c0992p0;
        Fragment fragmentM4943a = ((FragmentState) bundle.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE)).m4943a(c1011z, classLoader);
        this.f4340c = fragmentM4943a;
        fragmentM4943a.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentM4943a.setArguments(bundle2);
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentM4943a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5061a() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f4340c);
        }
        Bundle bundle = this.f4340c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f4340c.performActivityCreated(bundle2);
        this.f4338a.m4977a(this.f4340c, bundle2, false);
    }

    /* JADX INFO: renamed from: b */
    public void m5062b() {
        Fragment fragmentM4787n0 = FragmentManager.m4787n0(this.f4340c.mContainer);
        Fragment parentFragment = this.f4340c.getParentFragment();
        if (fragmentM4787n0 != null && !fragmentM4787n0.equals(parentFragment)) {
            Fragment fragment = this.f4340c;
            C14721c.m76448n(fragment, fragmentM4787n0, fragment.mContainerId);
        }
        int iM5095j = this.f4339b.m5095j(this.f4340c);
        Fragment fragment2 = this.f4340c;
        fragment2.mContainer.addView(fragment2.mView, iM5095j);
    }

    /* JADX INFO: renamed from: c */
    public void m5063c() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f4340c);
        }
        Fragment fragment = this.f4340c;
        Fragment fragment2 = fragment.mTarget;
        C0990o0 c0990o0M5099n = null;
        if (fragment2 != null) {
            C0990o0 c0990o0M5099n2 = this.f4339b.m5099n(fragment2.mWho);
            Fragment fragment3 = this.f4340c;
            if (c0990o0M5099n2 == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment3);
                Fragment fragment4 = this.f4340c.mTarget;
                sb2.append(" declared target fragment ");
                sb2.append(fragment4);
                sb2.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb2.toString());
            }
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            c0990o0M5099n = c0990o0M5099n2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (c0990o0M5099n = this.f4339b.m5099n(str)) == null) {
                StringBuilder sb3 = new StringBuilder("Fragment ");
                sb3.append(this.f4340c);
                String str2 = this.f4340c.mTargetWho;
                sb3.append(" declared target fragment ");
                sb3.append(str2);
                sb3.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb3.toString());
            }
        }
        if (c0990o0M5099n != null) {
            c0990o0M5099n.m5073m();
        }
        Fragment fragment5 = this.f4340c;
        fragment5.mHost = fragment5.mFragmentManager.m4901y0();
        Fragment fragment6 = this.f4340c;
        fragment6.mParentFragment = fragment6.mFragmentManager.m4793B0();
        this.f4338a.m4983g(this.f4340c, false);
        this.f4340c.performAttach();
        this.f4338a.m4978b(this.f4340c, false);
    }

    /* JADX INFO: renamed from: d */
    public int m5064d() {
        Fragment fragment = this.f4340c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f4342e;
        int i10 = b.f4345a[fragment.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f4340c;
        if (fragment2.mFromLayout) {
            boolean z10 = fragment2.mInLayout;
            int i11 = this.f4342e;
            if (z10) {
                iMin = Math.max(i11, 2);
                View view = this.f4340c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i11 < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f4340c;
        if (fragment3.mInDynamicContainer && fragment3.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f4340c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.f4340c;
        ViewGroup viewGroup = fragment4.mContainer;
        AbstractC1012z0.d.a aVarM5210q = viewGroup != null ? AbstractC1012z0.m5193s(viewGroup, fragment4.getParentFragmentManager()).m5210q(this) : null;
        if (aVarM5210q == AbstractC1012z0.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarM5210q == AbstractC1012z0.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.f4340c;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.f4340c;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f4340c.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f4340c);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    public void m5065e() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f4340c);
        }
        Bundle bundle = this.f4340c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f4340c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f4338a.m4984h(fragment, bundle2, false);
            this.f4340c.performCreate(bundle2);
            this.f4338a.m4979c(this.f4340c, bundle2, false);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m5066f() {
        String resourceName;
        if (this.f4340c.mFromLayout) {
            return;
        }
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4340c);
        }
        Bundle bundle = this.f4340c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f4340c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f4340c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = fragment.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    C14435a.m75372a("Cannot create fragment ", this.f4340c, " for a container view with no id");
                    return;
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.m4886t0().mo4757c(this.f4340c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f4340c;
                    if (!fragment2.mRestored && !fragment2.mInDynamicContainer) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f4340c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = NetworkUtil.NETWORK_CLASS_UNKNOWN;
                        }
                        C0986m0.m5057a("No view found for id 0x", Integer.toHexString(this.f4340c.mContainerId), " (", resourceName, ") for fragment ", this.f4340c);
                        return;
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C14721c.m76447m(this.f4340c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f4340c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f4340c.mView != null) {
            if (FragmentManager.m4776L0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f4340c);
            }
            this.f4340c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f4340c;
            fragment4.mView.setTag(R$id.fragment_container_view_tag, fragment4);
            if (viewGroup != null) {
                m5062b();
            }
            Fragment fragment5 = this.f4340c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            boolean zIsAttachedToWindow = this.f4340c.mView.isAttachedToWindow();
            Fragment fragment6 = this.f4340c;
            if (zIsAttachedToWindow) {
                C0762c1.m4013l0(fragment6.mView);
            } else {
                View view = fragment6.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f4340c.performViewCreated();
            C0966c0 c0966c0 = this.f4338a;
            Fragment fragment7 = this.f4340c;
            c0966c0.m4989m(fragment7, fragment7.mView, bundle2, false);
            int visibility = this.f4340c.mView.getVisibility();
            this.f4340c.setPostOnViewCreatedAlpha(this.f4340c.mView.getAlpha());
            Fragment fragment8 = this.f4340c;
            if (fragment8.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment8.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f4340c.setFocusedView(viewFindFocus);
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f4340c);
                    }
                }
                this.f4340c.mView.setAlpha(LlmConfig.TEMPERATURE_MIN);
            }
        }
        this.f4340c.mState = 2;
    }

    /* JADX INFO: renamed from: g */
    public void m5067g() {
        Fragment fragmentM5091f;
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f4340c);
        }
        Fragment fragment = this.f4340c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        if (z10) {
            Fragment fragment2 = this.f4340c;
            if (!fragment2.mBeingSaved) {
                this.f4339b.m5085B(fragment2.mWho, null);
            }
        }
        if (!z10 && !this.f4339b.m5101p().m5050T(this.f4340c)) {
            String str = this.f4340c.mTargetWho;
            if (str != null && (fragmentM5091f = this.f4339b.m5091f(str)) != null && fragmentM5091f.mRetainInstance) {
                this.f4340c.mTarget = fragmentM5091f;
            }
            this.f4340c.mState = 0;
            return;
        }
        AbstractC0960a0<?> abstractC0960a0 = this.f4340c.mHost;
        if (abstractC0960a0 instanceof InterfaceC1018b1) {
            zIsChangingConfigurations = this.f4339b.m5101p().m5047Q();
        } else if (abstractC0960a0.m4950f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC0960a0.m4950f()).isChangingConfigurations();
        }
        if ((z10 && !this.f4340c.mBeingSaved) || zIsChangingConfigurations) {
            this.f4339b.m5101p().m5052b(this.f4340c, false);
        }
        this.f4340c.performDestroy();
        this.f4338a.m4980d(this.f4340c, false);
        for (C0990o0 c0990o0 : this.f4339b.m5096k()) {
            if (c0990o0 != null) {
                Fragment fragmentM5071k = c0990o0.m5071k();
                if (this.f4340c.mWho.equals(fragmentM5071k.mTargetWho)) {
                    fragmentM5071k.mTarget = this.f4340c;
                    fragmentM5071k.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f4340c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f4339b.m5091f(str2);
        }
        this.f4339b.m5104s(this);
    }

    /* JADX INFO: renamed from: h */
    public void m5068h() {
        View view;
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f4340c);
        }
        Fragment fragment = this.f4340c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f4340c.performDestroyView();
        this.f4338a.m4990n(this.f4340c, false);
        Fragment fragment2 = this.f4340c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.setValue(null);
        this.f4340c.mInLayout = false;
    }

    /* JADX INFO: renamed from: i */
    public void m5069i() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f4340c);
        }
        this.f4340c.performDetach();
        this.f4338a.m4981e(this.f4340c, false);
        Fragment fragment = this.f4340c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f4339b.m5101p().m5050T(this.f4340c)) {
            return;
        }
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f4340c);
        }
        this.f4340c.initState();
    }

    /* JADX INFO: renamed from: j */
    public void m5070j() {
        Fragment fragment = this.f4340c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.m4776L0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4340c);
            }
            Bundle bundle = this.f4340c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f4340c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f4340c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f4340c;
                fragment3.mView.setTag(R$id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f4340c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f4340c.performViewCreated();
                C0966c0 c0966c0 = this.f4338a;
                Fragment fragment5 = this.f4340c;
                c0966c0.m4989m(fragment5, fragment5.mView, bundle2, false);
                this.f4340c.mState = 2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public Fragment m5071k() {
        return this.f4340c;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5072l(View view) {
        if (view == this.f4340c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f4340c.mView) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public void m5073m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f4341d) {
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m5071k());
                return;
            }
            return;
        }
        try {
            this.f4341d = true;
            boolean z10 = false;
            while (true) {
                int iM5064d = m5064d();
                Fragment fragment = this.f4340c;
                int i10 = fragment.mState;
                if (iM5064d == i10) {
                    if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f4340c.mBeingSaved) {
                        if (FragmentManager.m4776L0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f4340c);
                        }
                        this.f4339b.m5101p().m5052b(this.f4340c, true);
                        this.f4339b.m5104s(this);
                        if (FragmentManager.m4776L0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f4340c);
                        }
                        this.f4340c.initState();
                    }
                    Fragment fragment2 = this.f4340c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            AbstractC1012z0 abstractC1012z0M5193s = AbstractC1012z0.m5193s(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f4340c.mHidden) {
                                abstractC1012z0M5193s.m5202i(this);
                            } else {
                                abstractC1012z0M5193s.m5204k(this);
                            }
                        }
                        Fragment fragment3 = this.f4340c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.m4808J0(fragment3);
                        }
                        Fragment fragment4 = this.f4340c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f4340c.mChildFragmentManager.m4809K();
                    }
                    return;
                }
                if (iM5064d <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            m5069i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f4339b.m5102q(fragment.mWho) == null) {
                                this.f4339b.m5085B(this.f4340c.mWho, m5078r());
                            }
                            m5067g();
                            break;
                        case 1:
                            m5068h();
                            this.f4340c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.m4776L0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f4340c);
                            }
                            Fragment fragment5 = this.f4340c;
                            if (fragment5.mBeingSaved) {
                                this.f4339b.m5085B(fragment5.mWho, m5078r());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                m5079s();
                            }
                            Fragment fragment6 = this.f4340c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                AbstractC1012z0.m5193s(viewGroup2, fragment6.getParentFragmentManager()).m5203j(this);
                            }
                            this.f4340c.mState = 3;
                            break;
                        case 4:
                            m5082v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            m5074n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            m5063c();
                            break;
                        case 1:
                            m5065e();
                            break;
                        case 2:
                            m5070j();
                            m5066f();
                            break;
                        case 3:
                            m5061a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                AbstractC1012z0.m5193s(viewGroup3, fragment.getParentFragmentManager()).m5201h(AbstractC1012z0.d.b.m5242c(this.f4340c.mView.getVisibility()), this);
                            }
                            this.f4340c.mState = 4;
                            break;
                        case 5:
                            m5081u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            m5076p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f4341d = false;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m5074n() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f4340c);
        }
        this.f4340c.performPause();
        this.f4338a.m4982f(this.f4340c, false);
    }

    /* JADX INFO: renamed from: o */
    public void m5075o(ClassLoader classLoader) {
        Bundle bundle = this.f4340c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f4340c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f4340c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f4340c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f4340c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.f4340c.mSavedFragmentState.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            if (fragmentState != null) {
                Fragment fragment3 = this.f4340c;
                fragment3.mTargetWho = fragmentState.f4231m;
                fragment3.mTargetRequestCode = fragmentState.f4232n;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f4340c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = fragmentState.f4233o;
                }
            }
            Fragment fragment4 = this.f4340c;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e10) {
            C0988n0.m5059a("Failed to restore view hierarchy state for fragment ", m5071k(), e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m5076p() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f4340c);
        }
        View focusedView = this.f4340c.getFocusedView();
        if (focusedView != null && m5072l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (FragmentManager.m4776L0(2)) {
                StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f4340c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f4340c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f4340c.setFocusedView(null);
        this.f4340c.performResume();
        this.f4338a.m4985i(this.f4340c, false);
        this.f4339b.m5085B(this.f4340c.mWho, null);
        Fragment fragment = this.f4340c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* JADX INFO: renamed from: q */
    public Fragment.SavedState m5077q() {
        if (this.f4340c.mState > -1) {
            return new Fragment.SavedState(m5078r());
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public Bundle m5078r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f4340c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE, new FragmentState(this.f4340c));
        if (this.f4340c.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.f4340c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f4338a.m4986j(this.f4340c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f4340c.mSavedStateRegistryController.m78886e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM4875p1 = this.f4340c.mChildFragmentManager.m4875p1();
            if (!bundleM4875p1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM4875p1);
            }
            if (this.f4340c.mView != null) {
                m5079s();
            }
            SparseArray<Parcelable> sparseArray = this.f4340c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f4340c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f4340c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: s */
    public void m5079s() {
        if (this.f4340c.mView == null) {
            return;
        }
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f4340c + " with view " + this.f4340c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f4340c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f4340c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f4340c.mViewLifecycleOwner.m5163e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f4340c.mSavedViewRegistryState = bundle;
    }

    /* JADX INFO: renamed from: t */
    public void m5080t(int i10) {
        this.f4342e = i10;
    }

    /* JADX INFO: renamed from: u */
    public void m5081u() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f4340c);
        }
        this.f4340c.performStart();
        this.f4338a.m4987k(this.f4340c, false);
    }

    /* JADX INFO: renamed from: v */
    public void m5082v() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f4340c);
        }
        this.f4340c.performStop();
        this.f4338a.m4988l(this.f4340c, false);
    }

    public C0990o0(C0966c0 c0966c0, C0992p0 c0992p0, Fragment fragment) {
        this.f4338a = c0966c0;
        this.f4339b = c0992p0;
        this.f4340c = fragment;
    }

    public C0990o0(C0966c0 c0966c0, C0992p0 c0992p0, Fragment fragment, Bundle bundle) {
        this.f4338a = c0966c0;
        this.f4339b = c0992p0;
        this.f4340c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}
