package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.appcompat.widget.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0647x {

    /* JADX INFO: renamed from: a */
    public TextView f2761a;

    /* JADX INFO: renamed from: b */
    public TextClassifier f2762b;

    /* JADX INFO: renamed from: androidx.appcompat.widget.x$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static TextClassifier m2799a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    public C0647x(TextView textView) {
        this.f2761a = (TextView) C18595i.m90007g(textView);
    }

    /* JADX INFO: renamed from: a */
    public TextClassifier m2797a() {
        TextClassifier textClassifier = this.f2762b;
        return textClassifier == null ? a.m2799a(this.f2761a) : textClassifier;
    }

    /* JADX INFO: renamed from: b */
    public void m2798b(TextClassifier textClassifier) {
        this.f2762b = textClassifier;
    }
}
