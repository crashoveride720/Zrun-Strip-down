package com.kongzue.dialogx.util.views;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0812o1;
import androidx.core.view.C0822r;
import androidx.core.view.InterfaceC0795k0;
import com.baidu.p055ar.constants.HttpConstants;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import java.util.List;
import p447l1.C15613h;

/* JADX INFO: loaded from: classes2.dex */
public class FitSystemBarUtils {
    private CallBack callBack;
    private View contentView;
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    RelativePadding relativePaddingCache;
    View.OnLayoutChangeListener rootViewLayoutChangeListener;
    private boolean specialMode;
    private int specialModeImeHeight;
    private boolean inSmoothingPadding = false;
    public boolean safeCutOutPadding = true;
    public boolean smoothPadding = true;

    /* JADX INFO: renamed from: com.kongzue.dialogx.util.views.FitSystemBarUtils$6 */
    public static /* synthetic */ class C115566 {

        /* JADX INFO: renamed from: $SwitchMap$com$kongzue$dialogx$util$views$FitSystemBarUtils$Orientation */
        static final /* synthetic */ int[] f65906x43a445c0;

        static {
            int[] iArr = new int[Orientation.values().length];
            f65906x43a445c0 = iArr;
            try {
                iArr[Orientation.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65906x43a445c0[Orientation.Top.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65906x43a445c0[Orientation.End.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65906x43a445c0[Orientation.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface CallBack {
        int initialPadding(Orientation orientation);

        boolean isEnable(Orientation orientation);

        void unsafeRect(int i10, int i11, int i12, int i13);
    }

    public enum Orientation {
        Start,
        Top,
        End,
        Bottom
    }

    public FitSystemBarUtils(View view, CallBack callBack) {
        this.contentView = view;
        this.callBack = callBack;
        applyWindowInsets();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C0758b2 m63274a(FitSystemBarUtils fitSystemBarUtils, RelativePadding relativePadding, View view, C0758b2 c0758b2) {
        if (fitSystemBarUtils.inSmoothingPadding) {
            return c0758b2;
        }
        fitSystemBarUtils.formatInsets(c0758b2, new RelativePadding(relativePadding));
        return c0758b2;
    }

    private void addListenerWhenImeHeightChanged() {
        this.specialMode = true;
        Activity topActivity = BaseDialog.getTopActivity();
        if (topActivity == null) {
            return;
        }
        final View decorView = topActivity.getWindow().getDecorView();
        if (this.onGlobalLayoutListener != null) {
            decorView.getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kongzue.dialogx.util.views.FitSystemBarUtils.5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Rect rect = new Rect();
                decorView.getWindowVisibleDisplayFrame(rect);
                int height = decorView.getHeight() - rect.bottom;
                if (height != FitSystemBarUtils.this.specialModeImeHeight) {
                    FitSystemBarUtils.this.specialModeImeHeight = height;
                    FitSystemBarUtils.this.log("    FitSystemBarUtils: specialModeImeHeight=" + FitSystemBarUtils.this.specialModeImeHeight);
                    FitSystemBarUtils.this.applyCallBack();
                }
            }
        };
        this.onGlobalLayoutListener = onGlobalLayoutListener;
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    private void applyCallBack(RelativePadding relativePadding) {
        CallBack callBack = this.callBack;
        if (callBack == null) {
            return;
        }
        relativePadding.start += callBack.initialPadding(Orientation.Start);
        relativePadding.top += this.callBack.initialPadding(Orientation.Top);
        relativePadding.end += this.callBack.initialPadding(Orientation.End);
        relativePadding.bottom += this.callBack.initialPadding(Orientation.Bottom);
        relativePadding.applyToView(this.contentView);
        log("    KONGZUE DEBUG DIALOGX FitSystemBarUtils callBack: left=" + relativePadding.start + " top=" + relativePadding.top + " right=" + relativePadding.end + " bottom=" + relativePadding.bottom);
        this.callBack.unsafeRect(relativePadding.start, relativePadding.top, relativePadding.end, relativePadding.bottom + (this.specialMode ? this.specialModeImeHeight : 0));
    }

    public static FitSystemBarUtils attachView(View view) {
        return attachView(view, new CallBack() { // from class: com.kongzue.dialogx.util.views.FitSystemBarUtils.1
            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public int initialPadding(Orientation orientation) {
                return 0;
            }

            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public boolean isEnable(Orientation orientation) {
                return true;
            }

            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public void unsafeRect(int i10, int i11, int i12, int i13) {
            }
        });
    }

    private int checkOrientationAndStatusBarSide() {
        Activity topActivity = BaseDialog.getTopActivity();
        if (topActivity == null || topActivity.getResources().getConfiguration().orientation != 2) {
            return 0;
        }
        int rotation = topActivity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation != 1) {
            return rotation != 3 ? 0 : 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void formatInsets(C0758b2 c0758b2, RelativePadding relativePadding) {
        int iM4281c;
        int iM4282d;
        int iM4280b;
        int iM4281c2;
        C0822r c0822rM3865e;
        this.relativePaddingCache = relativePadding;
        if (!this.safeCutOutPadding || (c0822rM3865e = c0758b2.m3865e()) == null) {
            iM4281c = 0;
            iM4282d = 0;
            iM4280b = 0;
            iM4281c2 = 0;
        } else {
            iM4282d = c0822rM3865e.m4282d();
            iM4280b = c0822rM3865e.m4280b();
            iM4281c2 = c0822rM3865e.m4281c();
            iM4281c = c0822rM3865e.m4281c();
        }
        C15613h c15613hM3866f = c0758b2.m3866f(C0758b2.l.m3923b() | C0758b2.l.m3928g());
        int i10 = c15613hM3866f.f83544a;
        int i11 = c15613hM3866f.f83546c;
        int windowSystemUiVisibility = this.contentView.getRootView().getWindowSystemUiVisibility();
        int i12 = Build.VERSION.SDK_INT;
        boolean z10 = i12 >= 30 || (windowSystemUiVisibility & 4) == 0;
        int i13 = ((i12 >= 30 || (windowSystemUiVisibility & 2) == 0) && (c0758b2.m3876q(C0758b2.l.m3923b()) || c0758b2.m3876q(C0758b2.l.m3926e()))) ? c15613hM3866f.f83547d : 0;
        int i14 = (z10 && c0758b2.m3876q(C0758b2.l.m3927f())) ? c15613hM3866f.f83545b : 0;
        if (isWrongInsets(c15613hM3866f)) {
            log("    FitSystemBarUtils: isWrongInsets try special mode...");
            int iCheckOrientationAndStatusBarSide = checkOrientationAndStatusBarSide();
            if (iCheckOrientationAndStatusBarSide == 0) {
                relativePadding.start = getStatusBarHeight();
                relativePadding.end = getNavigationBarHeight();
            } else if (iCheckOrientationAndStatusBarSide != 1) {
                relativePadding.top = getStatusBarHeight();
                relativePadding.bottom = getNavigationBarHeight();
            } else {
                relativePadding.end = getStatusBarHeight();
                relativePadding.start = getNavigationBarHeight();
            }
            addListenerWhenImeHeightChanged();
        } else {
            if (this.callBack.isEnable(Orientation.Top)) {
                relativePadding.top += Math.max(i14, iM4282d);
            }
            if (this.callBack.isEnable(Orientation.Bottom)) {
                relativePadding.bottom += Math.max(i13, iM4281c);
            }
            boolean z11 = C0762c1.m3952A(this.contentView) == 1;
            if (this.callBack.isEnable(Orientation.Start)) {
                if (z11) {
                    relativePadding.start += Math.max(i11, iM4281c2);
                } else {
                    relativePadding.start += Math.max(i10, iM4280b);
                }
            }
            if (this.callBack.isEnable(Orientation.End)) {
                if (z11) {
                    relativePadding.end += Math.max(i10, iM4280b);
                } else {
                    relativePadding.end += Math.max(i11, iM4281c2);
                }
            }
        }
        applyCallBack(relativePadding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAppTargetSDKVersion() {
        try {
            Context applicationContext = BaseDialog.getApplicationContext();
            return applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 0).targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    private int getNavigationBarHeight() {
        if (isFullScreen()) {
            return 0;
        }
        View view = this.contentView;
        Resources system = (view == null || view.getContext() == null) ? Resources.getSystem() : this.contentView.getContext().getResources();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
        if (identifier > 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private int getStatusBarHeight() {
        if (isFullScreen()) {
            return 0;
        }
        View view = this.contentView;
        Resources system = (view == null || view.getContext() == null) ? Resources.getSystem() : this.contentView.getContext().getResources();
        int identifier = system.getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
        if (identifier > 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private boolean isFullScreen() {
        Activity topActivity = BaseDialog.getTopActivity();
        if (topActivity == null) {
            return false;
        }
        return ((topActivity.getWindow().getAttributes().flags & 1024) == 0 && (topActivity.getWindow().getDecorView().getSystemUiVisibility() & 4) == 0) ? false : true;
    }

    private boolean isWrongInsets(C15613h c15613h) {
        return c15613h.f83545b == 0 && c15613h.f83547d == 0 && c15613h.f83544a == 0 && c15613h.f83546c == 0;
    }

    public void applyWindowInsets() {
        final RelativePadding relativePadding = new RelativePadding(C0762c1.m3962F(this.contentView), this.contentView.getPaddingTop(), C0762c1.m3960E(this.contentView), this.contentView.getPaddingBottom());
        C0762c1.m3955B0(this.contentView, new InterfaceC0795k0() { // from class: com.kongzue.dialogx.util.views.b
            @Override // androidx.core.view.InterfaceC0795k0
            public final C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
                return FitSystemBarUtils.m63274a(this.f65907a, relativePadding, view, c0758b2);
            }
        });
        if (Build.VERSION.SDK_INT >= 30) {
            log("FitSystemBarUtils: setWindowInsetsAnimationCallback");
            C0762c1.m3969I0(this.contentView, new C0812o1.b(1) { // from class: com.kongzue.dialogx.util.views.FitSystemBarUtils.3
                @Override // androidx.core.view.C0812o1.b
                public void onEnd(C0812o1 c0812o1) {
                    FitSystemBarUtils.this.log("FitSystemBarUtils: setWindowInsetsAnimationCallback#onEnd ");
                    FitSystemBarUtils.this.inSmoothingPadding = false;
                    super.onEnd(c0812o1);
                }

                @Override // androidx.core.view.C0812o1.b
                public void onPrepare(C0812o1 c0812o1) {
                    FitSystemBarUtils fitSystemBarUtils = FitSystemBarUtils.this;
                    fitSystemBarUtils.inSmoothingPadding = fitSystemBarUtils.smoothPadding;
                    super.onPrepare(c0812o1);
                }

                @Override // androidx.core.view.C0812o1.b
                public C0758b2 onProgress(C0758b2 c0758b2, List<C0812o1> list) {
                    FitSystemBarUtils.this.log("FitSystemBarUtils: setWindowInsetsAnimationCallback#onProgress: " + c0758b2);
                    FitSystemBarUtils fitSystemBarUtils = FitSystemBarUtils.this;
                    if (fitSystemBarUtils.smoothPadding) {
                        fitSystemBarUtils.formatInsets(c0758b2, new RelativePadding(relativePadding));
                    }
                    return c0758b2;
                }
            });
        }
        if (C0762c1.m3982S(this.contentView)) {
            log("FitSystemBarUtils: AttachedToWindow ok");
            C0762c1.m4013l0(this.contentView);
        } else {
            log("FitSystemBarUtils: wait AttachedToWindow");
            this.contentView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.kongzue.dialogx.util.views.FitSystemBarUtils.4
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    view.removeOnAttachStateChangeListener(this);
                    FitSystemBarUtils.this.log("FitSystemBarUtils: onViewAttachedToWindow");
                    if (Build.VERSION.SDK_INT < 30 || FitSystemBarUtils.this.getAppTargetSDKVersion() < 30) {
                        final View view2 = (View) view.getParent();
                        View.OnLayoutChangeListener onLayoutChangeListener = FitSystemBarUtils.this.rootViewLayoutChangeListener;
                        if (onLayoutChangeListener != null) {
                            view2.removeOnLayoutChangeListener(onLayoutChangeListener);
                        }
                        FitSystemBarUtils.this.rootViewLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.kongzue.dialogx.util.views.FitSystemBarUtils.4.1
                            @Override // android.view.View.OnLayoutChangeListener
                            public void onLayoutChange(View view3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                                WindowInsets rootWindowInsets = view3.getRootView().getRootWindowInsets();
                                ViewOnAttachStateChangeListenerC115544 viewOnAttachStateChangeListenerC115544 = ViewOnAttachStateChangeListenerC115544.this;
                                if (rootWindowInsets == null) {
                                    FitSystemBarUtils.this.log("    FitSystemBarUtils: RootView not get Insets");
                                } else {
                                    FitSystemBarUtils.this.log("    FitSystemBarUtils: RootView get Insets");
                                    FitSystemBarUtils.this.formatInsets(C0758b2.m3859x(rootWindowInsets), new RelativePadding(relativePadding));
                                }
                            }
                        };
                        view2.addOnLayoutChangeListener(FitSystemBarUtils.this.rootViewLayoutChangeListener);
                        view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.kongzue.dialogx.util.views.FitSystemBarUtils.4.2
                            @Override // android.view.View.OnAttachStateChangeListener
                            public void onViewAttachedToWindow(View view3) {
                            }

                            @Override // android.view.View.OnAttachStateChangeListener
                            public void onViewDetachedFromWindow(View view3) {
                                view2.removeOnLayoutChangeListener(FitSystemBarUtils.this.rootViewLayoutChangeListener);
                            }
                        });
                    }
                    C0762c1.m4013l0(view);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }
            });
        }
    }

    public boolean isInSmoothingPadding() {
        return this.inSmoothingPadding;
    }

    public void log(String str) {
        if (DialogXBaseRelativeLayout.debugMode && DialogX.DEBUGMODE) {
            Log.e(">>>", str);
        }
    }

    public static FitSystemBarUtils attachView(View view, CallBack callBack) {
        return new FitSystemBarUtils(view, callBack);
    }

    public static FitSystemBarUtils attachView(View view, final boolean z10, final boolean z11, final boolean z12, final boolean z13) {
        return attachView(view, new CallBack() { // from class: com.kongzue.dialogx.util.views.FitSystemBarUtils.2
            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public int initialPadding(Orientation orientation) {
                return 0;
            }

            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public boolean isEnable(Orientation orientation) {
                int i10 = C115566.f65906x43a445c0[orientation.ordinal()];
                if (i10 == 1) {
                    return z10;
                }
                if (i10 == 2) {
                    return z11;
                }
                if (i10 == 3) {
                    return z12;
                }
                if (i10 != 4) {
                    return false;
                }
                return z13;
            }

            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public void unsafeRect(int i10, int i11, int i12, int i13) {
            }
        });
    }

    public static class RelativePadding {
        int bottom;
        int end;
        int start;
        int top;

        public RelativePadding(RelativePadding relativePadding) {
            this.start = relativePadding.start;
            this.top = relativePadding.top;
            this.end = relativePadding.end;
            this.bottom = relativePadding.bottom;
        }

        public void applyToView(View view) {
            if (view instanceof DialogXBaseRelativeLayout) {
                return;
            }
            C0762c1.m3957C0(view, this.start, this.top, this.end, this.bottom);
        }

        public RelativePadding(int i10, int i11, int i12, int i13) {
            this.start = i10;
            this.top = i11;
            this.end = i12;
            this.bottom = i13;
        }
    }

    private FitSystemBarUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyCallBack() {
        RelativePadding relativePadding = this.relativePaddingCache;
        if (relativePadding != null) {
            applyCallBack(relativePadding);
        }
    }
}
