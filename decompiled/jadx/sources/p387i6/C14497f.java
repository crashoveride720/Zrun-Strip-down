package p387i6;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p362h6.C14158d;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: i6.f */
/* JADX INFO: loaded from: classes.dex */
public class C14497f {

    /* JADX INFO: renamed from: a */
    public final WorkDatabase f79650a;

    public C14497f(WorkDatabase workDatabase) {
        this.f79650a = workDatabase;
    }

    /* JADX INFO: renamed from: a */
    public static void m75834a(Context context, InterfaceC15907c interfaceC15907c) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i10 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i11 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            interfaceC15907c.mo75796v();
            try {
                interfaceC15907c.mo75788K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                interfaceC15907c.mo75788K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                sharedPreferences.edit().clear().apply();
                interfaceC15907c.mo75787J();
            } finally {
                interfaceC15907c.mo75791R();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m75835b() {
        int iM75836c;
        synchronized (C14497f.class) {
            iM75836c = m75836c("next_alarm_manager_id");
        }
        return iM75836c;
    }

    /* JADX INFO: renamed from: c */
    public final int m75836c(String str) {
        this.f79650a.beginTransaction();
        try {
            Long lMo74547b = this.f79650a.mo6853j().mo74547b(str);
            int i10 = 0;
            int iIntValue = lMo74547b != null ? lMo74547b.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i10 = iIntValue + 1;
            }
            m75838e(str, i10);
            this.f79650a.setTransactionSuccessful();
            return iIntValue;
        } finally {
            this.f79650a.endTransaction();
        }
    }

    /* JADX INFO: renamed from: d */
    public int m75837d(int i10, int i11) {
        synchronized (C14497f.class) {
            int iM75836c = m75836c("next_job_scheduler_id");
            if (iM75836c < i10 || iM75836c > i11) {
                m75838e("next_job_scheduler_id", i10 + 1);
            } else {
                i10 = iM75836c;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m75838e(String str, int i10) {
        this.f79650a.mo6853j().mo74546a(new C14158d(str, i10));
    }
}
