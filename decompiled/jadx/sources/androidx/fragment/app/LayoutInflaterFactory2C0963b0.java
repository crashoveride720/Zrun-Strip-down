package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R$styleable;
import androidx.lifecycle.C1061w;
import p403j2.C14721c;

/* JADX INFO: renamed from: androidx.fragment.app.b0 */
/* JADX INFO: loaded from: classes.dex */
public class LayoutInflaterFactory2C0963b0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a */
    public final FragmentManager f4244a;

    /* JADX INFO: renamed from: androidx.fragment.app.b0$a */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0990o0 f4245a;

        public a(C0990o0 c0990o0) {
            this.f4245a = c0990o0;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentM5071k = this.f4245a.m5071k();
            this.f4245a.m5073m();
            AbstractC1012z0.m5193s((ViewGroup) fragmentM5071k.mView.getParent(), LayoutInflaterFactory2C0963b0.this.f4244a).m5208o();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public LayoutInflaterFactory2C0963b0(FragmentManager fragmentManager) {
        this.f4244a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        C0990o0 c0990o0M4897x;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f4244a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(R$styleable.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !C1011z.m5188b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM4859j0 = resourceId != -1 ? this.f4244a.m4859j0(resourceId) : null;
        if (fragmentM4859j0 == null && string != null) {
            fragmentM4859j0 = this.f4244a.m4862k0(string);
        }
        if (fragmentM4859j0 == null && id2 != -1) {
            fragmentM4859j0 = this.f4244a.m4859j0(id2);
        }
        if (fragmentM4859j0 == null) {
            fragmentM4859j0 = this.f4244a.m4895w0().mo4914a(context.getClassLoader(), attributeValue);
            fragmentM4859j0.mFromLayout = true;
            fragmentM4859j0.mFragmentId = resourceId != 0 ? resourceId : id2;
            fragmentM4859j0.mContainerId = id2;
            fragmentM4859j0.mTag = string;
            fragmentM4859j0.mInLayout = true;
            FragmentManager fragmentManager = this.f4244a;
            fragmentM4859j0.mFragmentManager = fragmentManager;
            fragmentM4859j0.mHost = fragmentManager.m4901y0();
            fragmentM4859j0.onInflate(this.f4244a.m4901y0().m4950f(), attributeSet, fragmentM4859j0.mSavedFragmentState);
            c0990o0M4897x = this.f4244a.m4858j(fragmentM4859j0);
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM4859j0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM4859j0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
            }
            fragmentM4859j0.mInLayout = true;
            FragmentManager fragmentManager2 = this.f4244a;
            fragmentM4859j0.mFragmentManager = fragmentManager2;
            fragmentM4859j0.mHost = fragmentManager2.m4901y0();
            fragmentM4859j0.onInflate(this.f4244a.m4901y0().m4950f(), attributeSet, fragmentM4859j0.mSavedFragmentState);
            c0990o0M4897x = this.f4244a.m4897x(fragmentM4859j0);
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM4859j0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        C14721c.m76440f(fragmentM4859j0, viewGroup);
        fragmentM4859j0.mContainer = viewGroup;
        c0990o0M4897x.m5073m();
        c0990o0M4897x.m5070j();
        View view2 = fragmentM4859j0.mView;
        if (view2 == null) {
            C1061w.m5370a("Fragment ", attributeValue, " did not create a view.");
            return null;
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM4859j0.mView.getTag() == null) {
            fragmentM4859j0.mView.setTag(string);
        }
        fragmentM4859j0.mView.addOnAttachStateChangeListener(new a(c0990o0M4897x));
        return fragmentM4859j0.mView;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
