package p776z7;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: z7.q */
/* JADX INFO: loaded from: classes.dex */
public class C21101q {

    /* JADX INFO: renamed from: a */
    public SharedPreferences f102558a;

    public C21101q(Context context) {
        this.f102558a = context.getSharedPreferences("artillery_man_help", 0);
    }

    /* JADX INFO: renamed from: a */
    public long m98571a(String str, long j10) {
        return this.f102558a.getLong(str, j10);
    }

    /* JADX INFO: renamed from: b */
    public Boolean m98572b(String str, long j10) {
        SharedPreferences.Editor editorEdit = this.f102558a.edit();
        editorEdit.putLong(str, j10);
        return Boolean.valueOf(editorEdit.commit());
    }
}
