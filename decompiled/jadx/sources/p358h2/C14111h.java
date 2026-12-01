package p358h2;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.emoji2.text.C0918c;

/* JADX INFO: renamed from: h2.h */
/* JADX INFO: loaded from: classes.dex */
public class C14111h implements TransformationMethod {

    /* JADX INFO: renamed from: a */
    public final TransformationMethod f77923a;

    public C14111h(TransformationMethod transformationMethod) {
        this.f77923a = transformationMethod;
    }

    /* JADX INFO: renamed from: a */
    public TransformationMethod m74329a() {
        return this.f77923a;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f77923a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || C0918c.m4673c().m4679e() != 1) ? charSequence : C0918c.m4673c().m4686p(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z10, int i10, Rect rect) {
        TransformationMethod transformationMethod = this.f77923a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z10, i10, rect);
        }
    }
}
