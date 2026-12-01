package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class MatrixImageView extends ImageView {
    private static final String TAG = "MatrixImageView";
    private GestureDetector mGestureDetector;
    public float mImageHeight;
    public float mImageWidth;
    private Matrix mMatrix;

    public class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private final MatrixTouchListener listener;

        public GestureListener(MatrixTouchListener matrixTouchListener) {
            this.listener = matrixTouchListener;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return super.onDoubleTapEvent(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return super.onFling(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return super.onScroll(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            super.onShowPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return super.onSingleTapConfirmed(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return super.onSingleTapUp(motionEvent);
        }
    }

    public class MatrixTouchListener implements View.OnTouchListener {
        private static final int MODE_DRAG = 1;
        private static final int MODE_UNABLE = 3;
        private static final int MODE_ZOOM = 2;
        private float mStartDis;
        float mMaxScale = 6.0f;
        float mDobleClickScale = 2.0f;
        float mMinScale = 1.0f;
        private int mMode = 0;
        private Matrix mCurrentMatrix = new Matrix();
        private PointF startPoint = new PointF();

        public MatrixTouchListener() {
        }

        private float checkDxBound(float[] fArr, float f10) {
            float width = MatrixImageView.this.getWidth();
            float f11 = MatrixImageView.this.mImageWidth;
            float f12 = fArr[0];
            if (f11 * f12 < width) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            float f13 = fArr[2];
            if (f13 + f10 > LlmConfig.TEMPERATURE_MIN) {
                return -f13;
            }
            return f13 + f10 < (-((f11 * f12) - width)) ? (-((f11 * f12) - width)) - f13 : f10;
        }

        private float checkDyBound(float[] fArr, float f10) {
            float height = MatrixImageView.this.getHeight();
            float f11 = MatrixImageView.this.mImageHeight;
            float f12 = fArr[4];
            if (f11 * f12 < height) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            float f13 = fArr[5];
            if (f13 + f10 > LlmConfig.TEMPERATURE_MIN) {
                return -f13;
            }
            return f13 + f10 < (-((f11 * f12) - height)) ? (-((f11 * f12) - height)) - f13 : f10;
        }

        private float checkMaxScale(float f10, float[] fArr) {
            float f11 = fArr[0];
            float f12 = f10 * f11;
            float f13 = this.mMaxScale;
            if (f12 > f13) {
                f10 = f13 / f11;
            } else {
                float f14 = f10 * f11;
                float f15 = this.mMinScale;
                if (f14 < f15) {
                    float f16 = f15 / f11;
                    this.mCurrentMatrix.setScale(f15, f15);
                    return f16;
                }
            }
            this.mCurrentMatrix.postScale(f10, f10, MatrixImageView.this.getWidth() / 2, MatrixImageView.this.getHeight() / 2);
            return f10;
        }

        private boolean checkRest() {
            float[] fArr = new float[9];
            MatrixImageView.this.getImageMatrix().getValues(fArr);
            float f10 = fArr[0];
            MatrixImageView.this.mMatrix.getValues(fArr);
            return f10 < fArr[0];
        }

        private float distance(MotionEvent motionEvent) {
            float x10 = motionEvent.getX(1) - motionEvent.getX(0);
            float y10 = motionEvent.getY(1) - motionEvent.getY(0);
            return (float) Math.sqrt((x10 * x10) + (y10 * y10));
        }

        private void isMatrixEnable() {
            if (MatrixImageView.this.getScaleType() != ImageView.ScaleType.CENTER) {
                MatrixImageView.this.setScaleType(ImageView.ScaleType.MATRIX);
            } else {
                this.mMode = 3;
            }
        }

        private boolean isZoomChanged() {
            float[] fArr = new float[9];
            MatrixImageView.this.getImageMatrix().getValues(fArr);
            float f10 = fArr[0];
            MatrixImageView.this.mMatrix.getValues(fArr);
            return f10 != fArr[0];
        }

        private void reSetMatrix() {
            if (checkRest()) {
                this.mCurrentMatrix.set(MatrixImageView.this.mMatrix);
                MatrixImageView.this.setImageMatrix(this.mCurrentMatrix);
            }
        }

        private void setZoomMatrix(MotionEvent motionEvent) {
            if (motionEvent.getPointerCount() < 2) {
                return;
            }
            float fDistance = distance(motionEvent);
            if (fDistance > 10.0f) {
                float f10 = fDistance / this.mStartDis;
                this.mStartDis = fDistance;
                this.mCurrentMatrix.set(MatrixImageView.this.getImageMatrix());
                float[] fArr = new float[9];
                this.mCurrentMatrix.getValues(fArr);
                checkMaxScale(f10, fArr);
                MatrixImageView.this.setImageMatrix(this.mCurrentMatrix);
                center(true, true);
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0044  */
        public void center(boolean z10, boolean z11) {
            float f10;
            Matrix matrix = new Matrix();
            matrix.set(this.mCurrentMatrix);
            MatrixImageView matrixImageView = MatrixImageView.this;
            float f11 = matrixImageView.mImageWidth;
            float f12 = matrixImageView.mImageHeight;
            float f13 = LlmConfig.TEMPERATURE_MIN;
            RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f11, f12);
            matrix.mapRect(rectF);
            float fHeight = rectF.height();
            float fWidth = rectF.width();
            if (z11) {
                float height = MatrixImageView.this.getHeight();
                float f14 = rectF.top;
                if (fHeight < height) {
                    f10 = ((height - fHeight) / 2.0f) - f14;
                } else if (f14 > LlmConfig.TEMPERATURE_MIN) {
                    f10 = -f14;
                } else {
                    float f15 = rectF.bottom;
                    if (f15 < height) {
                        f10 = height - f15;
                    } else {
                        f10 = 0.0f;
                    }
                }
            } else {
                f10 = 0.0f;
            }
            if (z10) {
                float width = MatrixImageView.this.getWidth();
                float f16 = rectF.left;
                if (fWidth < width) {
                    f13 = ((width - fWidth) / 2.0f) - f16;
                } else if (f16 > LlmConfig.TEMPERATURE_MIN) {
                    f13 = -f16;
                } else {
                    float f17 = rectF.right;
                    if (f17 < width) {
                        f13 = width - f17;
                    }
                }
            }
            this.mCurrentMatrix.postTranslate(f13, f10);
            MatrixImageView.this.setImageMatrix(this.mCurrentMatrix);
        }

        public void onDoubleClick() {
            float f10 = isZoomChanged() ? 1.0f : this.mDobleClickScale;
            this.mCurrentMatrix.set(MatrixImageView.this.mMatrix);
            this.mCurrentMatrix.postScale(f10, f10, MatrixImageView.this.getWidth() / 2, MatrixImageView.this.getHeight() / 2);
            MatrixImageView.this.setImageMatrix(this.mCurrentMatrix);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x002f  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.mMode = 1;
                this.startPoint.set(motionEvent.getX(), motionEvent.getY());
                isMatrixEnable();
            } else if (actionMasked == 1) {
                reSetMatrix();
            } else if (actionMasked == 2) {
                int i10 = this.mMode;
                if (i10 == 2) {
                    setZoomMatrix(motionEvent);
                } else if (i10 == 1) {
                    setDragMatrix(motionEvent);
                }
            } else if (actionMasked == 3) {
                reSetMatrix();
            } else if (actionMasked == 5) {
                if (this.mMode == 3) {
                    return true;
                }
                this.mMode = 2;
                this.mStartDis = distance(motionEvent);
            }
            return MatrixImageView.this.mGestureDetector.onTouchEvent(motionEvent);
        }

        public void setDragMatrix(MotionEvent motionEvent) {
            if (isZoomChanged()) {
                float x10 = motionEvent.getX() - this.startPoint.x;
                float y10 = motionEvent.getY() - this.startPoint.y;
                if (Math.sqrt((x10 * x10) + (y10 * y10)) > 10.0d) {
                    this.startPoint.set(motionEvent.getX(), motionEvent.getY());
                    this.mCurrentMatrix.set(MatrixImageView.this.getImageMatrix());
                    float[] fArr = new float[9];
                    this.mCurrentMatrix.getValues(fArr);
                    this.mCurrentMatrix.postTranslate(checkDxBound(fArr, x10), checkDyBound(fArr, y10));
                    MatrixImageView.this.setImageMatrix(this.mCurrentMatrix);
                }
            }
        }
    }

    public MatrixImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMatrix = new Matrix();
        setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.mMatrix.set(getImageMatrix());
        float[] fArr = new float[9];
        this.mMatrix.getValues(fArr);
        this.mImageWidth /= fArr[0];
        this.mImageHeight = (this.mImageHeight - (fArr[5] * 2.0f)) / fArr[4];
    }

    public void start(float f10, float f11, float f12) {
        MatrixTouchListener matrixTouchListener = new MatrixTouchListener();
        matrixTouchListener.mMaxScale = f10;
        matrixTouchListener.mDobleClickScale = f12;
        matrixTouchListener.mMinScale = f11;
        setOnTouchListener(matrixTouchListener);
        this.mGestureDetector = new GestureDetector(getContext(), new GestureListener(matrixTouchListener));
    }
}
