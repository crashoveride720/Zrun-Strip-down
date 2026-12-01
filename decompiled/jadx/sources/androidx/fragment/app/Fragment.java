package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.C0838v;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1021c1;
import androidx.lifecycle.C1024d1;
import androidx.lifecycle.C1044n0;
import androidx.lifecycle.C1050q0;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.C1061w;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.math.C17283a;
import p317f.AbstractC13451b;
import p317f.AbstractC13453d;
import p317f.InterfaceC13450a;
import p317f.InterfaceC13454e;
import p340g.AbstractC13799a;
import p382i1.AbstractC14459y;
import p382i1.C14439e;
import p403j2.C14721c;
import p430k5.C15239d;
import p430k5.C15240e;
import p430k5.C15242g;
import p430k5.InterfaceC15241f;
import p448l2.AbstractC15623a;
import p448l2.C15624b;
import p483n.InterfaceC16370a;
import p486n2.AbstractC16378a;
import p588qo.C17791b;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, InterfaceC1018b1, InterfaceC1031h, InterfaceC15241f {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    C0935k mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    FragmentManager mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    C1068z0.c mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    FragmentManager mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC0960a0<?> mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    C1051r mLifecycleRegistry;
    AbstractC1035j.b mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<AbstractC0937m> mOnPreAttachedListeners;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final AbstractC0937m mSavedStateAttachListener;
    C15240e mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mTransitioning;
    boolean mUserVisibleHint;
    View mView;
    C1002u0 mViewLifecycleOwner;
    C1014a0<LifecycleOwner> mViewLifecycleOwnerLiveData;
    String mWho;

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$a */
    public class C0925a<I> extends AbstractC13451b<I> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AtomicReference f4100a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC13799a f4101b;

        public C0925a(AtomicReference atomicReference, AbstractC13799a abstractC13799a) {
            this.f4100a = atomicReference;
            this.f4101b = abstractC13799a;
        }

        @Override // p317f.AbstractC13451b
        /* JADX INFO: renamed from: b */
        public void mo4754b(I i10, C14439e c14439e) {
            AbstractC13451b abstractC13451b = (AbstractC13451b) this.f4100a.get();
            if (abstractC13451b != null) {
                abstractC13451b.mo4754b(i10, c14439e);
            } else {
                C18248r0.m88772a("Operation cannot be started before fragment is in created state");
            }
        }

        @Override // p317f.AbstractC13451b
        /* JADX INFO: renamed from: c */
        public void mo4755c() {
            AbstractC13451b abstractC13451b = (AbstractC13451b) this.f4100a.getAndSet(null);
            if (abstractC13451b != null) {
                abstractC13451b.mo4755c();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$b */
    public class RunnableC0926b implements Runnable {
        public RunnableC0926b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$c */
    public class C0927c extends AbstractC0937m {
        public C0927c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0937m
        /* JADX INFO: renamed from: a */
        public void mo4756a() {
            Fragment.this.mSavedStateRegistryController.m78884c();
            C1044n0.m5321c(Fragment.this);
            Bundle bundle = Fragment.this.mSavedFragmentState;
            Fragment.this.mSavedStateRegistryController.m78885d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$d */
    public class RunnableC0928d implements Runnable {
        public RunnableC0928d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.callStartTransitionListener(false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$e */
    public class RunnableC0929e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC1012z0 f4106a;

        public RunnableC0929e(AbstractC1012z0 abstractC1012z0) {
            this.f4106a = abstractC1012z0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4106a.m5214w()) {
                this.f4106a.m5205l();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$f */
    public class C0930f extends AbstractC1007x {
        public C0930f() {
        }

        @Override // androidx.fragment.app.AbstractC1007x
        /* JADX INFO: renamed from: c */
        public View mo4757c(int i10) {
            View view = Fragment.this.mView;
            if (view != null) {
                return view.findViewById(i10);
            }
            C17791b.m87018a("Fragment ", Fragment.this, " does not have a view");
            return null;
        }

        @Override // androidx.fragment.app.AbstractC1007x
        /* JADX INFO: renamed from: d */
        public boolean mo4758d() {
            return Fragment.this.mView != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$g */
    public class C0931g implements InterfaceC1043n {
        public C0931g() {
        }

        @Override // androidx.lifecycle.InterfaceC1043n
        public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
            View view;
            if (aVar != AbstractC1035j.a.ON_STOP || (view = Fragment.this.mView) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$h */
    public class C0932h implements InterfaceC16370a<Void, AbstractC13453d> {
        public C0932h() {
        }

        @Override // p483n.InterfaceC16370a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC13453d apply(Void r10) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.mHost;
            return obj instanceof InterfaceC13454e ? ((InterfaceC13454e) obj).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$i */
    public class C0933i implements InterfaceC16370a<Void, AbstractC13453d> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC13453d f4111a;

        public C0933i(AbstractC13453d abstractC13453d) {
            this.f4111a = abstractC13453d;
        }

        @Override // p483n.InterfaceC16370a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC13453d apply(Void r10) {
            return this.f4111a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$j */
    public class C0934j extends AbstractC0937m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16370a f4113a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AtomicReference f4114b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC13799a f4115c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC13450a f4116d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0934j(InterfaceC16370a interfaceC16370a, AtomicReference atomicReference, AbstractC13799a abstractC13799a, InterfaceC13450a interfaceC13450a) {
            super(null);
            this.f4113a = interfaceC16370a;
            this.f4114b = atomicReference;
            this.f4115c = abstractC13799a;
            this.f4116d = interfaceC13450a;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0937m
        /* JADX INFO: renamed from: a */
        public void mo4756a() {
            String strGenerateActivityResultKey = Fragment.this.generateActivityResultKey();
            this.f4114b.set(((AbstractC13453d) this.f4113a.apply(null)).m72000l(strGenerateActivityResultKey, Fragment.this, this.f4115c, this.f4116d));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$k */
    public static class C0935k {

        /* JADX INFO: renamed from: a */
        public View f4118a;

        /* JADX INFO: renamed from: b */
        public boolean f4119b;

        /* JADX INFO: renamed from: c */
        public int f4120c;

        /* JADX INFO: renamed from: d */
        public int f4121d;

        /* JADX INFO: renamed from: e */
        public int f4122e;

        /* JADX INFO: renamed from: f */
        public int f4123f;

        /* JADX INFO: renamed from: g */
        public int f4124g;

        /* JADX INFO: renamed from: h */
        public ArrayList<String> f4125h;

        /* JADX INFO: renamed from: i */
        public ArrayList<String> f4126i;

        /* JADX INFO: renamed from: j */
        public Object f4127j = null;

        /* JADX INFO: renamed from: k */
        public Object f4128k;

        /* JADX INFO: renamed from: l */
        public Object f4129l;

        /* JADX INFO: renamed from: m */
        public Object f4130m;

        /* JADX INFO: renamed from: n */
        public Object f4131n;

        /* JADX INFO: renamed from: o */
        public Object f4132o;

        /* JADX INFO: renamed from: p */
        public Boolean f4133p;

        /* JADX INFO: renamed from: q */
        public Boolean f4134q;

        /* JADX INFO: renamed from: r */
        public AbstractC14459y f4135r;

        /* JADX INFO: renamed from: s */
        public AbstractC14459y f4136s;

        /* JADX INFO: renamed from: t */
        public float f4137t;

        /* JADX INFO: renamed from: u */
        public View f4138u;

        /* JADX INFO: renamed from: v */
        public boolean f4139v;

        public C0935k() {
            Object obj = Fragment.USE_DEFAULT_TRANSITION;
            this.f4128k = obj;
            this.f4129l = null;
            this.f4130m = obj;
            this.f4131n = null;
            this.f4132o = obj;
            this.f4135r = null;
            this.f4136s = null;
            this.f4137t = 1.0f;
            this.f4138u = null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$l */
    public static class C0936l extends RuntimeException {
        public C0936l(String str, Exception exc) {
            super(str, exc);
        }
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new C0980j0();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new RunnableC0926b();
        this.mMaxState = AbstractC1035j.b.RESUMED;
        this.mViewLifecycleOwnerLiveData = new C1014a0<>();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new C0927c();
        initLifecycle();
    }

    private C0935k ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new C0935k();
        }
        return this.mAnimationInfo;
    }

    private int getMinimumMaxLifecycleState() {
        AbstractC1035j.b bVar = this.mMaxState;
        return (bVar == AbstractC1035j.b.INITIALIZED || this.mParentFragment == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
    }

    private Fragment getTargetFragment(boolean z10) {
        String str;
        if (z10) {
            C14721c.m76443i(this);
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return fragmentManager.m4853h0(str);
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new C1051r(this);
        this.mSavedStateRegistryController = C15240e.m78882a(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        registerOnPreAttachListener(this.mSavedStateAttachListener);
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragmentNewInstance = C1011z.m5190d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragmentNewInstance;
            }
            bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
            fragmentNewInstance.setArguments(bundle);
            return fragmentNewInstance;
        } catch (IllegalAccessException e10) {
            C0993q.m5112a(str, ": make sure class name exists, is public, and has an empty constructor that is public", e10);
            return null;
        } catch (InstantiationException e11) {
            C0993q.m5112a(str, ": make sure class name exists, is public, and has an empty constructor that is public", e11);
            return null;
        } catch (NoSuchMethodException e12) {
            C0993q.m5112a(str, ": could not find Fragment constructor", e12);
            return null;
        } catch (InvocationTargetException e13) {
            C0993q.m5112a(str, ": calling Fragment constructor caused an exception", e13);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m4750j(Fragment fragment) {
        fragment.mViewLifecycleOwner.m5162d(fragment.mSavedViewRegistryState);
        fragment.mSavedViewRegistryState = null;
    }

    private <I, O> AbstractC13451b<I> prepareCallInternal(AbstractC13799a<I, O> abstractC13799a, InterfaceC16370a<Void, AbstractC13453d> interfaceC16370a, InterfaceC13450a<O> interfaceC13450a) {
        if (this.mState > 1) {
            C1061w.m5370a("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
            return null;
        }
        AtomicReference atomicReference = new AtomicReference();
        registerOnPreAttachListener(new C0934j(interfaceC16370a, atomicReference, abstractC13799a, interfaceC13450a));
        return new C0925a(atomicReference, abstractC13799a);
    }

    private void registerOnPreAttachListener(AbstractC0937m abstractC0937m) {
        if (this.mState >= 0) {
            abstractC0937m.mo4756a();
        } else {
            this.mOnPreAttachedListeners.add(abstractC0937m);
        }
    }

    private void restoreViewState() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle = this.mSavedFragmentState;
            restoreViewState(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
    }

    public void callStartTransitionListener(boolean z10) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k != null) {
            c0935k.f4139v = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (fragmentManager = this.mFragmentManager) == null) {
            return;
        }
        AbstractC1012z0 abstractC1012z0M5193s = AbstractC1012z0.m5193s(viewGroup, fragmentManager);
        abstractC1012z0M5193s.m5215x();
        if (z10) {
            this.mHost.m4952h().post(new RunnableC0929e(abstractC1012z0M5193s));
        } else {
            abstractC1012z0M5193s.m5205l();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public AbstractC1007x createFragmentContainer() {
        return new C0930f();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment targetFragment = getTargetFragment(false);
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            AbstractC16378a.m82479b(this).mo82480a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + SystemInfoUtil.COLON);
        this.mChildFragmentManager.m4836Y(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.m4865l0(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final FragmentActivity getActivity() {
        AbstractC0960a0<?> abstractC0960a0 = this.mHost;
        if (abstractC0960a0 == null) {
            return null;
        }
        return (FragmentActivity) abstractC0960a0.m4949e();
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null || (bool = c0935k.f4134q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null || (bool = c0935k.f4133p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        return c0935k.f4118a;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final FragmentManager getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        C1061w.m5370a("Fragment ", this, " has not been attached yet.");
        return null;
    }

    public Context getContext() {
        AbstractC0960a0<?> abstractC0960a0 = this.mHost;
        if (abstractC0960a0 == null) {
            return null;
        }
        return abstractC0960a0.m4950f();
    }

    @Override // androidx.lifecycle.InterfaceC1031h
    public AbstractC15623a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C15624b c15624b = new C15624b();
        if (application != null) {
            c15624b.m80214c(C1068z0.a.f4621g, application);
        }
        c15624b.m80214c(C1044n0.f4556a, this);
        c15624b.m80214c(C1044n0.f4557b, this);
        if (getArguments() != null) {
            c15624b.m80214c(C1044n0.f4558c, getArguments());
        }
        return c15624b;
    }

    @Override // androidx.lifecycle.InterfaceC1031h
    public C1068z0.c getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            C18248r0.m88772a("Can't access ViewModels from detached fragment");
            return null;
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.m4776L0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new C1050q0(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return 0;
        }
        return c0935k.f4120c;
    }

    public Object getEnterTransition() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        return c0935k.f4127j;
    }

    public AbstractC14459y getEnterTransitionCallback() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        return c0935k.f4135r;
    }

    public int getExitAnim() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return 0;
        }
        return c0935k.f4121d;
    }

    public Object getExitTransition() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        return c0935k.f4129l;
    }

    public AbstractC14459y getExitTransitionCallback() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        return c0935k.f4136s;
    }

    public View getFocusedView() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        return c0935k.f4138u;
    }

    @Deprecated
    public final FragmentManager getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC0960a0<?> abstractC0960a0 = this.mHost;
        if (abstractC0960a0 == null) {
            return null;
        }
        return abstractC0960a0.mo4767j();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC0960a0<?> abstractC0960a0 = this.mHost;
        if (abstractC0960a0 == null) {
            C18248r0.m88772a("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        LayoutInflater layoutInflaterMo4768k = abstractC0960a0.mo4768k();
        C0838v.m4313a(layoutInflaterMo4768k, this.mChildFragmentManager.m4904z0());
        return layoutInflaterMo4768k;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public AbstractC16378a getLoaderManager() {
        return AbstractC16378a.m82479b(this);
    }

    public int getNextTransition() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return 0;
        }
        return c0935k.f4124g;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final FragmentManager getParentFragmentManager() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        C1061w.m5370a("Fragment ", this, " not associated with a fragment manager.");
        return null;
    }

    public boolean getPopDirection() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return false;
        }
        return c0935k.f4119b;
    }

    public int getPopEnterAnim() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return 0;
        }
        return c0935k.f4122e;
    }

    public int getPopExitAnim() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return 0;
        }
        return c0935k.f4123f;
    }

    public float getPostOnViewCreatedAlpha() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return 1.0f;
        }
        return c0935k.f4137t;
    }

    public Object getReenterTransition() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        Object obj = c0935k.f4130m;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        C14721c.m76441g(this);
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        Object obj = c0935k.f4128k;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p430k5.InterfaceC15241f
    public final C15239d getSavedStateRegistry() {
        return this.mSavedStateRegistryController.m78883b();
    }

    public Object getSharedElementEnterTransition() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        return c0935k.f4131n;
    }

    public Object getSharedElementReturnTransition() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return null;
        }
        Object obj = c0935k.f4132o;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        C0935k c0935k = this.mAnimationInfo;
        return (c0935k == null || (arrayList = c0935k.f4125h) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        C0935k c0935k = this.mAnimationInfo;
        return (c0935k == null || (arrayList = c0935k.f4126i) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i10) {
        return getResources().getString(i10);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final int getTargetRequestCode() {
        C14721c.m76442h(this);
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i10) {
        return getResources().getText(i10);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public LifecycleOwner getViewLifecycleOwner() {
        C1002u0 c1002u0 = this.mViewLifecycleOwner;
        if (c1002u0 != null) {
            return c1002u0;
        }
        C1061w.m5370a("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()");
        return null;
    }

    public AbstractC1063x<LifecycleOwner> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.InterfaceC1018b1
    public C1015a1 getViewModelStore() {
        if (this.mFragmentManager == null) {
            C18248r0.m88772a("Can't access ViewModels from detached fragment");
            return null;
        }
        if (getMinimumMaxLifecycleState() != AbstractC1035j.b.INITIALIZED.ordinal()) {
            return this.mFragmentManager.m4802G0(this);
        }
        C18248r0.m88772a("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        return null;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        initLifecycle();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new C0980j0();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        return fragmentManager != null && fragmentManager.m4817O0(this.mParentFragment);
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        return fragmentManager == null || fragmentManager.m4819P0(this.mParentFragment);
    }

    public boolean isPostponed() {
        C0935k c0935k = this.mAnimationInfo;
        if (c0935k == null) {
            return false;
        }
        return c0935k.f4139v;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.m4825S0();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.m4835X0();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        AbstractC0960a0<?> abstractC0960a0 = this.mHost;
        Activity activityM4949e = abstractC0960a0 == null ? null : abstractC0960a0.m4949e();
        if (activityM4949e != null) {
            this.mCalled = false;
            onAttach(activityM4949e);
        }
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        if (this.mChildFragmentManager.m4823R0(1)) {
            return;
        }
        this.mChildFragmentManager.m4796D();
    }

    public Animation onCreateAnimation(int i10, boolean z10, int i11) {
        return null;
    }

    public Animator onCreateAnimator(int i10, boolean z10, int i11) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.mContentLayoutId;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z10) {
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        AbstractC0960a0<?> abstractC0960a0 = this.mHost;
        Activity activityM4949e = abstractC0960a0 == null ? null : abstractC0960a0.m4949e();
        if (activityM4949e != null) {
            this.mCalled = false;
            onInflate(activityM4949e, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z10) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z10) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z10) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.m4835X0();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            C0991p.m5083a(this, " did not call through to super.onActivityCreated()");
        } else {
            restoreViewState();
            this.mChildFragmentManager.m4903z();
        }
    }

    public void performAttach() {
        Iterator<AbstractC0937m> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().mo4756a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.m4869n(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.m4950f());
        if (!this.mCalled) {
            C0991p.m5083a(this, " did not call through to super.onAttach()");
        } else {
            this.mFragmentManager.m4807J(this);
            this.mChildFragmentManager.m4789A();
        }
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m4794C(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.m4835X0();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.mo5293a(new C0931g());
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.m5337i(AbstractC1035j.a.ON_CREATE);
        } else {
            C0991p.m5083a(this, " did not call through to super.onCreate()");
        }
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z10 = true;
        }
        return this.mChildFragmentManager.m4798E(menu, menuInflater) | z10;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.m4835X0();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C1002u0(this, getViewModelStore(), new Runnable() { // from class: androidx.fragment.app.r
            @Override // java.lang.Runnable
            public final void run() {
                Fragment.m4750j(this.f4378a);
            }
        });
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        C1002u0 c1002u0 = this.mViewLifecycleOwner;
        if (viewOnCreateView == null) {
            if (c1002u0.m5161c()) {
                C18248r0.m88772a("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            } else {
                this.mViewLifecycleOwner = null;
                return;
            }
        }
        c1002u0.m5160b();
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        C1021c1.m5260a(this.mView, this.mViewLifecycleOwner);
        C1024d1.m5262a(this.mView, this.mViewLifecycleOwner);
        C15242g.m78888a(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.m4800F();
        this.mLifecycleRegistry.m5337i(AbstractC1035j.a.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            return;
        }
        C0991p.m5083a(this, " did not call through to super.onDestroy()");
    }

    public void performDestroyView() {
        this.mChildFragmentManager.m4801G();
        if (this.mView != null && this.mViewLifecycleOwner.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            this.mViewLifecycleOwner.m5159a(AbstractC1035j.a.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            C0991p.m5083a(this, " did not call through to super.onDestroyView()");
        } else {
            AbstractC16378a.m82479b(this).mo82481c();
            this.mPerformedCreateView = false;
        }
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            C0991p.m5083a(this, " did not call through to super.onDetach()");
        } else {
            if (this.mChildFragmentManager.m4810K0()) {
                return;
            }
            this.mChildFragmentManager.m4800F();
            this.mChildFragmentManager = new C0980j0();
        }
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z10) {
        onMultiWindowModeChanged(z10);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m4811L(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.m4812M(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.m4816O();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m5159a(AbstractC1035j.a.ON_PAUSE);
        }
        this.mLifecycleRegistry.m5337i(AbstractC1035j.a.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (this.mCalled) {
            return;
        }
        C0991p.m5083a(this, " did not call through to super.onPause()");
    }

    public void performPictureInPictureModeChanged(boolean z10) {
        onPictureInPictureModeChanged(z10);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z10 = true;
        }
        return this.mChildFragmentManager.m4820Q(menu) | z10;
    }

    public void performPrimaryNavigationFragmentChanged() {
        boolean zM4821Q0 = this.mFragmentManager.m4821Q0(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zM4821Q0) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zM4821Q0);
            onPrimaryNavigationFragmentChanged(zM4821Q0);
            this.mChildFragmentManager.m4822R();
        }
    }

    public void performResume() {
        this.mChildFragmentManager.m4835X0();
        this.mChildFragmentManager.m4844c0(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            C0991p.m5083a(this, " did not call through to super.onResume()");
            return;
        }
        C1051r c1051r = this.mLifecycleRegistry;
        AbstractC1035j.a aVar = AbstractC1035j.a.ON_RESUME;
        c1051r.m5337i(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m5159a(aVar);
        }
        this.mChildFragmentManager.m4824S();
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.m4835X0();
        this.mChildFragmentManager.m4844c0(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            C0991p.m5083a(this, " did not call through to super.onStart()");
            return;
        }
        C1051r c1051r = this.mLifecycleRegistry;
        AbstractC1035j.a aVar = AbstractC1035j.a.ON_START;
        c1051r.m5337i(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m5159a(aVar);
        }
        this.mChildFragmentManager.m4826T();
    }

    public void performStop() {
        this.mChildFragmentManager.m4830V();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m5159a(AbstractC1035j.a.ON_STOP);
        }
        this.mLifecycleRegistry.m5337i(AbstractC1035j.a.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (this.mCalled) {
            return;
        }
        C0991p.m5083a(this, " did not call through to super.onStop()");
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.m4832W();
    }

    public final void postponeEnterTransition(long j10, TimeUnit timeUnit) {
        ensureAnimationInfo().f4139v = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            this.mPostponedHandler = fragmentManager.m4901y0().m4952h();
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j10));
    }

    public final <I, O> AbstractC13451b<I> registerForActivityResult(AbstractC13799a<I, O> abstractC13799a, InterfaceC13450a<O> interfaceC13450a) {
        return prepareCallInternal(abstractC13799a, new C0932h(), interfaceC13450a);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i10) {
        if (this.mHost != null) {
            getParentFragmentManager().m4827T0(this, strArr, i10);
        } else {
            C1061w.m5370a("Fragment ", this, " not attached to Activity");
        }
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        C1061w.m5370a("Fragment ", this, " not attached to an activity.");
        return null;
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        C1061w.m5370a("Fragment ", this, " does not have any arguments.");
        return null;
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        C1061w.m5370a("Fragment ", this, " not attached to a context.");
        return null;
    }

    @Deprecated
    public final FragmentManager requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        C1061w.m5370a("Fragment ", this, " not attached to a host.");
        return null;
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            C1061w.m5370a("Fragment ", this, " is not attached to any Fragment or host");
            return null;
        }
        StringBuilder sb2 = new StringBuilder("Fragment ");
        sb2.append(this);
        Context context = getContext();
        sb2.append(" is not a child Fragment, it is directly attached to ");
        sb2.append(context);
        throw new IllegalStateException(sb2.toString());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        C1061w.m5370a("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView().");
        return null;
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.m4870n1(bundle);
        this.mChildFragmentManager.m4796D();
    }

    public void setAllowEnterTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f4134q = Boolean.valueOf(z10);
    }

    public void setAllowReturnTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f4133p = Boolean.valueOf(z10);
    }

    public void setAnimations(int i10, int i11, int i12, int i13) {
        if (this.mAnimationInfo == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        ensureAnimationInfo().f4120c = i10;
        ensureAnimationInfo().f4121d = i11;
        ensureAnimationInfo().f4122e = i12;
        ensureAnimationInfo().f4123f = i13;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager == null || !isStateSaved()) {
            this.mArguments = bundle;
        } else {
            C18248r0.m88772a("Fragment already added and state has been saved");
        }
    }

    public void setEnterSharedElementCallback(AbstractC14459y abstractC14459y) {
        ensureAnimationInfo().f4135r = abstractC14459y;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().f4127j = obj;
    }

    public void setExitSharedElementCallback(AbstractC14459y abstractC14459y) {
        ensureAnimationInfo().f4136s = abstractC14459y;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().f4129l = obj;
    }

    public void setFocusedView(View view) {
        ensureAnimationInfo().f4138u = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z10) {
        if (this.mHasMenu != z10) {
            this.mHasMenu = z10;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.mo4770p();
        }
    }

    public void setInitialSavedState(SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            C18248r0.m88772a("Fragment already added");
            return;
        }
        if (savedState == null || (bundle = savedState.mState) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z10) {
        if (this.mMenuVisible != z10) {
            this.mMenuVisible = z10;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.mo4770p();
            }
        }
    }

    public void setNextTransition(int i10) {
        if (this.mAnimationInfo == null && i10 == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.f4124g = i10;
    }

    public void setPopDirection(boolean z10) {
        if (this.mAnimationInfo == null) {
            return;
        }
        ensureAnimationInfo().f4119b = z10;
    }

    public void setPostOnViewCreatedAlpha(float f10) {
        ensureAnimationInfo().f4137t = f10;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().f4130m = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z10) {
        C14721c.m76444j(this);
        this.mRetainInstance = z10;
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z10) {
            fragmentManager.m4864l(this);
        } else {
            fragmentManager.m4866l1(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().f4128k = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().f4131n = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        ensureAnimationInfo();
        C0935k c0935k = this.mAnimationInfo;
        c0935k.f4125h = arrayList;
        c0935k.f4126i = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().f4132o = obj;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i10) {
        if (fragment != null) {
            C14721c.m76445k(this, fragment, i10);
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        FragmentManager fragmentManager2 = fragment != null ? fragment.mFragmentManager : null;
        if (fragmentManager != null && fragmentManager2 != null && fragmentManager != fragmentManager2) {
            C17283a.m84787a("Fragment ", fragment, " must share the same FragmentManager to be set as a target fragment");
            return;
        }
        for (Fragment targetFragment = fragment; targetFragment != null; targetFragment = targetFragment.getTargetFragment(false)) {
            if (targetFragment.equals(this)) {
                C0989o.m5060a("Setting ", fragment, " as the target of ", this, " would create a target cycle");
                return;
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i10;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z10) {
        C14721c.m76446l(this, z10);
        if (!this.mUserVisibleHint && z10 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            FragmentManager fragmentManager = this.mFragmentManager;
            fragmentManager.m4839Z0(fragmentManager.m4897x(this));
        }
        this.mUserVisibleHint = z10;
        this.mDeferStart = this.mState < 5 && !z10;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z10);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        AbstractC0960a0<?> abstractC0960a0 = this.mHost;
        if (abstractC0960a0 != null) {
            return abstractC0960a0.mo4769m(str);
        }
        return false;
    }

    public void startActivity(Intent intent, Bundle bundle) {
        AbstractC0960a0<?> abstractC0960a0 = this.mHost;
        if (abstractC0960a0 != null) {
            abstractC0960a0.m4954n(this, intent, -1, bundle);
        } else {
            C1061w.m5370a("Fragment ", this, " not attached to Activity");
        }
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        if (this.mHost != null) {
            getParentFragmentManager().m4829U0(this, intent, i10, bundle);
        } else {
            C1061w.m5370a("Fragment ", this, " not attached to Activity");
        }
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        Bundle bundle2;
        if (this.mHost == null) {
            C1061w.m5370a("Fragment ", this, " not attached to Activity");
            return;
        }
        if (FragmentManager.m4776L0(2)) {
            StringBuilder sb2 = new StringBuilder("Fragment ");
            sb2.append(this);
            sb2.append(" received the following in startIntentSenderForResult() requestCode: ");
            sb2.append(i10);
            sb2.append(" IntentSender: ");
            sb2.append(intentSender);
            sb2.append(" fillInIntent: ");
            sb2.append(intent);
            sb2.append(" options: ");
            bundle2 = bundle;
            sb2.append(bundle2);
            Log.v("FragmentManager", sb2.toString());
        } else {
            bundle2 = bundle;
        }
        getParentFragmentManager().m4831V0(this, intentSender, i10, intent, i11, i12, i13, bundle2);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !ensureAnimationInfo().f4139v) {
            return;
        }
        if (this.mHost == null) {
            ensureAnimationInfo().f4139v = false;
        } else if (Looper.myLooper() != this.mHost.m4952h().getLooper()) {
            this.mHost.m4952h().postAtFrontOfQueue(new RunnableC0928d());
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$m */
    public static abstract class AbstractC0937m {
        public AbstractC0937m() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo4756a();

        public /* synthetic */ AbstractC0937m(RunnableC0926b runnableC0926b) {
            this();
        }
    }

    public final String getString(int i10, Object... objArr) {
        return getResources().getString(i10, objArr);
    }

    public final <I, O> AbstractC13451b<I> registerForActivityResult(AbstractC13799a<I, O> abstractC13799a, AbstractC13453d abstractC13453d, InterfaceC13450a<O> interfaceC13450a) {
        return prepareCallInternal(abstractC13799a, new C0933i(abstractC13453d), interfaceC13450a);
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0924a();
        final Bundle mState;

        /* JADX INFO: renamed from: androidx.fragment.app.Fragment$SavedState$a */
        public class C0924a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.mState = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeBundle(this.mState);
        }

        public SavedState(Bundle bundle) {
            this.mState = bundle;
        }
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10) {
        startActivityForResult(intent, i10, null);
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return getTargetFragment(true);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (this.mCalled) {
            if (this.mView != null) {
                this.mViewLifecycleOwner.m5159a(AbstractC1035j.a.ON_CREATE);
                return;
            }
            return;
        }
        C0991p.m5083a(this, " did not call through to super.onViewStateRestored()");
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f4139v = true;
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public Fragment(int i10) {
        this();
        this.mContentLayoutId = i10;
    }
}
