package p340g;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p765yn.C20803r;

/* JADX INFO: renamed from: g.c */
/* JADX INFO: loaded from: classes.dex */
public class C13801c extends AbstractC13799a<String, List<Uri>> {

    /* JADX INFO: renamed from: a */
    public static final a f76756a = new a(null);

    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo4918a(Context context, String str) {
        context.getClass();
        str.getClass();
        Intent intentPutExtra = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str).putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        intentPutExtra.getClass();
        return intentPutExtra;
    }

    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AbstractC13799a.a<List<Uri>> mo73245b(Context context, String str) {
        context.getClass();
        str.getClass();
        return null;
    }

    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final List<Uri> mo4919c(int i10, Intent intent) {
        List<Uri> listM73253a;
        if (i10 != -1) {
            intent = null;
        }
        return (intent == null || (listM73253a = f76756a.m73253a(intent)) == null) ? C20803r.m97725l() : listM73253a;
    }

    /* JADX INFO: renamed from: g.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<Uri> m73253a(Intent intent) {
            intent.getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Uri data = intent.getData();
            if (data != null) {
                linkedHashSet.add(data);
            }
            ClipData clipData = intent.getClipData();
            if (clipData == null && linkedHashSet.isEmpty()) {
                return C20803r.m97725l();
            }
            if (clipData != null) {
                int itemCount = clipData.getItemCount();
                for (int i10 = 0; i10 < itemCount; i10++) {
                    Uri uri = clipData.getItemAt(i10).getUri();
                    if (uri != null) {
                        linkedHashSet.add(uri);
                    }
                }
            }
            return new ArrayList(linkedHashSet);
        }

        public a() {
        }
    }
}
