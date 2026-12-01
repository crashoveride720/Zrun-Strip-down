package p387i6;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p362h6.C14158d;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: i6.h */
/* JADX INFO: loaded from: classes.dex */
public class C14499h {

    /* JADX INFO: renamed from: a */
    public final WorkDatabase f79652a;

    public C14499h(WorkDatabase workDatabase) {
        this.f79652a = workDatabase;
    }

    /* JADX INFO: renamed from: b */
    public static void m75840b(Context context, InterfaceC15907c interfaceC15907c) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            interfaceC15907c.mo75796v();
            try {
                interfaceC15907c.mo75788K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                interfaceC15907c.mo75788K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j11)});
                sharedPreferences.edit().clear().apply();
                interfaceC15907c.mo75787J();
            } finally {
                interfaceC15907c.mo75791R();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m75841a() {
        Long lMo74547b = this.f79652a.mo6853j().mo74547b("reschedule_needed");
        return lMo74547b != null && lMo74547b.longValue() == 1;
    }

    /* JADX INFO: renamed from: c */
    public void m75842c(boolean z10) {
        this.f79652a.mo6853j().mo74546a(new C14158d("reschedule_needed", z10));
    }
}
