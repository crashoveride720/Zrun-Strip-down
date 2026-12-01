package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.app.C0522q;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0602c;
import androidx.appcompat.widget.C0608e;
import androidx.appcompat.widget.C0637s;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textfield.C10518w;
import p285dg.C13078a;
import wf.C19713a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialComponentsViewInflater extends C0522q {
    @Override // androidx.appcompat.app.C0522q
    /* JADX INFO: renamed from: c */
    public C0602c mo1995c(Context context, AttributeSet attributeSet) {
        return new C10518w(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C0522q
    /* JADX INFO: renamed from: d */
    public AppCompatButton mo1996d(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C0522q
    /* JADX INFO: renamed from: e */
    public C0608e mo1997e(Context context, AttributeSet attributeSet) {
        return new MaterialCheckBox(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C0522q
    /* JADX INFO: renamed from: k */
    public C0637s mo2003k(Context context, AttributeSet attributeSet) {
        return new C19713a(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C0522q
    /* JADX INFO: renamed from: o */
    public AppCompatTextView mo2007o(Context context, AttributeSet attributeSet) {
        return new C13078a(context, attributeSet);
    }
}
