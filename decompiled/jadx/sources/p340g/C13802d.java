package p340g;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: g.d */
/* JADX INFO: loaded from: classes.dex */
public class C13802d extends AbstractC13799a<String[], Uri> {
    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo4918a(Context context, String[] strArr) {
        context.getClass();
        strArr.getClass();
        Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
        type.getClass();
        return type;
    }

    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AbstractC13799a.a<Uri> mo73245b(Context context, String[] strArr) {
        context.getClass();
        strArr.getClass();
        return null;
    }

    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Uri mo4919c(int i10, Intent intent) {
        if (i10 != -1) {
            intent = null;
        }
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }
}
