package com.luck.picture.lib.camera.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.yalantis.ucrop.R$string;
import com.zijun.voicelib.llm.LlmConfig;
import li.InterfaceC15738b;
import li.InterfaceC15739c;
import li.InterfaceC15741e;
import p481mi.C15996d;
import p481mi.C16003k;
import p481mi.C16004l;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC15738b f66036a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15741e f66037b;

    /* JADX INFO: renamed from: c */
    public InterfaceC15739c f66038c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15739c f66039d;

    /* JADX INFO: renamed from: e */
    public C15996d f66040e;

    /* JADX INFO: renamed from: f */
    public C16004l f66041f;

    /* JADX INFO: renamed from: g */
    public C16004l f66042g;

    /* JADX INFO: renamed from: h */
    public C16003k f66043h;

    /* JADX INFO: renamed from: i */
    public ImageView f66044i;

    /* JADX INFO: renamed from: j */
    public ImageView f66045j;

    /* JADX INFO: renamed from: k */
    public TextView f66046k;

    /* JADX INFO: renamed from: l */
    public int f66047l;

    /* JADX INFO: renamed from: m */
    public int f66048m;

    /* JADX INFO: renamed from: n */
    public int f66049n;

    /* JADX INFO: renamed from: o */
    public int f66050o;

    /* JADX INFO: renamed from: p */
    public int f66051p;

    /* JADX INFO: renamed from: com.luck.picture.lib.camera.view.CaptureLayout$a */
    public class C11593a extends AnimatorListenerAdapter {
        public C11593a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CaptureLayout.this.f66042g.setClickable(true);
            CaptureLayout.this.f66041f.setClickable(true);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.camera.view.CaptureLayout$b */
    public class C11594b implements InterfaceC15738b {
        public C11594b() {
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: a */
        public void mo63502a(float f10) {
            if (CaptureLayout.this.f66036a != null) {
                CaptureLayout.this.f66036a.mo63502a(f10);
            }
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: b */
        public void mo63503b(long j10) {
            if (CaptureLayout.this.f66036a != null) {
                CaptureLayout.this.f66036a.mo63503b(j10);
            }
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: c */
        public void mo63504c() {
            if (CaptureLayout.this.f66036a != null) {
                CaptureLayout.this.f66036a.mo63504c();
            }
            CaptureLayout.this.m63500s();
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: d */
        public void mo63505d() {
            if (CaptureLayout.this.f66036a != null) {
                CaptureLayout.this.f66036a.mo63505d();
            }
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: e */
        public void mo63506e(long j10) {
            if (CaptureLayout.this.f66036a != null) {
                CaptureLayout.this.f66036a.mo63506e(j10);
            }
            CaptureLayout.this.m63501t();
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: f */
        public void mo63507f() {
            if (CaptureLayout.this.f66036a != null) {
                CaptureLayout.this.f66036a.mo63507f();
            }
            CaptureLayout.this.m63500s();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.camera.view.CaptureLayout$c */
    public class C11595c extends AnimatorListenerAdapter {
        public C11595c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CaptureLayout.this.f66046k.setText(CaptureLayout.this.getCaptureTip());
            CaptureLayout.this.f66046k.setAlpha(1.0f);
        }
    }

    public CaptureLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f66050o = 0;
        this.f66051p = 0;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i11 = getResources().getConfiguration().orientation;
        int i12 = displayMetrics.widthPixels;
        if (i11 == 1) {
            this.f66047l = i12;
        } else {
            this.f66047l = i12 / 2;
        }
        int i13 = (int) (this.f66047l / 4.5f);
        this.f66049n = i13;
        this.f66048m = i13 + ((i13 / 5) * 2) + 100;
        m63493l();
        m63492k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCaptureTip() {
        int buttonFeatures = this.f66040e.getButtonFeatures();
        if (buttonFeatures != 257) {
            return buttonFeatures != 258 ? getContext().getString(R$string.picture_photo_camera) : getContext().getString(R$string.picture_photo_recording);
        }
        return getContext().getString(R$string.picture_photo_pictures);
    }

    /* JADX INFO: renamed from: k */
    public void m63492k() {
        this.f66045j.setVisibility(8);
        this.f66042g.setVisibility(8);
        this.f66041f.setVisibility(8);
    }

    /* JADX INFO: renamed from: l */
    public final void m63493l() {
        setWillNotDraw(false);
        this.f66040e = new C15996d(getContext(), this.f66049n);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f66040e.setLayoutParams(layoutParams);
        this.f66040e.setCaptureListener(new C11594b());
        this.f66042g = new C16004l(getContext(), 1, this.f66049n);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 16;
        layoutParams2.setMargins((this.f66047l / 4) - (this.f66049n / 2), 0, 0, 0);
        this.f66042g.setLayoutParams(layoutParams2);
        this.f66042g.setOnClickListener(new View.OnClickListener() { // from class: mi.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84715a.m63494m(view);
            }
        });
        this.f66041f = new C16004l(getContext(), 2, this.f66049n);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 21;
        layoutParams3.setMargins(0, 0, (this.f66047l / 4) - (this.f66049n / 2), 0);
        this.f66041f.setLayoutParams(layoutParams3);
        this.f66041f.setOnClickListener(new View.OnClickListener() { // from class: mi.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84716a.m63495n(view);
            }
        });
        this.f66043h = new C16003k(getContext(), (int) (this.f66049n / 2.5f));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        layoutParams4.setMargins(this.f66047l / 6, 0, 0, 0);
        this.f66043h.setLayoutParams(layoutParams4);
        this.f66043h.setOnClickListener(new View.OnClickListener() { // from class: mi.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84717a.m63496o(view);
            }
        });
        this.f66044i = new ImageView(getContext());
        int i10 = this.f66049n;
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams((int) (i10 / 2.5f), (int) (i10 / 2.5f));
        layoutParams5.gravity = 16;
        layoutParams5.setMargins(this.f66047l / 6, 0, 0, 0);
        this.f66044i.setLayoutParams(layoutParams5);
        this.f66044i.setOnClickListener(new View.OnClickListener() { // from class: mi.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84718a.m63497p(view);
            }
        });
        this.f66045j = new ImageView(getContext());
        int i11 = this.f66049n;
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams((int) (i11 / 2.5f), (int) (i11 / 2.5f));
        layoutParams6.gravity = 21;
        layoutParams6.setMargins(0, 0, this.f66047l / 6, 0);
        this.f66045j.setLayoutParams(layoutParams6);
        this.f66045j.setOnClickListener(new View.OnClickListener() { // from class: mi.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84719a.m63498q(view);
            }
        });
        this.f66046k = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams7.gravity = 1;
        layoutParams7.setMargins(0, 0, 0, 0);
        this.f66046k.setText(getCaptureTip());
        this.f66046k.setTextColor(-1);
        this.f66046k.setGravity(17);
        this.f66046k.setLayoutParams(layoutParams7);
        addView(this.f66040e);
        addView(this.f66042g);
        addView(this.f66041f);
        addView(this.f66043h);
        addView(this.f66044i);
        addView(this.f66045j);
        addView(this.f66046k);
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m63494m(View view) {
        InterfaceC15741e interfaceC15741e = this.f66037b;
        if (interfaceC15741e != null) {
            interfaceC15741e.cancel();
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m63495n(View view) {
        InterfaceC15741e interfaceC15741e = this.f66037b;
        if (interfaceC15741e != null) {
            interfaceC15741e.mo79815a();
        }
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m63496o(View view) {
        InterfaceC15739c interfaceC15739c = this.f66038c;
        if (interfaceC15739c != null) {
            interfaceC15739c.onClick();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        setMeasuredDimension(this.f66047l, this.f66048m);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m63497p(View view) {
        InterfaceC15739c interfaceC15739c = this.f66038c;
        if (interfaceC15739c != null) {
            interfaceC15739c.onClick();
        }
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m63498q(View view) {
        InterfaceC15739c interfaceC15739c = this.f66039d;
        if (interfaceC15739c != null) {
            interfaceC15739c.onClick();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m63499r() {
        this.f66040e.m81671t();
        this.f66042g.setVisibility(8);
        this.f66041f.setVisibility(8);
        this.f66040e.setVisibility(0);
        this.f66046k.setText(getCaptureTip());
        this.f66046k.setVisibility(0);
        if (this.f66050o != 0) {
            this.f66044i.setVisibility(0);
        } else {
            this.f66043h.setVisibility(0);
        }
        if (this.f66051p != 0) {
            this.f66045j.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m63500s() {
        this.f66046k.setVisibility(4);
    }

    public void setButtonFeatures(int i10) {
        this.f66040e.setButtonFeatures(i10);
        this.f66046k.setText(getCaptureTip());
    }

    public void setCaptureListener(InterfaceC15738b interfaceC15738b) {
        this.f66036a = interfaceC15738b;
    }

    public void setDuration(int i10) {
        this.f66040e.setDuration(i10);
    }

    public void setLeftClickListener(InterfaceC15739c interfaceC15739c) {
        this.f66038c = interfaceC15739c;
    }

    public void setMinDuration(int i10) {
        this.f66040e.setMinDuration(i10);
    }

    public void setRightClickListener(InterfaceC15739c interfaceC15739c) {
        this.f66039d = interfaceC15739c;
    }

    public void setTextWithAnimation(String str) {
        this.f66046k.setText(str);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f66046k, "alpha", LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN);
        objectAnimatorOfFloat.addListener(new C11595c());
        objectAnimatorOfFloat.setDuration(2500L);
        objectAnimatorOfFloat.start();
    }

    public void setTip(String str) {
        this.f66046k.setText(str);
    }

    public void setTypeListener(InterfaceC15741e interfaceC15741e) {
        this.f66037b = interfaceC15741e;
    }

    /* JADX INFO: renamed from: t */
    public void m63501t() {
        if (this.f66050o != 0) {
            this.f66044i.setVisibility(8);
        } else {
            this.f66043h.setVisibility(8);
        }
        if (this.f66051p != 0) {
            this.f66045j.setVisibility(8);
        }
        this.f66040e.setVisibility(8);
        this.f66042g.setVisibility(0);
        this.f66041f.setVisibility(0);
        this.f66042g.setClickable(false);
        this.f66041f.setClickable(false);
        this.f66044i.setVisibility(8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f66042g, "translationX", this.f66047l / 4, LlmConfig.TEMPERATURE_MIN);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f66041f, "translationX", (-this.f66047l) / 4, LlmConfig.TEMPERATURE_MIN);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new C11593a());
        animatorSet.setDuration(500L);
        animatorSet.start();
    }

    public CaptureLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
