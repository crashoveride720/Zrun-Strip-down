package com.kongzue.dialogx.util.views;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import androidx.core.view.C0758b2;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.DialogXBaseBottomDialog;
import com.kongzue.dialogx.interfaces.NoTouchInterface;
import com.kongzue.dialogx.interfaces.OnSafeInsetsChangeListener;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import p447l1.C15613h;

/* JADX INFO: loaded from: classes2.dex */
public class DialogXBaseRelativeLayout extends RelativeLayout {
    public static boolean debugMode = false;
    private boolean autoUnsafePlacePadding;
    int[] extraPadding;
    private FitSystemBarUtils fitSystemBarUtils;
    private boolean focusable;
    private boolean interceptBack;
    private boolean isInited;
    boolean isLightMode;
    float nowBkgAlphaValue;
    private PrivateBackPressedListener onBackPressedListener;
    private OnLifecycleCallBack onLifecycleCallBack;
    private OnSafeInsetsChangeListener onSafeInsetsChangeListener;
    private WeakReference<BaseDialog> parentDialog;
    private WeakReference<View> requestFocusView;
    boolean touch;
    float touchDownX;
    float touchDownY;
    protected Rect unsafePlace;

    /* JADX INFO: renamed from: com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout$2 */
    public static /* synthetic */ class C115502 {

        /* JADX INFO: renamed from: $SwitchMap$com$kongzue$dialogx$util$views$FitSystemBarUtils$Orientation */
        static final /* synthetic */ int[] f65905x43a445c0;

        static {
            int[] iArr = new int[FitSystemBarUtils.Orientation.values().length];
            f65905x43a445c0 = iArr;
            try {
                iArr[FitSystemBarUtils.Orientation.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65905x43a445c0[FitSystemBarUtils.Orientation.Top.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65905x43a445c0[FitSystemBarUtils.Orientation.End.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65905x43a445c0[FitSystemBarUtils.Orientation.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static abstract class OnLifecycleCallBack {
        public abstract void onDismiss();

        public void onShow() {
        }
    }

    public interface PrivateBackPressedListener {
        boolean onBackPressed();
    }

    public DialogXBaseRelativeLayout(Context context) {
        super(context);
        this.autoUnsafePlacePadding = true;
        this.focusable = true;
        this.interceptBack = true;
        this.isInited = false;
        this.unsafePlace = new Rect();
        this.isLightMode = true;
        this.extraPadding = new int[4];
        init(null);
    }

    private void init(AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT >= 29) {
            setForceDarkAllowed(false);
        }
        if (this.isInited) {
            return;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C11401R.styleable.DialogXBaseRelativeLayout);
            this.focusable = typedArrayObtainStyledAttributes.getBoolean(C11401R.styleable.DialogXBaseRelativeLayout_baseFocusable, true);
            this.autoUnsafePlacePadding = typedArrayObtainStyledAttributes.getBoolean(C11401R.styleable.DialogXBaseRelativeLayout_autoSafeArea, true);
            this.interceptBack = typedArrayObtainStyledAttributes.getBoolean(C11401R.styleable.DialogXBaseRelativeLayout_interceptBack, true);
            typedArrayObtainStyledAttributes.recycle();
            this.isInited = true;
        }
        if (this.focusable) {
            setFocusable(true);
            setFocusableInTouchMode(true);
        }
        setBkgAlpha(LlmConfig.TEMPERATURE_MIN);
        if (getParentDialog() != null && getParentDialog().getDialogImplMode() != DialogX.IMPL_MODE.VIEW) {
            setFitsSystemWindows(true);
        }
        setClipChildren(false);
        setClipToPadding(false);
        log("KONGZUE DEBUG DIALOGX: create fitSystemBarUtils");
        this.fitSystemBarUtils = FitSystemBarUtils.attachView(this, new FitSystemBarUtils.CallBack() { // from class: com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.1
            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public int initialPadding(FitSystemBarUtils.Orientation orientation) {
                int i10 = C115502.f65905x43a445c0[orientation.ordinal()];
                if (i10 == 1) {
                    return DialogXBaseRelativeLayout.this.extraPadding[0];
                }
                if (i10 == 2) {
                    return DialogXBaseRelativeLayout.this.extraPadding[1];
                }
                if (i10 == 3) {
                    return DialogXBaseRelativeLayout.this.extraPadding[2];
                }
                if (i10 != 4) {
                    return 0;
                }
                return DialogXBaseRelativeLayout.this.extraPadding[3];
            }

            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public boolean isEnable(FitSystemBarUtils.Orientation orientation) {
                return true;
            }

            @Override // com.kongzue.dialogx.util.views.FitSystemBarUtils.CallBack
            public void unsafeRect(int i10, int i11, int i12, int i13) {
                DialogXBaseRelativeLayout.this.log("KONGZUE DEBUG DIALOGX: unsafeRect t=" + i11 + " b=" + i13);
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = DialogXBaseRelativeLayout.this;
                if (dialogXBaseRelativeLayout.unsafePlace == null) {
                    dialogXBaseRelativeLayout.unsafePlace = new Rect();
                }
                C15613h c15613h = null;
                if (DialogXBaseRelativeLayout.this.getRootWindowInsets() != null) {
                    C0758b2 c0758b2M3859x = C0758b2.m3859x(DialogXBaseRelativeLayout.this.getRootWindowInsets());
                    boolean zM3876q = c0758b2M3859x.m3876q(C0758b2.l.m3926e());
                    if (!c0758b2M3859x.m3876q(C0758b2.l.m3923b()) && zM3876q) {
                        C15613h c15613hM3866f = c0758b2M3859x.m3866f(C0758b2.l.m3928g());
                        if (c15613hM3866f.f83547d != i13 || c15613hM3866f.f83545b != i11 || c15613hM3866f.f83544a != i10 || c15613hM3866f.f83546c != i12) {
                            c15613h = c15613hM3866f;
                        }
                    }
                }
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout2 = DialogXBaseRelativeLayout.this;
                if (c15613h != null) {
                    dialogXBaseRelativeLayout2.unsafePlace.left = Math.max(c15613h.f83544a, i10);
                    DialogXBaseRelativeLayout.this.unsafePlace.top = Math.max(c15613h.f83545b, i11);
                    DialogXBaseRelativeLayout.this.unsafePlace.right = Math.max(c15613h.f83546c, i12);
                    DialogXBaseRelativeLayout.this.unsafePlace.bottom = Math.max(c15613h.f83547d, i13);
                } else {
                    Rect rect = dialogXBaseRelativeLayout2.unsafePlace;
                    rect.left = i10;
                    rect.top = i11;
                    rect.right = i12;
                    rect.bottom = i13;
                }
                if (DialogXBaseRelativeLayout.this.onSafeInsetsChangeListener != null) {
                    DialogXBaseRelativeLayout.this.onSafeInsetsChangeListener.onChange(DialogXBaseRelativeLayout.this.unsafePlace);
                }
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout3 = DialogXBaseRelativeLayout.this;
                Rect rect2 = dialogXBaseRelativeLayout3.unsafePlace;
                dialogXBaseRelativeLayout3.setUnsafePadding(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        });
    }

    public void bindFocusView(View view) {
        if (view != this) {
            this.requestFocusView = new WeakReference<>(view);
        }
    }

    @Override // android.view.View
    public boolean callOnClick() {
        if (isEnabled()) {
            return super.callOnClick();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        PrivateBackPressedListener privateBackPressedListener;
        log("#dispatchKeyEvent: KeyCode=" + keyEvent.getKeyCode());
        return (isAttachedToWindow() && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4 && this.interceptBack && (privateBackPressedListener = this.onBackPressedListener) != null) ? privateBackPressedListener.onBackPressed() : super.dispatchKeyEvent(keyEvent);
    }

    public FitSystemBarUtils getFitSystemBarUtils() {
        return this.fitSystemBarUtils;
    }

    public OnSafeInsetsChangeListener getOnSafeInsetsChangeListener() {
        return this.onSafeInsetsChangeListener;
    }

    public BaseDialog getParentDialog() {
        WeakReference<BaseDialog> weakReference = this.parentDialog;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int getRootPaddingBottom() {
        return this.extraPadding[3];
    }

    public int getRootPaddingLeft() {
        return this.extraPadding[0];
    }

    public int getRootPaddingRight() {
        return this.extraPadding[2];
    }

    public int getRootPaddingTop() {
        return this.extraPadding[1];
    }

    public float getSafeHeight() {
        int measuredHeight = getMeasuredHeight();
        Rect rect = this.unsafePlace;
        return (measuredHeight - rect.bottom) - rect.top;
    }

    public Rect getUnsafePlace() {
        return this.unsafePlace;
    }

    public int getUseAreaHeight() {
        return getHeight() - getRootPaddingBottom();
    }

    public int getUseAreaWidth() {
        return getWidth() - getRootPaddingRight();
    }

    public boolean isAutoUnsafePlacePadding() {
        return this.autoUnsafePlacePadding;
    }

    public boolean isBaseFocusable() {
        return this.focusable;
    }

    public boolean isInterceptBack() {
        return this.interceptBack;
    }

    public void log(String str) {
        if (debugMode && DialogX.DEBUGMODE) {
            Log.e(">>>", str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || getParentDialog() == null || getParentDialog().getOwnActivity() == null) {
            return;
        }
        OnLifecycleCallBack onLifecycleCallBack = this.onLifecycleCallBack;
        if (onLifecycleCallBack != null) {
            onLifecycleCallBack.onShow();
        }
        this.isLightMode = (getResources().getConfiguration().uiMode & 48) == 16;
        if (this.focusable) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.isLightMode == ((configuration.uiMode & 48) == 16) || DialogX.globalTheme != DialogX.THEME.AUTO || getParentDialog() == null) {
            return;
        }
        getParentDialog().restartDialog();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        OnLifecycleCallBack onLifecycleCallBack = this.onLifecycleCallBack;
        if (onLifecycleCallBack != null) {
            onLifecycleCallBack.onDismiss();
        }
        this.onSafeInsetsChangeListener = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.touch = true;
            this.touchDownX = motionEvent.getX();
            this.touchDownY = motionEvent.getY();
        } else if (action == 1 && this.touch && findFocus() != this && getParentDialog() != null) {
            float fDip2px = getParentDialog().dip2px(5.0f);
            if (Math.abs(motionEvent.getX() - this.touchDownX) <= fDip2px && Math.abs(motionEvent.getY() - this.touchDownY) <= fDip2px) {
                callOnClick();
            }
        }
        if (getParentDialog() instanceof NoTouchInterface) {
            return super.onTouchEvent(motionEvent);
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 2);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        if (isEnabled()) {
            return super.performClick();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        WeakReference<View> weakReference;
        if (getParentDialog() != null && (getParentDialog() instanceof NoTouchInterface)) {
            return false;
        }
        if (i10 == 130 && (weakReference = this.requestFocusView) != null && weakReference.get() != null && this.requestFocusView.get() != this) {
            return this.requestFocusView.get().requestFocus();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || viewFindFocus == this) {
            return super.requestFocus(i10, rect);
        }
        viewFindFocus.requestFocus();
        return true;
    }

    public void requestFocusOnResume() {
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || viewFindFocus == this) {
            requestFocus();
        } else {
            viewFindFocus.requestFocus();
        }
    }

    public DialogXBaseRelativeLayout setAutoUnsafePlacePadding(boolean z10) {
        this.autoUnsafePlacePadding = z10;
        return this;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        drawable.setAlpha((int) (this.nowBkgAlphaValue * 255.0f));
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        setBackground(new ColorDrawable(i10));
    }

    public DialogXBaseRelativeLayout setBkgAlpha(float f10) {
        this.nowBkgAlphaValue = f10;
        if (getBackground() != null) {
            getBackground().mutate().setAlpha((int) (f10 * 255.0f));
        }
        return this;
    }

    public DialogXBaseRelativeLayout setInterceptBack(boolean z10) {
        this.interceptBack = z10;
        return this;
    }

    public DialogXBaseRelativeLayout setOnBackPressedListener(PrivateBackPressedListener privateBackPressedListener) {
        this.onBackPressedListener = privateBackPressedListener;
        return this;
    }

    public DialogXBaseRelativeLayout setOnLifecycleCallBack(OnLifecycleCallBack onLifecycleCallBack) {
        this.onLifecycleCallBack = onLifecycleCallBack;
        return this;
    }

    public DialogXBaseRelativeLayout setOnSafeInsetsChangeListener(OnSafeInsetsChangeListener onSafeInsetsChangeListener) {
        this.onSafeInsetsChangeListener = onSafeInsetsChangeListener;
        return this;
    }

    public DialogXBaseRelativeLayout setParentDialog(BaseDialog baseDialog) {
        this.parentDialog = new WeakReference<>(baseDialog);
        if (baseDialog != null && baseDialog.getDialogImplMode() != DialogX.IMPL_MODE.VIEW) {
            setFitsSystemWindows(true);
        }
        if (this.unsafePlace == null) {
            log("KONGZUE DEBUG DIALOGX: setParentDialog() unsafePlace is null");
            return this;
        }
        log("KONGZUE DEBUG DIALOGX: setParentDialog()=" + getParentDialog());
        Rect rect = this.unsafePlace;
        setUnsafePadding(rect.left, rect.top, rect.right, rect.bottom);
        return this;
    }

    public void setRootPadding(int i10, int i11, int i12, int i13) {
        int[] iArr = this.extraPadding;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
    }

    public void setUnsafePadding(int i10, int i11, int i12, int i13) {
        log("KONGZUE DEBUG DIALOGX: setUnsafePadding=" + getParentDialog() + " t=" + i11 + " b=" + i13);
        if (getParentDialog() instanceof DialogXBaseBottomDialog) {
            log("  KONGZUE DEBUG DIALOGX: isDialogXBaseBottomDialog");
            ViewGroup viewGroup = (ViewGroup) findViewById(C11401R.id.bkg);
            if (!((DialogXBaseBottomDialog) getParentDialog()).isBottomNonSafetyAreaBySelf() && viewGroup != null) {
                log("    KONGZUE DEBUG DIALOGX: bkgView.setPadding b=" + i13);
                viewGroup.setPadding(0, 0, 0, i13);
            }
            i13 = 0;
        }
        if (isAutoUnsafePlacePadding()) {
            log("  KONGZUE DEBUG DIALOGX: root.setPadding t=" + i11 + " b=" + i13);
            setPadding(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 == 8 && getAlpha() == LlmConfig.TEMPERATURE_MIN) {
            setAlpha(0.01f);
        }
        super.setVisibility(i10);
    }

    public DialogXBaseRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.autoUnsafePlacePadding = true;
        this.focusable = true;
        this.interceptBack = true;
        this.isInited = false;
        this.unsafePlace = new Rect();
        this.isLightMode = true;
        this.extraPadding = new int[4];
        init(attributeSet);
    }

    public DialogXBaseRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.autoUnsafePlacePadding = true;
        this.focusable = true;
        this.interceptBack = true;
        this.isInited = false;
        this.unsafePlace = new Rect();
        this.isLightMode = true;
        this.extraPadding = new int[4];
        init(attributeSet);
    }
}
