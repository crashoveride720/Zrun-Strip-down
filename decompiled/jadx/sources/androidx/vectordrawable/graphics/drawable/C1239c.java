package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p426k1.C15182h;
import p426k1.C15185k;
import p470m1.C15846a;
import p614rp.C18248r0;
import p630t1.C18589c;
import p743y0.C20363a;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c */
/* JADX INFO: loaded from: classes.dex */
public class C1239c extends AbstractC1241e implements Animatable {

    /* JADX INFO: renamed from: b */
    public final c f5809b;

    /* JADX INFO: renamed from: c */
    public final Context f5810c;

    /* JADX INFO: renamed from: d */
    public ArgbEvaluator f5811d;

    /* JADX INFO: renamed from: e */
    public d f5812e;

    /* JADX INFO: renamed from: f */
    public Animator.AnimatorListener f5813f;

    /* JADX INFO: renamed from: g */
    public ArrayList<AbstractC1238b> f5814g;

    /* JADX INFO: renamed from: h */
    public final Drawable.Callback f5815h;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$a */
    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C1239c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            C1239c.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C1239c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(C1239c.this.f5814g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC1238b) arrayList.get(i10)).onAnimationEnd(C1239c.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(C1239c.this.f5814g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC1238b) arrayList.get(i10)).onAnimationStart(C1239c.this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$e */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static void m6669a(Object obj) {
            ((AnimatedVectorDrawable) obj).clearAnimationCallbacks();
        }

        /* JADX INFO: renamed from: b */
        public static void m6670b(Object obj, Object obj2) {
            ((AnimatedVectorDrawable) obj).registerAnimationCallback((Animatable2.AnimationCallback) obj2);
        }

        /* JADX INFO: renamed from: c */
        public static boolean m6671c(Object obj, Object obj2) {
            return ((AnimatedVectorDrawable) obj).unregisterAnimationCallback((Animatable2.AnimationCallback) obj2);
        }
    }

    public C1239c(Context context, c cVar, Resources resources) {
        this.f5811d = null;
        this.f5813f = null;
        this.f5814g = null;
        a aVar = new a();
        this.f5815h = aVar;
        this.f5810c = context;
        if (cVar != null) {
            this.f5809b = cVar;
        } else {
            this.f5809b = new c(context, null, aVar, resources);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1239c m6661a(Context context, int i10) {
        C1239c c1239c = new C1239c(context);
        Drawable drawableM78401f = C15182h.m78401f(context.getResources(), i10, context.getTheme());
        C18589c.m89996d(c1239c, "Failed to load drawable");
        drawableM78401f.setCallback(c1239c.f5815h);
        c1239c.f5812e = new d(drawableM78401f.getConstantState());
        c1239c.f5824a = drawableM78401f;
        return c1239c;
    }

    /* JADX INFO: renamed from: c */
    public static void m6662c(AnimatedVectorDrawable animatedVectorDrawable, AbstractC1238b abstractC1238b) {
        e.m6670b(animatedVectorDrawable, abstractC1238b.getPlatformCallback());
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6663g(AnimatedVectorDrawable animatedVectorDrawable, AbstractC1238b abstractC1238b) {
        return e.m6671c(animatedVectorDrawable, abstractC1238b.getPlatformCallback());
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81045a(drawable, theme);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6664b(AbstractC1238b abstractC1238b) {
        if (abstractC1238b == null) {
            return;
        }
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            m6662c((AnimatedVectorDrawable) drawable, abstractC1238b);
            return;
        }
        if (this.f5814g == null) {
            this.f5814g = new ArrayList<>();
        }
        if (this.f5814g.contains(abstractC1238b)) {
            return;
        }
        this.f5814g.add(abstractC1238b);
        if (this.f5813f == null) {
            this.f5813f = new b();
        }
        this.f5809b.f5820c.addListener(this.f5813f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            return C15846a.m81046b(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    public final void m6665d() {
        Animator.AnimatorListener animatorListener = this.f5813f;
        if (animatorListener != null) {
            this.f5809b.f5820c.removeListener(animatorListener);
            this.f5813f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f5809b.f5819b.draw(canvas);
        if (this.f5809b.f5820c.isStarted()) {
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6666e(String str, Animator animator) {
        animator.setTarget(this.f5809b.f5819b.m6676c(str));
        c cVar = this.f5809b;
        if (cVar.f5821d == null) {
            cVar.f5821d = new ArrayList<>();
            this.f5809b.f5822e = new C20363a<>();
        }
        this.f5809b.f5821d.add(animator);
        this.f5809b.f5822e.put(animator, str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m6667f(AbstractC1238b abstractC1238b) {
        if (abstractC1238b == null) {
            return false;
        }
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            m6663g((AnimatedVectorDrawable) drawable, abstractC1238b);
        }
        ArrayList<AbstractC1238b> arrayList = this.f5814g;
        if (arrayList == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(abstractC1238b);
        if (this.f5814g.size() == 0) {
            m6665d();
        }
        return zRemove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f5824a;
        return drawable != null ? C15846a.m81048d(drawable) : this.f5809b.f5819b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5809b.f5818a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f5824a;
        return drawable != null ? C15846a.m81049e(drawable) : this.f5809b.f5819b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f5824a != null) {
            return new d(this.f5824a.getConstantState());
        }
        return null;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f5809b.f5819b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f5809b.f5819b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.getOpacity() : this.f5809b.f5819b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81051g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM78431i = C15185k.m78431i(resources, theme, attributeSet, C1237a.f5800e);
                    int resourceId = typedArrayM78431i.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C1242f c1242fM6674b = C1242f.m6674b(resources, resourceId, theme);
                        C18589c.m89996d(c1242fM6674b, "Failed to load drawable");
                        c1242fM6674b.m6679g(false);
                        c1242fM6674b.setCallback(this.f5815h);
                        C1242f c1242f = this.f5809b.f5819b;
                        if (c1242f != null) {
                            c1242f.setCallback(null);
                        }
                        this.f5809b.f5819b = c1242fM6674b;
                    }
                    typedArrayM78431i.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, C1237a.f5801f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f5810c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            C18248r0.m88772a("Context can't be null when inflating animators");
                            return;
                        }
                        m6666e(string, C1240d.m6672a(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f5809b.m6668a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f5824a;
        return drawable != null ? C15846a.m81052h(drawable) : this.f5809b.f5819b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    @SuppressLint({"NewApi"})
    public boolean isRunning() {
        Drawable drawable = this.f5824a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f5809b.f5820c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.isStateful() : this.f5809b.f5819b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f5809b.f5819b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.setLevel(i10) : this.f5809b.f5819b.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.setState(iArr) : this.f5809b.f5819b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f5809b.f5819b.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81054j(drawable, z10);
        } else {
            this.f5809b.f5819b.setAutoMirrored(z10);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5809b.f5819b.setColorFilter(colorFilter);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81058n(drawable, i10);
        } else {
            this.f5809b.f5819b.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81059o(drawable, colorStateList);
        } else {
            this.f5809b.f5819b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81060p(drawable, mode);
        } else {
            this.f5809b.f5819b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f5809b.f5819b.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    @SuppressLint({"NewApi"})
    public void start() {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f5809b.f5820c.isStarted()) {
                return;
            }
            this.f5809b.f5820c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    @SuppressLint({"NewApi"})
    public void stop() {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f5809b.f5820c.end();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$c */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public int f5818a;

        /* JADX INFO: renamed from: b */
        public C1242f f5819b;

        /* JADX INFO: renamed from: c */
        public AnimatorSet f5820c;

        /* JADX INFO: renamed from: d */
        public ArrayList<Animator> f5821d;

        /* JADX INFO: renamed from: e */
        public C20363a<Animator, String> f5822e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f5818a = cVar.f5818a;
                C1242f c1242f = cVar.f5819b;
                if (c1242f != null) {
                    Drawable.ConstantState constantState = c1242f.getConstantState();
                    if (resources != null) {
                        this.f5819b = (C1242f) constantState.newDrawable(resources);
                    } else {
                        this.f5819b = (C1242f) constantState.newDrawable();
                    }
                    C1242f c1242f2 = (C1242f) this.f5819b.mutate();
                    this.f5819b = c1242f2;
                    c1242f2.setCallback(callback);
                    this.f5819b.setBounds(cVar.f5819b.getBounds());
                    this.f5819b.m6679g(false);
                }
                ArrayList<Animator> arrayList = cVar.f5821d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f5821d = new ArrayList<>(size);
                    this.f5822e = new C20363a<>(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = cVar.f5821d.get(i10);
                        Animator animatorClone = animator.clone();
                        String str = cVar.f5822e.get(animator);
                        animatorClone.setTarget(this.f5819b.m6676c(str));
                        this.f5821d.add(animatorClone);
                        this.f5822e.put(animatorClone, str);
                    }
                    m6668a();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m6668a() {
            if (this.f5820c == null) {
                this.f5820c = new AnimatorSet();
            }
            this.f5820c.playTogether(this.f5821d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5818a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$d */
    public static class d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public final Drawable.ConstantState f5823a;

        public d(Drawable.ConstantState constantState) {
            this.f5823a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f5823a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5823a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1239c c1239c = new C1239c();
            Drawable drawableNewDrawable = this.f5823a.newDrawable();
            c1239c.f5824a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c1239c.f5815h);
            return c1239c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1239c c1239c = new C1239c();
            Drawable drawableNewDrawable = this.f5823a.newDrawable(resources);
            c1239c.f5824a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c1239c.f5815h);
            return c1239c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1239c c1239c = new C1239c();
            Drawable drawableNewDrawable = this.f5823a.newDrawable(resources, theme);
            c1239c.f5824a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c1239c.f5815h);
            return c1239c;
        }
    }

    public C1239c(Context context) {
        this(context, null, null);
    }

    public C1239c() {
        this(null, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
