package com.kongzue.dialogx.util;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.dialogs.FullScreenDialog;
import com.kongzue.dialogx.interfaces.ScrollController;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class FullScreenDialogTouchEventInterceptor {
    private float bkgOldY;
    private float bkgTouchDownY;
    private boolean isBkgTouched = false;

    public FullScreenDialogTouchEventInterceptor(FullScreenDialog fullScreenDialog, FullScreenDialog.DialogImpl dialogImpl) {
        refresh(fullScreenDialog, dialogImpl);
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

    public void refresh(final FullScreenDialog fullScreenDialog, final FullScreenDialog.DialogImpl dialogImpl) {
        if (fullScreenDialog == null || dialogImpl == null || dialogImpl.bkg == null) {
            return;
        }
        boolean zIsAllowInterceptTouch = fullScreenDialog.isAllowInterceptTouch();
        View view = dialogImpl.boxCustom;
        if (zIsAllowInterceptTouch) {
            if (dialogImpl.scrollView != null) {
                view = dialogImpl.bkg;
            }
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.kongzue.dialogx.util.FullScreenDialogTouchEventInterceptor.1
                /* JADX WARN: Code duplicated, block: B:35:0x00be  */
                /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
                /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
                /* JADX WARN: Code duplicated, block: B:40:0x010e  */
                /* JADX WARN: Code duplicated, block: B:42:0x0124  */
                /* JADX WARN: Code duplicated, block: B:43:0x0129  */
                /* JADX WARN: Code duplicated, block: B:44:0x0147  */
                /* JADX WARN: Code duplicated, block: B:46:0x015d  */
                /* JADX WARN: Code duplicated, block: B:47:0x017e  */
                /* JADX WARN: Code duplicated, block: B:49:0x0194  */
                /* JADX WARN: Code duplicated, block: B:50:0x0198  */
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    float f10;
                    float enterY;
                    FullScreenDialog.DialogImpl dialogImpl2;
                    float y10;
                    float f11;
                    FullScreenDialog.DialogImpl dialogImpl3;
                    float y11;
                    float f12;
                    FullScreenDialog.DialogImpl dialogImpl4;
                    float y12;
                    float f13;
                    FullScreenDialog.DialogImpl dialogImpl5;
                    float y13;
                    float enterY2;
                    FullScreenDialog.DialogImpl dialogImpl6;
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        FullScreenDialogTouchEventInterceptor.this.bkgTouchDownY = motionEvent.getY();
                        FullScreenDialogTouchEventInterceptor.this.isBkgTouched = true;
                        FullScreenDialogTouchEventInterceptor.this.bkgOldY = dialogImpl.bkg.getY();
                    } else if (action == 1) {
                        FullScreenDialogTouchEventInterceptor.this.isBkgTouched = false;
                        f10 = FullScreenDialogTouchEventInterceptor.this.bkgOldY;
                        enterY = fullScreenDialog.getDialogImpl().getEnterY();
                        dialogImpl2 = dialogImpl;
                        if (f10 == enterY) {
                            y12 = dialogImpl2.bkg.getY();
                            f13 = DialogX.touchSlideTriggerThreshold;
                            dialogImpl5 = dialogImpl;
                            if (y12 < f13) {
                                MaxRelativeLayout maxRelativeLayout = dialogImpl5.bkg;
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(maxRelativeLayout, "y", maxRelativeLayout.getY(), fullScreenDialog.getDialogImpl().getEnterY());
                                objectAnimatorOfFloat.setDuration(300L);
                                objectAnimatorOfFloat.start();
                            } else {
                                y13 = dialogImpl5.bkg.getY();
                                enterY2 = dialogImpl.getEnterY() + DialogX.touchSlideTriggerThreshold;
                                dialogImpl6 = dialogImpl;
                                if (y13 > enterY2) {
                                    dialogImpl6.preDismiss();
                                } else {
                                    MaxRelativeLayout maxRelativeLayout2 = dialogImpl6.bkg;
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(maxRelativeLayout2, "y", maxRelativeLayout2.getY(), dialogImpl.getEnterY());
                                    objectAnimatorOfFloat2.setDuration(300L);
                                    objectAnimatorOfFloat2.start();
                                }
                            }
                        } else {
                            y10 = dialogImpl2.bkg.getY();
                            f11 = FullScreenDialogTouchEventInterceptor.this.bkgOldY - DialogX.touchSlideTriggerThreshold;
                            dialogImpl3 = dialogImpl;
                            if (y10 < f11) {
                                MaxRelativeLayout maxRelativeLayout3 = dialogImpl3.bkg;
                                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(maxRelativeLayout3, "y", maxRelativeLayout3.getY(), fullScreenDialog.getDialogImpl().getEnterY());
                                objectAnimatorOfFloat3.setDuration(300L);
                                objectAnimatorOfFloat3.start();
                            } else {
                                y11 = dialogImpl3.bkg.getY();
                                f12 = FullScreenDialogTouchEventInterceptor.this.bkgOldY + DialogX.touchSlideTriggerThreshold;
                                dialogImpl4 = dialogImpl;
                                if (y11 > f12) {
                                    dialogImpl4.preDismiss();
                                } else {
                                    MaxRelativeLayout maxRelativeLayout4 = dialogImpl4.bkg;
                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(maxRelativeLayout4, "y", maxRelativeLayout4.getY(), dialogImpl.getEnterY());
                                    objectAnimatorOfFloat4.setDuration(300L);
                                    objectAnimatorOfFloat4.start();
                                }
                            }
                        }
                    } else if (action != 2) {
                        if (action == 3) {
                            FullScreenDialogTouchEventInterceptor.this.isBkgTouched = false;
                            f10 = FullScreenDialogTouchEventInterceptor.this.bkgOldY;
                            enterY = fullScreenDialog.getDialogImpl().getEnterY();
                            dialogImpl2 = dialogImpl;
                            if (f10 == enterY) {
                                y12 = dialogImpl2.bkg.getY();
                                f13 = DialogX.touchSlideTriggerThreshold;
                                dialogImpl5 = dialogImpl;
                                if (y12 < f13) {
                                    MaxRelativeLayout maxRelativeLayout5 = dialogImpl5.bkg;
                                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(maxRelativeLayout5, "y", maxRelativeLayout5.getY(), fullScreenDialog.getDialogImpl().getEnterY());
                                    objectAnimatorOfFloat5.setDuration(300L);
                                    objectAnimatorOfFloat5.start();
                                } else {
                                    y13 = dialogImpl5.bkg.getY();
                                    enterY2 = dialogImpl.getEnterY() + DialogX.touchSlideTriggerThreshold;
                                    dialogImpl6 = dialogImpl;
                                    if (y13 > enterY2) {
                                        dialogImpl6.preDismiss();
                                    } else {
                                        MaxRelativeLayout maxRelativeLayout6 = dialogImpl6.bkg;
                                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(maxRelativeLayout6, "y", maxRelativeLayout6.getY(), dialogImpl.getEnterY());
                                        objectAnimatorOfFloat6.setDuration(300L);
                                        objectAnimatorOfFloat6.start();
                                    }
                                }
                            } else {
                                y10 = dialogImpl2.bkg.getY();
                                f11 = FullScreenDialogTouchEventInterceptor.this.bkgOldY - DialogX.touchSlideTriggerThreshold;
                                dialogImpl3 = dialogImpl;
                                if (y10 < f11) {
                                    MaxRelativeLayout maxRelativeLayout7 = dialogImpl3.bkg;
                                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(maxRelativeLayout7, "y", maxRelativeLayout7.getY(), fullScreenDialog.getDialogImpl().getEnterY());
                                    objectAnimatorOfFloat7.setDuration(300L);
                                    objectAnimatorOfFloat7.start();
                                } else {
                                    y11 = dialogImpl3.bkg.getY();
                                    f12 = FullScreenDialogTouchEventInterceptor.this.bkgOldY + DialogX.touchSlideTriggerThreshold;
                                    dialogImpl4 = dialogImpl;
                                    if (y11 > f12) {
                                        dialogImpl4.preDismiss();
                                    } else {
                                        MaxRelativeLayout maxRelativeLayout8 = dialogImpl4.bkg;
                                        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(maxRelativeLayout8, "y", maxRelativeLayout8.getY(), dialogImpl.getEnterY());
                                        objectAnimatorOfFloat8.setDuration(300L);
                                        objectAnimatorOfFloat8.start();
                                    }
                                }
                            }
                        }
                    } else if (FullScreenDialogTouchEventInterceptor.this.isBkgTouched) {
                        float y14 = (dialogImpl.bkg.getY() + motionEvent.getY()) - FullScreenDialogTouchEventInterceptor.this.bkgTouchDownY;
                        ScrollController scrollController = dialogImpl.scrollView;
                        if (scrollController != null && scrollController.isCanScroll() && FullScreenDialogTouchEventInterceptor.this.touchInScrollView(view2, dialogImpl.scrollView, motionEvent)) {
                            float enterY3 = fullScreenDialog.getDialogImpl().getEnterY();
                            FullScreenDialog.DialogImpl dialogImpl7 = dialogImpl;
                            if (y14 <= enterY3) {
                                if (dialogImpl7.scrollView != null) {
                                    dialogImpl.scrollView.lockScroll(false);
                                }
                                dialogImpl.bkg.setY(fullScreenDialog.getDialogImpl().getEnterY());
                            } else if (dialogImpl7.scrollView.getScrollDistance() == 0) {
                                if (dialogImpl.scrollView != null) {
                                    dialogImpl.scrollView.lockScroll(true);
                                }
                                dialogImpl.bkg.setY(y14);
                            } else {
                                FullScreenDialogTouchEventInterceptor.this.bkgTouchDownY = motionEvent.getY();
                            }
                        } else {
                            if (y14 < fullScreenDialog.getDialogImpl().getEnterY()) {
                                y14 = fullScreenDialog.getDialogImpl().getEnterY();
                            }
                            dialogImpl.bkg.setY(y14);
                        }
                    }
                    return false;
                }
            });
        } else {
            ScrollController scrollController = dialogImpl.scrollView;
            if (scrollController != null) {
                view = dialogImpl.bkg;
            }
            if (scrollController != null) {
                dialogImpl.scrollView.lockScroll(false);
            }
            view.setOnTouchListener(null);
        }
    }
}
