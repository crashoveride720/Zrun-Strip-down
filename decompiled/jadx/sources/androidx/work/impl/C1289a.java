package androidx.work.impl;

import android.content.Context;
import p361h5.AbstractC14154a;
import p387i6.C14497f;
import p387i6.C14499h;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: androidx.work.impl.a */
/* JADX INFO: loaded from: classes.dex */
public class C1289a {

    /* JADX INFO: renamed from: a */
    public static AbstractC14154a f6036a = new a(1, 2);

    /* JADX INFO: renamed from: b */
    public static AbstractC14154a f6037b = new b(3, 4);

    /* JADX INFO: renamed from: c */
    public static AbstractC14154a f6038c = new c(4, 5);

    /* JADX INFO: renamed from: d */
    public static AbstractC14154a f6039d = new d(6, 7);

    /* JADX INFO: renamed from: e */
    public static AbstractC14154a f6040e = new e(7, 8);

    /* JADX INFO: renamed from: f */
    public static AbstractC14154a f6041f = new f(8, 9);

    /* JADX INFO: renamed from: g */
    public static AbstractC14154a f6042g = new g(11, 12);

    /* JADX INFO: renamed from: androidx.work.impl.a$a */
    public class a extends AbstractC14154a {
        public a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC15907c.mo75800z("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            interfaceC15907c.mo75800z("DROP TABLE IF EXISTS alarmInfo");
            interfaceC15907c.mo75800z("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$b */
    public class b extends AbstractC14154a {
        public b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$c */
    public class c extends AbstractC14154a {
        public c(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            interfaceC15907c.mo75800z("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$d */
    public class d extends AbstractC14154a {
        public d(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$e */
    public class e extends AbstractC14154a {
        public e(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$f */
    public class f extends AbstractC14154a {
        public f(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$g */
    public class g extends AbstractC14154a {
        public g(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$h */
    public static class h extends AbstractC14154a {

        /* JADX INFO: renamed from: a */
        public final Context f6043a;

        public h(Context context, int i10, int i11) {
            super(i10, i11);
            this.f6043a = context;
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            if (this.endVersion >= 10) {
                interfaceC15907c.mo75788K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f6043a.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$i */
    public static class i extends AbstractC14154a {

        /* JADX INFO: renamed from: a */
        public final Context f6044a;

        public i(Context context) {
            super(9, 10);
            this.f6044a = context;
        }

        @Override // p361h5.AbstractC14154a
        public void migrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            C14499h.m75840b(this.f6044a, interfaceC15907c);
            C14497f.m75834a(this.f6044a, interfaceC15907c);
        }
    }
}
