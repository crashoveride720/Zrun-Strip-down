package eg;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R$attr;
import p400j.C14704d;

/* JADX INFO: renamed from: eg.a */
/* JADX INFO: loaded from: classes4.dex */
public class C13368a {

    /* JADX INFO: renamed from: a */
    public static final int[] f75193a = {R.attr.theme, R$attr.theme};

    /* JADX INFO: renamed from: b */
    public static final int[] f75194b = {R$attr.materialThemeOverlay};

    /* JADX INFO: renamed from: a */
    public static int m71799a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f75193a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* JADX INFO: renamed from: b */
    public static int m71800b(Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f75194b, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: c */
    public static Context m71801c(Context context, AttributeSet attributeSet, int i10, int i11) {
        int iM71800b = m71800b(context, attributeSet, i10, i11);
        boolean z10 = (context instanceof C14704d) && ((C14704d) context).m76365c() == iM71800b;
        if (iM71800b == 0 || z10) {
            return context;
        }
        C14704d c14704d = new C14704d(context, iM71800b);
        int iM71799a = m71799a(context, attributeSet);
        if (iM71799a != 0) {
            c14704d.getTheme().applyStyle(iM71799a, true);
        }
        return c14704d;
    }
}
