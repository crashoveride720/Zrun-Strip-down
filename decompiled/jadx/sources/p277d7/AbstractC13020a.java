package p277d7;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.InterfaceC1022d;
import androidx.lifecycle.LifecycleOwner;
import p325f7.InterfaceC13587e;
import p490n6.C16427u;
import p490n6.InterfaceC16420n;

/* JADX INFO: renamed from: d7.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13020a<T extends View> implements InterfaceC13023d<T>, InterfaceC13587e, InterfaceC1022d {

    /* JADX INFO: renamed from: a */
    public boolean f73490a;

    @Override // p277d7.InterfaceC13022c
    /* JADX INFO: renamed from: a */
    public void mo70165a(InterfaceC16420n interfaceC16420n) {
        m70171h(interfaceC16420n);
    }

    @Override // p277d7.InterfaceC13022c
    /* JADX INFO: renamed from: b */
    public void mo70166b(InterfaceC16420n interfaceC16420n) {
        m70171h(interfaceC16420n);
    }

    @Override // p277d7.InterfaceC13022c
    /* JADX INFO: renamed from: d */
    public void mo70167d(InterfaceC16420n interfaceC16420n) {
        m70171h(interfaceC16420n);
    }

    @Override // p325f7.InterfaceC13587e
    /* JADX INFO: renamed from: e */
    public abstract Drawable mo70168e();

    /* JADX INFO: renamed from: f */
    public abstract void mo70169f(Drawable drawable);

    /* JADX INFO: renamed from: g */
    public final void m70170g() {
        Object objMo70168e = mo70168e();
        Animatable animatable = objMo70168e instanceof Animatable ? (Animatable) objMo70168e : null;
        if (animatable == null) {
            return;
        }
        if (this.f73490a) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m70171h(InterfaceC16420n interfaceC16420n) {
        Drawable drawableM82654a = interfaceC16420n != null ? C16427u.m82654a(interfaceC16420n, getView().getResources()) : null;
        Object objMo70168e = mo70168e();
        Animatable animatable = objMo70168e instanceof Animatable ? (Animatable) objMo70168e : null;
        if (animatable != null) {
            animatable.stop();
        }
        mo70169f(drawableM82654a);
        m70170g();
    }

    @Override // androidx.lifecycle.InterfaceC1022d
    public void onStart(LifecycleOwner lifecycleOwner) {
        this.f73490a = true;
        m70170g();
    }

    @Override // androidx.lifecycle.InterfaceC1022d
    public void onStop(LifecycleOwner lifecycleOwner) {
        this.f73490a = false;
        m70170g();
    }
}
