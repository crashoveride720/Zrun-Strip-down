package com.kongzue.dialogx.dialogs;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.DialogXStyle;
import com.kongzue.dialogx.interfaces.OnBackPressedListener;
import com.kongzue.dialogx.interfaces.OnBackgroundMaskClickListener;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class GuideDialog extends CustomDialog {
    int[] baseViewLocCache;
    protected int[] baseViewLocationCoordinateCompensation;
    protected Integer maskColor;
    protected OnDialogButtonClickListener<GuideDialog> onStageLightPathClickListener;
    protected float stageLightFilletRadius;
    Paint stageLightPaint;
    View stageLightPathStub;
    protected STAGE_LIGHT_TYPE stageLightType;
    protected Drawable tipImage;

    /* JADX INFO: renamed from: com.kongzue.dialogx.dialogs.GuideDialog$3 */
    public static /* synthetic */ class C114533 {

        /* JADX INFO: renamed from: $SwitchMap$com$kongzue$dialogx$dialogs$GuideDialog$STAGE_LIGHT_TYPE */
        static final /* synthetic */ int[] f65888x7ee17c2b;

        static {
            int[] iArr = new int[STAGE_LIGHT_TYPE.values().length];
            f65888x7ee17c2b = iArr;
            try {
                iArr[STAGE_LIGHT_TYPE.CIRCLE_OUTSIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65888x7ee17c2b[STAGE_LIGHT_TYPE.CIRCLE_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65888x7ee17c2b[STAGE_LIGHT_TYPE.RECTANGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65888x7ee17c2b[STAGE_LIGHT_TYPE.SQUARE_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65888x7ee17c2b[STAGE_LIGHT_TYPE.SQUARE_OUTSIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum STAGE_LIGHT_TYPE {
        RECTANGLE,
        SQUARE_OUTSIDE,
        SQUARE_INSIDE,
        CIRCLE_OUTSIDE,
        CIRCLE_INSIDE
    }

    public GuideDialog() {
        this.stageLightType = STAGE_LIGHT_TYPE.CIRCLE_OUTSIDE;
        this.maskColor = null;
        this.baseViewLocationCoordinateCompensation = new int[4];
        this.enterAnimResId = C11401R.anim.anim_dialogx_alpha_enter;
        this.exitAnimResId = C11401R.anim.anim_dialogx_default_exit;
        this.alignViewGravity = 81;
    }

    public static GuideDialog build() {
        return new GuideDialog();
    }

    private Paint getStageLightPaint() {
        if (this.stageLightPaint == null) {
            Paint paint = new Paint();
            this.stageLightPaint = paint;
            paint.setColor(-65536);
            this.stageLightPaint.setStyle(Paint.Style.FILL);
            this.stageLightPaint.setAntiAlias(true);
        }
        return this.stageLightPaint;
    }

    public static GuideDialog show(int i10, CustomDialog.ALIGN align) {
        GuideDialog guideDialog = new GuideDialog(i10, align);
        guideDialog.align = align;
        return guideDialog.show();
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public int[] getBaseViewLocationCoordinateCompensation() {
        return this.baseViewLocationCoordinateCompensation;
    }

    public int getBaseViewLocationCoordinateCompensationBottom() {
        return this.baseViewLocationCoordinateCompensation[3];
    }

    public int getBaseViewLocationCoordinateCompensationLeft() {
        return this.baseViewLocationCoordinateCompensation[0];
    }

    public int getBaseViewLocationCoordinateCompensationRight() {
        return this.baseViewLocationCoordinateCompensation[2];
    }

    public int getBaseViewLocationCoordinateCompensationTop() {
        return this.baseViewLocationCoordinateCompensation[1];
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public CustomDialog.DialogImpl getDialogImpl() {
        return this.dialogImpl;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public DialogXAnimInterface<CustomDialog> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    public OnDialogButtonClickListener<GuideDialog> getOnStageLightPathClickListener() {
        return this.onStageLightPathClickListener;
    }

    public float getStageLightFilletRadius() {
        return this.stageLightFilletRadius;
    }

    public STAGE_LIGHT_TYPE getStageLightType() {
        return this.stageLightType;
    }

    public Drawable getTipImage() {
        return this.tipImage;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void onDialogRefreshUI() {
        super.onDialogRefreshUI();
        if (this.onBindView == null && this.tipImage != null) {
            getDialogImpl().boxCustom.setFocusable(false);
            getDialogImpl().boxCustom.setFocusableInTouchMode(false);
            getDialogImpl().boxCustom.setOnClickListener(null);
            getDialogImpl().boxCustom.setClickable(false);
            ImageView imageView = new ImageView(getOwnActivity());
            imageView.setImageDrawable(this.tipImage);
            imageView.setAdjustViewBounds(true);
            imageView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            OnBindView<CustomDialog> onBindView = new OnBindView<CustomDialog>(imageView) { // from class: com.kongzue.dialogx.dialogs.GuideDialog.1
                @Override // com.kongzue.dialogx.interfaces.OnBindView
                public void onBind(CustomDialog customDialog, View view) {
                }
            };
            this.onBindView = onBindView;
            onBindView.bindParent(getDialogImpl().boxCustom, this.f65886me);
        }
        if (getOnStageLightPathClickListener() != null && baseView() != null) {
            View view = new View(getOwnActivity());
            this.stageLightPathStub = view;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.GuideDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GuideDialog.this.getOnStageLightPathClickListener().onClick(GuideDialog.this, view2)) {
                        return;
                    }
                    GuideDialog.this.dismiss();
                }
            });
            getDialogImpl().boxRoot.addView(this.stageLightPathStub);
            return;
        }
        View view2 = this.stageLightPathStub;
        if (view2 == null || !(view2.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) this.stageLightPathStub.getParent()).removeView(this.stageLightPathStub);
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void onDialogShow() {
        super.onDialogShow();
        if (baseView() == null) {
            Integer num = this.maskColor;
            super.setMaskColor(num == null ? getColor(C11401R.color.black50) : num.intValue());
        }
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public void onGetBaseViewLoc(int[] iArr) {
        if (Arrays.equals(iArr, this.baseViewLocCache) || getDialogImpl() == null) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getDialogImpl().boxRoot.getWidth(), getDialogImpl().boxRoot.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i10 = iArr[0];
        int[] iArr2 = this.baseViewLocationCoordinateCompensation;
        int i11 = i10 + iArr2[0];
        int i12 = iArr[1] + iArr2[1];
        int i13 = iArr[2] + iArr2[2];
        int i14 = iArr[3] + iArr2[3];
        int i15 = i13 / 2;
        int i16 = i14 / 2;
        View view = this.stageLightPathStub;
        if (view != null) {
            float f10 = i11;
            if (view.getX() != f10 || this.stageLightPathStub.getY() != i12) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.stageLightPathStub.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(i13, i14);
                } else {
                    layoutParams.width = i13;
                    layoutParams.height = i14;
                }
                this.stageLightPathStub.setLayoutParams(layoutParams);
                this.stageLightPathStub.setX(f10);
                this.stageLightPathStub.setY(i12);
            }
        }
        int i17 = C114533.f65888x7ee17c2b[this.stageLightType.ordinal()];
        if (i17 == 1) {
            canvas.drawCircle(i11 + i15, i12 + i16, (int) Math.sqrt((i15 * i15) + (i16 * i16)), getStageLightPaint());
        } else if (i17 == 2) {
            canvas.drawCircle(i11 + i15, i12 + i16, Math.min(i13, i14) / 2, getStageLightPaint());
        } else if (i17 == 3) {
            RectF rectF = new RectF(i11, i12, i11 + i13, i12 + i14);
            float f11 = this.stageLightFilletRadius;
            canvas.drawRoundRect(rectF, f11, f11, getStageLightPaint());
        } else if (i17 == 4) {
            int iMin = Math.min(i13, i14);
            int i18 = i11 + i15;
            int i19 = iMin / 2;
            int i20 = i18 - i19;
            int i21 = (i12 + i16) - i19;
            RectF rectF2 = new RectF(i20, i21, i20 + iMin, i21 + iMin);
            float f12 = this.stageLightFilletRadius;
            canvas.drawRoundRect(rectF2, f12, f12, getStageLightPaint());
        } else if (i17 == 5) {
            int iMax = Math.max(i13, i14);
            int i22 = i11 + i15;
            int i23 = iMax / 2;
            int i24 = i22 - i23;
            int i25 = (i12 + i16) - i23;
            RectF rectF3 = new RectF(i24, i25, i24 + iMax, i25 + iMax);
            float f13 = this.stageLightFilletRadius;
            canvas.drawRoundRect(rectF3, f13, f13, getStageLightPaint());
        }
        this.stageLightPaint.setXfermode(null);
        Integer num = this.maskColor;
        canvas.drawColor(num == null ? getColor(C11401R.color.black50) : num.intValue(), PorterDuff.Mode.SRC_OUT);
        getDialogImpl().boxRoot.setBackground(new BitmapDrawable(getResources(), bitmapCreateBitmap));
        this.baseViewLocCache = Arrays.copyOf(iArr, 4);
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog removeCustomView() {
        this.onBindView.clean();
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setAlignBaseViewGravity(int i10) {
        this.alignViewGravity = i10;
        if (baseView() != null) {
            this.baseViewLoc = new int[4];
            baseView().getLocationInWindow(this.baseViewLoc);
        }
        setFullScreen(true);
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setAutoUnsafePlacePadding(boolean z10) {
        this.autoUnsafePlacePadding = z10;
        refreshUI();
        return this;
    }

    public GuideDialog setBaseViewLocationCoordinateCompensation(int i10) {
        this.baseViewLocationCoordinateCompensation = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public GuideDialog setBaseViewLocationCoordinateCompensationBottom(int i10) {
        this.baseViewLocationCoordinateCompensation[3] = i10;
        refreshUI();
        return this;
    }

    public GuideDialog setBaseViewLocationCoordinateCompensationLeft(int i10) {
        this.baseViewLocationCoordinateCompensation[0] = i10;
        refreshUI();
        return this;
    }

    public GuideDialog setBaseViewLocationCoordinateCompensationRight(int i10) {
        this.baseViewLocationCoordinateCompensation[2] = i10;
        refreshUI();
        return this;
    }

    public GuideDialog setBaseViewLocationCoordinateCompensationTop(int i10) {
        this.baseViewLocationCoordinateCompensation[1] = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setBaseViewMargin(int i10, int i11, int i12, int i13) {
        this.marginRelativeBaseView = new int[]{i10, i11, i12, i13};
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setBaseViewMarginBottom(int i10) {
        this.marginRelativeBaseView[3] = i10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setBaseViewMarginLeft(int i10) {
        this.marginRelativeBaseView[0] = i10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setBaseViewMarginRight(int i10) {
        this.marginRelativeBaseView[2] = i10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setBaseViewMarginTop(int i10) {
        this.marginRelativeBaseView[1] = i10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setCancelable(boolean z10) {
        this.privateCancelable = z10 ? BaseDialog.BOOLEAN.TRUE : BaseDialog.BOOLEAN.FALSE;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setCustomView(OnBindView<CustomDialog> onBindView) {
        this.onBindView = onBindView;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setDialogLifecycleCallback(DialogLifecycleCallback<CustomDialog> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65886me);
        }
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public /* bridge */ /* synthetic */ CustomDialog setDialogXAnimImpl(DialogXAnimInterface dialogXAnimInterface) {
        return setDialogXAnimImpl((DialogXAnimInterface<CustomDialog>) dialogXAnimInterface);
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setFullScreen(boolean z10) {
        this.autoUnsafePlacePadding = !this.autoUnsafePlacePadding;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setHeight(int i10) {
        this.height = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setMaskColor(int i10) {
        this.maskColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setOnBackPressedListener(OnBackPressedListener<CustomDialog> onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public /* bridge */ /* synthetic */ CustomDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener onBackgroundMaskClickListener) {
        return setOnBackgroundMaskClickListener((OnBackgroundMaskClickListener<CustomDialog>) onBackgroundMaskClickListener);
    }

    public GuideDialog setOnStageLightPathClickListener(OnDialogButtonClickListener<GuideDialog> onDialogButtonClickListener) {
        this.onStageLightPathClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public GuideDialog setStageLightFilletRadius(float f10) {
        this.stageLightFilletRadius = f10;
        refreshUI();
        return this;
    }

    public GuideDialog setStageLightType(STAGE_LIGHT_TYPE stage_light_type) {
        this.stageLightType = stage_light_type;
        refreshUI();
        return this;
    }

    public GuideDialog setTipImage(Bitmap bitmap) {
        this.tipImage = new BitmapDrawable(getResources(), bitmap);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setWidth(int i10) {
        this.width = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setAlign(CustomDialog.ALIGN align) {
        this.align = align;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setAnimResId(int i10, int i11) {
        this.enterAnimResId = i10;
        this.exitAnimResId = i11;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setBkgInterceptTouch(boolean z10) {
        this.bkgInterceptTouch = z10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setDialogXAnimImpl(DialogXAnimInterface<CustomDialog> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setEnterAnimDuration(long j10) {
        this.enterAnimDuration = j10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setEnterAnimResId(int i10) {
        this.enterAnimResId = i10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setExitAnimDuration(long j10) {
        this.exitAnimDuration = j10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setExitAnimResId(int i10) {
        this.exitAnimResId = i10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener<CustomDialog> onBackgroundMaskClickListener) {
        this.onBackgroundMaskClickListener = onBackgroundMaskClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setStyle(DialogXStyle dialogXStyle) {
        this.style = dialogXStyle;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setTheme(DialogX.THEME theme) {
        this.theme = theme;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public /* bridge */ /* synthetic */ CustomDialog setCustomView(OnBindView onBindView) {
        return setCustomView((OnBindView<CustomDialog>) onBindView);
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public /* bridge */ /* synthetic */ CustomDialog setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        return setOnBackPressedListener((OnBackPressedListener<CustomDialog>) onBackPressedListener);
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setBaseViewMargin(int[] iArr) {
        this.marginRelativeBaseView = iArr;
        return this;
    }

    public GuideDialog setBaseViewLocationCoordinateCompensation(int[] iArr) {
        this.baseViewLocationCoordinateCompensation = iArr;
        return this;
    }

    public GuideDialog setBaseViewLocationCoordinateCompensation(int i10, int i11, int i12, int i13) {
        this.baseViewLocationCoordinateCompensation = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public /* bridge */ /* synthetic */ CustomDialog setDialogLifecycleCallback(DialogLifecycleCallback dialogLifecycleCallback) {
        return setDialogLifecycleCallback((DialogLifecycleCallback<CustomDialog>) dialogLifecycleCallback);
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    public static GuideDialog show(OnBindView<CustomDialog> onBindView) {
        GuideDialog guideDialog = new GuideDialog(onBindView);
        guideDialog.show();
        return guideDialog;
    }

    public GuideDialog setTipImage(int i10) {
        this.tipImage = getResources().getDrawable(i10);
        refreshUI();
        return this;
    }

    public static GuideDialog show(OnBindView<CustomDialog> onBindView, CustomDialog.ALIGN align) {
        GuideDialog guideDialog = new GuideDialog(onBindView);
        guideDialog.align = align;
        guideDialog.show();
        return guideDialog;
    }

    public GuideDialog setTipImage(Drawable drawable) {
        this.tipImage = drawable;
        refreshUI();
        return this;
    }

    public static GuideDialog show(int i10) {
        return new GuideDialog(i10).show();
    }

    public static GuideDialog show(Bitmap bitmap) {
        return new GuideDialog(bitmap).show();
    }

    public static GuideDialog show(Drawable drawable) {
        return new GuideDialog(drawable).show();
    }

    public static GuideDialog show(Bitmap bitmap, CustomDialog.ALIGN align) {
        GuideDialog guideDialog = new GuideDialog(bitmap, align);
        guideDialog.align = align;
        return guideDialog.show();
    }

    public static GuideDialog show(Drawable drawable, CustomDialog.ALIGN align) {
        return new GuideDialog(drawable, align).show();
    }

    public static GuideDialog show(View view, STAGE_LIGHT_TYPE stage_light_type) {
        return new GuideDialog(view, stage_light_type).show();
    }

    public GuideDialog(View view, STAGE_LIGHT_TYPE stage_light_type) {
        this();
        baseView(view);
        this.stageLightType = stage_light_type;
    }

    public static GuideDialog show(View view, STAGE_LIGHT_TYPE stage_light_type, OnBindView<CustomDialog> onBindView, int i10) {
        return new GuideDialog(view, stage_light_type, onBindView, i10).show();
    }

    public static GuideDialog show(View view, STAGE_LIGHT_TYPE stage_light_type, int i10, int i11) {
        return new GuideDialog(view, stage_light_type, i10, i11).show();
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setAlignBaseViewGravity(View view, int i10) {
        baseView(view);
        this.alignViewGravity = i10;
        int[] iArr = new int[4];
        this.baseViewLoc = iArr;
        view.getLocationInWindow(iArr);
        setFullScreen(true);
        return this;
    }

    public static GuideDialog show(View view, STAGE_LIGHT_TYPE stage_light_type, Bitmap bitmap, int i10) {
        return new GuideDialog(view, stage_light_type, bitmap, i10).show();
    }

    public GuideDialog(View view, STAGE_LIGHT_TYPE stage_light_type, OnBindView<CustomDialog> onBindView, int i10) {
        this();
        baseView(view);
        this.stageLightType = stage_light_type;
        this.onBindView = onBindView;
        this.alignViewGravity = i10;
    }

    public static GuideDialog show(View view, STAGE_LIGHT_TYPE stage_light_type, Drawable drawable, int i10) {
        return new GuideDialog(view, stage_light_type, drawable, i10).show();
    }

    public static GuideDialog show(View view, int i10) {
        return new GuideDialog(view, i10).show();
    }

    public static GuideDialog show(View view, Bitmap bitmap) {
        return new GuideDialog(view, bitmap).show();
    }

    public static GuideDialog show(View view, Drawable drawable) {
        return new GuideDialog(view, drawable).show();
    }

    public GuideDialog setAlignBaseViewGravity(View view) {
        baseView(view);
        int[] iArr = new int[4];
        this.baseViewLoc = iArr;
        view.getLocationInWindow(iArr);
        setFullScreen(true);
        return this;
    }

    public static GuideDialog show(View view, STAGE_LIGHT_TYPE stage_light_type, int i10) {
        return new GuideDialog(view, stage_light_type, i10).show();
    }

    public GuideDialog(View view, STAGE_LIGHT_TYPE stage_light_type, int i10, int i11) {
        this();
        baseView(view);
        this.tipImage = getResources().getDrawable(i10);
        this.stageLightType = stage_light_type;
        this.alignViewGravity = i11;
    }

    public static GuideDialog show(View view, STAGE_LIGHT_TYPE stage_light_type, Bitmap bitmap) {
        return new GuideDialog(view, stage_light_type, bitmap).show();
    }

    public static GuideDialog show(View view, STAGE_LIGHT_TYPE stage_light_type, Drawable drawable) {
        return new GuideDialog(view, stage_light_type, drawable).show();
    }

    public static GuideDialog show(View view, int i10, int i11) {
        return new GuideDialog(view, i10, i11).show();
    }

    public static GuideDialog show(View view, Bitmap bitmap, int i10) {
        return new GuideDialog(view, bitmap, i10).show();
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog setAlignBaseViewGravity(View view, int i10, int i11, int i12, int i13, int i14) {
        this.marginRelativeBaseView = new int[]{i11, i12, i13, i14};
        return setAlignBaseViewGravity(view, i10);
    }

    public static GuideDialog show(View view, Drawable drawable, int i10) {
        return new GuideDialog(view, drawable, i10).show();
    }

    public GuideDialog(View view, STAGE_LIGHT_TYPE stage_light_type, Bitmap bitmap, int i10) {
        this();
        baseView(view);
        this.tipImage = new BitmapDrawable(getResources(), bitmap);
        this.stageLightType = stage_light_type;
        this.alignViewGravity = i10;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public GuideDialog show() {
        super.show();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.CustomDialog
    public GuideDialog show(Activity activity) {
        super.show(activity);
        return this;
    }

    public GuideDialog(View view, STAGE_LIGHT_TYPE stage_light_type, Drawable drawable, int i10) {
        this();
        baseView(view);
        this.tipImage = drawable;
        this.stageLightType = stage_light_type;
        this.alignViewGravity = i10;
    }

    public GuideDialog(int i10) {
        this();
        this.tipImage = getResources().getDrawable(i10);
    }

    public GuideDialog(Bitmap bitmap) {
        this();
        this.tipImage = new BitmapDrawable(getResources(), bitmap);
    }

    public GuideDialog(Drawable drawable) {
        this();
        this.tipImage = drawable;
    }

    public GuideDialog(int i10, CustomDialog.ALIGN align) {
        this();
        this.tipImage = getResources().getDrawable(i10);
        this.align = align;
    }

    public GuideDialog(Bitmap bitmap, CustomDialog.ALIGN align) {
        this();
        this.tipImage = new BitmapDrawable(getResources(), bitmap);
        this.align = align;
    }

    public GuideDialog(Drawable drawable, CustomDialog.ALIGN align) {
        this();
        this.tipImage = drawable;
        this.align = align;
    }

    public GuideDialog(OnBindView<CustomDialog> onBindView) {
        this();
        this.onBindView = onBindView;
    }

    public GuideDialog(OnBindView<CustomDialog> onBindView, CustomDialog.ALIGN align) {
        this();
        this.onBindView = onBindView;
        this.align = align;
    }

    public GuideDialog(View view, int i10) {
        this();
        baseView(view);
        this.tipImage = getResources().getDrawable(i10);
    }

    public GuideDialog(View view, Bitmap bitmap) {
        this();
        baseView(view);
        this.tipImage = new BitmapDrawable(getResources(), bitmap);
    }

    public GuideDialog(View view, Drawable drawable) {
        this();
        baseView(view);
        this.tipImage = drawable;
    }

    public GuideDialog(View view, STAGE_LIGHT_TYPE stage_light_type, int i10) {
        this();
        baseView(view);
        this.stageLightType = stage_light_type;
        this.tipImage = getResources().getDrawable(i10);
    }

    public GuideDialog(View view, STAGE_LIGHT_TYPE stage_light_type, Bitmap bitmap) {
        this();
        baseView(view);
        this.stageLightType = stage_light_type;
        this.tipImage = new BitmapDrawable(getResources(), bitmap);
    }

    public GuideDialog(View view, STAGE_LIGHT_TYPE stage_light_type, Drawable drawable) {
        this();
        baseView(view);
        this.stageLightType = stage_light_type;
        this.tipImage = drawable;
    }

    public GuideDialog(View view, int i10, int i11) {
        this();
        baseView(view);
        this.alignViewGravity = i11;
        this.tipImage = getResources().getDrawable(i10);
    }

    public GuideDialog(View view, Bitmap bitmap, int i10) {
        this();
        baseView(view);
        this.alignViewGravity = i10;
        this.tipImage = new BitmapDrawable(getResources(), bitmap);
    }

    public GuideDialog(View view, Drawable drawable, int i10) {
        this();
        baseView(view);
        this.alignViewGravity = i10;
        this.tipImage = drawable;
    }
}
