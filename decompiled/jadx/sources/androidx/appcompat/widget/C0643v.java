package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.widget.v */
/* JADX INFO: loaded from: classes.dex */
public class C0643v extends SeekBar {

    /* JADX INFO: renamed from: a */
    public final C0645w f2750a;

    public C0643v(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C0636r0.m2754a(this, getContext());
        C0645w c0645w = new C0645w(this);
        this.f2750a = c0645w;
        c0645w.mo2750c(attributeSet, i10);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f2750a.m2770h();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f2750a.m2771i();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f2750a.m2769g(canvas);
    }

    public C0643v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.seekBarStyle);
    }
}
