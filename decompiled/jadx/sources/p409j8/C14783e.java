package p409j8;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.blankj.utilcode.util.C8196h;

/* JADX INFO: renamed from: j8.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C14783e {
    /* JADX INFO: renamed from: a */
    public static void m76621a(CharSequence charSequence) {
        ((ClipboardManager) C8196h.m43469a().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(C8196h.m43469a().getPackageName(), charSequence));
    }
}
