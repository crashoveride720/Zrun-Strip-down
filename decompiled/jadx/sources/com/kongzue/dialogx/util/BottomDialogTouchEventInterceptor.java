package com.kongzue.dialogx.util;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.dialogs.BottomDialog;
import com.kongzue.dialogx.interfaces.BottomDialogSlideEventLifecycleCallback;
import com.kongzue.dialogx.interfaces.ScrollController;

/* JADX INFO: loaded from: classes2.dex */
public class BottomDialogTouchEventInterceptor {
    private float bkgOldY;
    private float bkgTouchDownY;
    private int oldMode;
    private float scrolledY;
    private boolean isBkgTouched = false;
    private boolean onlyRestrictingSlideTouchEventsToScrollLayoutAreas = false;

    public BottomDialogTouchEventInterceptor(BottomDialog bottomDialog, BottomDialog.DialogImpl dialogImpl) {
        refresh(bottomDialog, dialogImpl);
    }

    private int dip2px(float f10) {
        return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean touchInScrollView(View view, ScrollController scrollController, MotionEvent motionEvent) {
        View view2 = (View) scrollController;
        RectF rectF = new RectF();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view2.getLocationInWindow(iArr);
        view.getLocationInWindow(iArr2);
        float f10 = iArr[0] - iArr2[0];
        rectF.left = f10;
        rectF.top = iArr[1] - iArr2[1];
        rectF.right = f10 + view2.getWidth();
        rectF.bottom = rectF.top + view2.getHeight();
        return motionEvent.getX() >= rectF.left && motionEvent.getX() <= rectF.right && motionEvent.getY() >= rectF.top && motionEvent.getY() <= rectF.bottom;
    }

    public boolean isOnlyRestrictingSlideTouchEventsToScrollLayoutAreas() {
        return this.onlyRestrictingSlideTouchEventsToScrollLayoutAreas;
    }

    public void refresh(final BottomDialog bottomDialog, final BottomDialog.DialogImpl dialogImpl) {
        final View view;
        if (bottomDialog == null || dialogImpl == null || (view = dialogImpl.bkg) == null || dialogImpl.scrollView == null) {
            return;
        }
        if (!bottomDialog.isAllowInterceptTouch()) {
            if (dialogImpl.scrollView != null) {
                dialogImpl.scrollView.lockScroll(false);
            }
            view.setOnTouchListener(null);
        } else {
            if (isOnlyRestrictingSlideTouchEventsToScrollLayoutAreas()) {
                dialogImpl.bkg.setOnTouchListener(null);
                view = (View) dialogImpl.scrollView;
            }
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.kongzue.dialogx.util.BottomDialogTouchEventInterceptor.1
                /* JADX WARN: Code duplicated, block: B:35:0x00db  */
                /* JADX WARN: Code duplicated, block: B:37:0x0109  */
                /* JADX WARN: Code duplicated, block: B:39:0x0127  */
                /* JADX WARN: Code duplicated, block: B:40:0x012c  */
                /* JADX WARN: Code duplicated, block: B:42:0x013c  */
                /* JADX WARN: Code duplicated, block: B:43:0x0159  */
                /* JADX WARN: Code duplicated, block: B:45:0x016f  */
                /* JADX WARN: Code duplicated, block: B:46:0x0173  */
                /* JADX WARN: Code duplicated, block: B:48:0x0183  */
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    float f10;
                    float f11;
                    BottomDialog.DialogImpl dialogImpl2;
                    float y10;
                    float f12;
                    BottomDialog.DialogImpl dialogImpl3;
                    float y11;
                    float f13;
                    BottomDialog.DialogImpl dialogImpl4;
                    if ((bottomDialog.getDialogLifecycleCallback() instanceof BottomDialogSlideEventLifecycleCallback) && ((BottomDialogSlideEventLifecycleCallback) bottomDialog.getDialogLifecycleCallback()).onSlideTouchEvent(bottomDialog, view2, motionEvent)) {
                        return true;
                    }
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        BottomDialogTouchEventInterceptor.this.bkgTouchDownY = motionEvent.getY();
                        BottomDialogTouchEventInterceptor.this.isBkgTouched = true;
                        BottomDialogTouchEventInterceptor.this.bkgOldY = dialogImpl.boxBkg.getY();
                    } else if (action == 1) {
                        BottomDialogTouchEventInterceptor.this.scrolledY = dialogImpl.scrollView.getScrollDistance();
                        BottomDialogTouchEventInterceptor.this.isBkgTouched = false;
                        f10 = BottomDialogTouchEventInterceptor.this.bkgOldY;
                        f11 = dialogImpl.boxRoot.getUnsafePlace().top;
                        dialogImpl2 = dialogImpl;
                        if (f10 == f11) {
                            y11 = dialogImpl2.boxBkg.getY();
                            f13 = dialogImpl.boxRoot.getUnsafePlace().top;
                            dialogImpl4 = dialogImpl;
                            if (y11 > f13 + dialogImpl4.bkgEnterAimY + DialogX.touchSlideTriggerThreshold) {
                                dialogImpl4.preDismiss();
                            } else if (dialogImpl4.boxBkg.getY() != BottomDialogTouchEventInterceptor.this.bkgOldY) {
                                RelativeLayout relativeLayout = dialogImpl.boxBkg;
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), dialogImpl.bkgEnterAimY);
                                objectAnimatorOfFloat.setDuration(300L);
                                objectAnimatorOfFloat.start();
                            }
                        } else {
                            y10 = dialogImpl2.boxBkg.getY();
                            f12 = BottomDialogTouchEventInterceptor.this.bkgOldY + DialogX.touchSlideTriggerThreshold;
                            dialogImpl3 = dialogImpl;
                            if (y10 > f12) {
                                dialogImpl3.preDismiss();
                            } else if (dialogImpl3.boxBkg.getY() != BottomDialogTouchEventInterceptor.this.bkgOldY) {
                                RelativeLayout relativeLayout2 = dialogImpl.boxBkg;
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout2, "y", relativeLayout2.getY(), dialogImpl.boxRoot.getUnsafePlace().top);
                                objectAnimatorOfFloat2.setDuration(300L);
                                objectAnimatorOfFloat2.start();
                            }
                        }
                    } else if (action != 2) {
                        if (action == 3) {
                            BottomDialogTouchEventInterceptor.this.scrolledY = dialogImpl.scrollView.getScrollDistance();
                            BottomDialogTouchEventInterceptor.this.isBkgTouched = false;
                            f10 = BottomDialogTouchEventInterceptor.this.bkgOldY;
                            f11 = dialogImpl.boxRoot.getUnsafePlace().top;
                            dialogImpl2 = dialogImpl;
                            if (f10 == f11) {
                                y11 = dialogImpl2.boxBkg.getY();
                                f13 = dialogImpl.boxRoot.getUnsafePlace().top;
                                dialogImpl4 = dialogImpl;
                                if (y11 > f13 + dialogImpl4.bkgEnterAimY + DialogX.touchSlideTriggerThreshold) {
                                    dialogImpl4.preDismiss();
                                } else if (dialogImpl4.boxBkg.getY() != BottomDialogTouchEventInterceptor.this.bkgOldY) {
                                    RelativeLayout relativeLayout3 = dialogImpl.boxBkg;
                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(relativeLayout3, "y", relativeLayout3.getY(), dialogImpl.bkgEnterAimY);
                                    objectAnimatorOfFloat3.setDuration(300L);
                                    objectAnimatorOfFloat3.start();
                                }
                            } else {
                                y10 = dialogImpl2.boxBkg.getY();
                                f12 = BottomDialogTouchEventInterceptor.this.bkgOldY + DialogX.touchSlideTriggerThreshold;
                                dialogImpl3 = dialogImpl;
                                if (y10 > f12) {
                                    dialogImpl3.preDismiss();
                                } else if (dialogImpl3.boxBkg.getY() != BottomDialogTouchEventInterceptor.this.bkgOldY) {
                                    RelativeLayout relativeLayout4 = dialogImpl.boxBkg;
                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(relativeLayout4, "y", relativeLayout4.getY(), dialogImpl.boxRoot.getUnsafePlace().top);
                                    objectAnimatorOfFloat4.setDuration(300L);
                                    objectAnimatorOfFloat4.start();
                                }
                            }
                        }
                    } else if (BottomDialogTouchEventInterceptor.this.isBkgTouched && bottomDialog.isAllowInterceptTouch()) {
                        float y12 = (dialogImpl.boxBkg.getY() + motionEvent.getY()) - BottomDialogTouchEventInterceptor.this.bkgTouchDownY;
                        if (dialogImpl.scrollView.isCanScroll() && BottomDialogTouchEventInterceptor.this.touchInScrollView(view, dialogImpl.scrollView, motionEvent)) {
                            float f14 = dialogImpl.boxRoot.getUnsafePlace().top;
                            BottomDialog.DialogImpl dialogImpl5 = dialogImpl;
                            if (y12 <= f14) {
                                dialogImpl5.scrollView.lockScroll(false);
                                BottomDialog.DialogImpl dialogImpl6 = dialogImpl;
                                dialogImpl6.boxBkg.setY(dialogImpl6.boxRoot.getUnsafePlace().top);
                            } else if (dialogImpl5.scrollView.getScrollDistance() == 0) {
                                dialogImpl.scrollView.lockScroll(true);
                                dialogImpl.boxBkg.setY(y12);
                            } else {
                                BottomDialogTouchEventInterceptor.this.bkgTouchDownY = motionEvent.getY();
                            }
                        } else {
                            float f15 = dialogImpl.boxRoot.getUnsafePlace().top;
                            BottomDialog.DialogImpl dialogImpl7 = dialogImpl;
                            if (y12 > f15) {
                                dialogImpl7.boxBkg.setY(y12);
                                return true;
                            }
                            dialogImpl7.boxBkg.setY(dialogImpl7.boxRoot.getUnsafePlace().top);
                        }
                    }
                    return false;
                }
            });
        }
    }

    public BottomDialogTouchEventInterceptor setOnlyRestrictingSlideTouchEventsToScrollLayoutAreas(boolean z10) {
        this.onlyRestrictingSlideTouchEventsToScrollLayoutAreas = z10;
        return this;
    }
}
