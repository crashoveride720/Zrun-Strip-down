package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes4.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: A */
    public final View.OnClickListener f63903A;

    /* JADX INFO: renamed from: v */
    public final Chip f63904v;

    /* JADX INFO: renamed from: w */
    public final Chip f63905w;

    /* JADX INFO: renamed from: x */
    public final ClockHandView f63906x;

    /* JADX INFO: renamed from: y */
    public final ClockFaceView f63907y;

    /* JADX INFO: renamed from: z */
    public final MaterialButtonToggleGroup f63908z;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$a */
    public class ViewOnClickListenerC10529a implements View.OnClickListener {
        public ViewOnClickListenerC10529a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m61540c(TimePickerView.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$b */
    public class C10530b extends GestureDetector.SimpleOnGestureListener {
        public C10530b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.m61541d(TimePickerView.this);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$c */
    public class ViewOnTouchListenerC10531c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ GestureDetector f63911a;

        public ViewOnTouchListenerC10531c(GestureDetector gestureDetector) {
            this.f63911a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f63911a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$d */
    public interface InterfaceC10532d {
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$e */
    public interface InterfaceC10533e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63903A = new ViewOnClickListenerC10529a();
        LayoutInflater.from(context).inflate(R$layout.material_timepicker, this);
        this.f63907y = (ClockFaceView) findViewById(R$id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R$id.material_clock_period_toggle);
        this.f63908z = materialButtonToggleGroup;
        materialButtonToggleGroup.m59912b(new MaterialButtonToggleGroup.InterfaceC10318d() { // from class: com.google.android.material.timepicker.e
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC10318d
            /* JADX INFO: renamed from: a */
            public final void mo59937a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                this.f63919a.getClass();
            }
        });
        this.f63904v = (Chip) findViewById(R$id.material_minute_tv);
        this.f63905w = (Chip) findViewById(R$id.material_hour_tv);
        this.f63906x = (ClockHandView) findViewById(R$id.material_clock_hand);
        m61543j();
        m61542i();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC10533e m61540c(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC10532d m61541d(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m61542i() {
        this.f63904v.setTag(R$id.selection_type, 12);
        this.f63905w.setTag(R$id.selection_type, 10);
        this.f63904v.setOnClickListener(this.f63903A);
        this.f63905w.setOnClickListener(this.f63903A);
        this.f63904v.setAccessibilityClassName("android.view.View");
        this.f63905w.setAccessibilityClassName("android.view.View");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: j */
    public final void m61543j() {
        ViewOnTouchListenerC10531c viewOnTouchListenerC10531c = new ViewOnTouchListenerC10531c(new GestureDetector(getContext(), new C10530b()));
        this.f63904v.setOnTouchListener(viewOnTouchListenerC10531c);
        this.f63905w.setOnTouchListener(viewOnTouchListenerC10531c);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.f63905w.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
