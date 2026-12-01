package p683vj;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.io.InputStream;

/* JADX INFO: renamed from: vj.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C19527a {
    /* JADX INFO: renamed from: a */
    public static final InputStream m93707a(Context context, String str) {
        Resources resources;
        AssetManager assets;
        if (str == null || context == null || (resources = context.getResources()) == null || (assets = resources.getAssets()) == null) {
            return null;
        }
        return assets.open(str);
    }
}
