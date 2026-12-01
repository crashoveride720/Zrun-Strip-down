package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class BNVolumeSetView extends LinearLayout implements IVolumeSet {
    private boolean emptyStyle;
    ProgressChangeListaner mListener;
    private SeekBar progressBar;
    private int quietVolume;
    private boolean touchAble;
    private CrossShapeProgressBar volumeAdd;
    private CrossShapeProgressBar volumeSubtract;

    public interface ProgressChangeListaner {
        void progress(int i10);
    }

    public BNVolumeSetView(Context context) {
        super(context);
        this.touchAble = true;
        this.quietVolume = 0;
        this.emptyStyle = false;
        initView(context, null);
    }

    private void changeCrossShapeProgress(CrossShapeProgressBar crossShapeProgressBar) {
        if (this.emptyStyle) {
            crossShapeProgressBar.setProgress(LlmConfig.TEMPERATURE_MIN);
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        crossShapeProgressBar.getLocationOnScreen(iArr);
        this.progressBar.getLocationOnScreen(iArr2);
        int i10 = iArr[0];
        int i11 = iArr2[0];
        int i12 = i10 - i11;
        if (i10 == 0 && i11 == 0) {
            return;
        }
        float width = this.progressBar.getWidth() * ((this.progressBar.getProgress() * 1.0f) / this.progressBar.getMax());
        float f10 = i12;
        if (width < f10) {
            crossShapeProgressBar.setProgress(LlmConfig.TEMPERATURE_MIN);
        } else if (width > i12 + crossShapeProgressBar.getWidth()) {
            crossShapeProgressBar.setProgress(1.0f);
        } else {
            crossShapeProgressBar.setProgress((width - f10) / crossShapeProgressBar.getWidth());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeState(int i10) {
        int iMin = Math.min(Math.max(i10, 0), this.progressBar.getMax());
        this.progressBar.setProgress(iMin);
        changeStyle(iMin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeStyle(int i10) {
        if (i10 != 0) {
            this.quietVolume = i10;
        }
        SeekBar seekBar = this.progressBar;
        if (i10 == 0) {
            seekBar.setProgressDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_volume_progress_normal));
        } else {
            int max = seekBar.getMax();
            SeekBar seekBar2 = this.progressBar;
            if (i10 == max) {
                seekBar2.setProgressDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_volume_progress_full));
            } else {
                seekBar2.setProgressDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_volume_progress_normal));
            }
        }
        this.volumeSubtract.setProgressClickAble(true);
        this.volumeAdd.setProgressClickAble(true);
        if (i10 == 0) {
            this.volumeSubtract.setProgressClickAble(false);
            this.volumeAdd.setProgressClickAble(true);
        }
        if (i10 == this.progressBar.getMax()) {
            this.volumeSubtract.setProgressClickAble(true);
            this.volumeAdd.setProgressClickAble(false);
        }
        if (this.emptyStyle) {
            this.volumeSubtract.setProgressClickAble(false);
            this.volumeAdd.setProgressClickAble(true);
            this.progressBar.setProgressDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_volume_progress_click_unable));
        }
        if (!this.touchAble) {
            this.volumeSubtract.setProgressClickAble(false);
            this.volumeAdd.setProgressClickAble(false);
        }
        changeCrossShapeProgress(this.volumeSubtract);
        changeCrossShapeProgress(this.volumeAdd);
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVolumeSet
    public int getProgress() {
        return this.progressBar.getProgress();
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVolumeSet
    public int getProgressMax() {
        return this.progressBar.getMax();
    }

    public void initView(Context context, AttributeSet attributeSet) {
        int i10 = 100;
        int i11 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNVolumeSetView);
            i10 = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNVolumeSetView_nsdk_bn_volume_progress_max) ? typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNVolumeSetView_nsdk_bn_volume_progress_max, 100) : 100;
            i11 = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNVolumeSetView_nsdk_bn_volume_progress) ? typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNVolumeSetView_nsdk_bn_volume_progress, 0) : 0;
            typedArrayObtainStyledAttributes.recycle();
        }
        C7080b.m37783a(context, C4662R.layout.nsdk_volume_set_view_layout, this, true);
        this.volumeSubtract = (CrossShapeProgressBar) findViewById(C4662R.id.nsdk_volume_subtract);
        this.volumeAdd = (CrossShapeProgressBar) findViewById(C4662R.id.nsdk_volume_add);
        this.progressBar = (SeekBar) findViewById(C4662R.id.nsdk_volume_progress_bar);
        progressSetMax(i10);
        progressSet(i11);
        this.progressBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.baidu.navisdk.ui.widget.BNVolumeSetView.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i12, boolean z10) {
                ProgressChangeListaner progressChangeListaner = BNVolumeSetView.this.mListener;
                if (progressChangeListaner != null) {
                    progressChangeListaner.progress(i12);
                }
                BNVolumeSetView.this.changeStyle(i12);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        findViewById(C4662R.id.nsdk_volume_layout_subtract).setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNVolumeSetView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BNVolumeSetView bNVolumeSetView = BNVolumeSetView.this;
                ProgressChangeListaner progressChangeListaner = bNVolumeSetView.mListener;
                if (progressChangeListaner != null) {
                    progressChangeListaner.progress(Math.max(bNVolumeSetView.progressBar.getProgress() - 1, 0));
                }
                BNVolumeSetView bNVolumeSetView2 = BNVolumeSetView.this;
                bNVolumeSetView2.changeState(bNVolumeSetView2.progressBar.getProgress() - 1);
            }
        });
        findViewById(C4662R.id.nsdk_volume_layout_add).setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNVolumeSetView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BNVolumeSetView bNVolumeSetView = BNVolumeSetView.this;
                ProgressChangeListaner progressChangeListaner = bNVolumeSetView.mListener;
                if (progressChangeListaner != null) {
                    progressChangeListaner.progress(Math.min(bNVolumeSetView.progressBar.getProgress() + 1, BNVolumeSetView.this.progressBar.getMax()));
                }
                BNVolumeSetView bNVolumeSetView2 = BNVolumeSetView.this;
                bNVolumeSetView2.changeState(bNVolumeSetView2.progressBar.getProgress() + 1);
            }
        });
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        CrossShapeProgressBar crossShapeProgressBar = this.volumeSubtract;
        if (crossShapeProgressBar != null) {
            changeCrossShapeProgress(crossShapeProgressBar);
        }
        CrossShapeProgressBar crossShapeProgressBar2 = this.volumeAdd;
        if (crossShapeProgressBar2 != null) {
            changeCrossShapeProgress(crossShapeProgressBar2);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVolumeSet
    public void progressAdd() {
        changeState(this.progressBar.getProgress() + 1);
    }

    public void progressSet(int i10, boolean z10) {
        this.emptyStyle = z10;
        progressSet(i10);
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVolumeSet
    public void progressSetMax(int i10) {
        this.progressBar.setMax(i10);
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVolumeSet
    public void progressSubtract() {
        changeState(Math.max(this.progressBar.getProgress() - 1, 0));
    }

    public void setEmptyStyle(boolean z10) {
        this.emptyStyle = z10;
        changeStyle(this.progressBar.getProgress());
    }

    public void setSeekBarClickable(boolean z10) {
        this.touchAble = z10;
        this.progressBar.setClickable(z10);
        this.progressBar.setEnabled(z10);
        this.progressBar.setSelected(z10);
        this.progressBar.setFocusable(z10);
        changeStyle(this.progressBar.getProgress());
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVolumeSet
    public void setVolumeChangeListaner(ProgressChangeListaner progressChangeListaner) {
        this.mListener = progressChangeListaner;
    }

    public void updateStyle(boolean z10) {
        changeState(getProgress());
        CrossShapeProgressBar crossShapeProgressBar = this.volumeSubtract;
        if (z10) {
            crossShapeProgressBar.setCrossColor(Color.parseColor("#11141A"));
        } else {
            crossShapeProgressBar.setCrossColor(Color.parseColor("#FFFFFF"));
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVolumeSet
    public void progressSet(int i10) {
        changeState(i10);
    }

    public BNVolumeSetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.touchAble = true;
        this.quietVolume = 0;
        this.emptyStyle = false;
        initView(context, attributeSet);
    }

    public BNVolumeSetView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.touchAble = true;
        this.quietVolume = 0;
        this.emptyStyle = false;
        initView(context, attributeSet);
    }
}
