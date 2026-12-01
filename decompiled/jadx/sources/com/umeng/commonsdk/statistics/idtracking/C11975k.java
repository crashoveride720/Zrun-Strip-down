package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.C11996d;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.k */
/* JADX INFO: loaded from: classes3.dex */
public class C11975k extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    private static final String f68321a = "utdid";

    /* JADX INFO: renamed from: b */
    private Context f68322b;

    public C11975k(Context context) {
        super(f68321a);
        this.f68322b = context;
    }

    /* JADX INFO: renamed from: g */
    private String m65698g() {
        try {
            return this.f68322b.getSharedPreferences("Alvin2", 0).getString("UTDID2", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private String m65699h() {
        try {
            return this.f68322b.getSharedPreferences("um_push_ut", 0).getString("d_id", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        try {
            if (FieldManager.allow(C11996d.f68537u)) {
                String strM65699h = m65699h();
                return TextUtils.isEmpty(strM65699h) ? m65698g() : strM65699h;
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
