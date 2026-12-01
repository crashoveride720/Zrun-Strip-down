package androidx.work.impl;

import androidx.room.AbstractC1189c0;
import androidx.room.C1188c;
import androidx.room.C1209m0;
import androidx.room.C1214p;
import com.baidu.location.LocationConst;
import com.baidu.nplatform.comapi.MapItem;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import p362h6.C14157c;
import p362h6.C14160f;
import p362h6.C14163i;
import p362h6.C14166l;
import p362h6.C14169o;
import p362h6.C14172r;
import p362h6.C14175u;
import p362h6.InterfaceC14156b;
import p362h6.InterfaceC14159e;
import p362h6.InterfaceC14162h;
import p362h6.InterfaceC14165k;
import p362h6.InterfaceC14168n;
import p362h6.InterfaceC14171q;
import p362h6.InterfaceC14174t;
import p406j5.C14758b;
import p406j5.C14772p;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC14171q f6028b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC14156b f6029c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC14174t f6030d;

    /* JADX INFO: renamed from: e */
    public volatile InterfaceC14162h f6031e;

    /* JADX INFO: renamed from: f */
    public volatile InterfaceC14165k f6032f;

    /* JADX INFO: renamed from: g */
    public volatile InterfaceC14168n f6033g;

    /* JADX INFO: renamed from: h */
    public volatile InterfaceC14159e f6034h;

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase_Impl$a */
    public class C1288a extends C1209m0.b {
        public C1288a(int i10) {
            super(i10);
        }

        @Override // androidx.room.C1209m0.b
        public void createAllTables(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            interfaceC15907c.mo75800z("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // androidx.room.C1209m0.b
        public void dropAllTables(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.mo75800z("DROP TABLE IF EXISTS `Dependency`");
            interfaceC15907c.mo75800z("DROP TABLE IF EXISTS `WorkSpec`");
            interfaceC15907c.mo75800z("DROP TABLE IF EXISTS `WorkTag`");
            interfaceC15907c.mo75800z("DROP TABLE IF EXISTS `SystemIdInfo`");
            interfaceC15907c.mo75800z("DROP TABLE IF EXISTS `WorkName`");
            interfaceC15907c.mo75800z("DROP TABLE IF EXISTS `WorkProgress`");
            interfaceC15907c.mo75800z("DROP TABLE IF EXISTS `Preference`");
            if (((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((AbstractC1189c0.b) ((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks.get(i10)).m6461d(interfaceC15907c);
                }
            }
        }

        @Override // androidx.room.C1209m0.b
        public void onCreate(InterfaceC15907c interfaceC15907c) {
            if (((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((AbstractC1189c0.b) ((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks.get(i10)).mo6459b(interfaceC15907c);
                }
            }
        }

        @Override // androidx.room.C1209m0.b
        public void onOpen(InterfaceC15907c interfaceC15907c) {
            ((AbstractC1189c0) WorkDatabase_Impl.this).mDatabase = interfaceC15907c;
            interfaceC15907c.mo75800z("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.internalInitInvalidationTracker(interfaceC15907c);
            if (((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((AbstractC1189c0.b) ((AbstractC1189c0) WorkDatabase_Impl.this).mCallbacks.get(i10)).mo6463f(interfaceC15907c);
                }
            }
        }

        @Override // androidx.room.C1209m0.b
        public void onPostMigrate(InterfaceC15907c interfaceC15907c) {
        }

        @Override // androidx.room.C1209m0.b
        public void onPreMigrate(InterfaceC15907c interfaceC15907c) {
            C14758b.m76506b(interfaceC15907c);
        }

        @Override // androidx.room.C1209m0.b
        public C1209m0.c onValidateSchema(InterfaceC15907c interfaceC15907c) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new C14772p.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new C14772p.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new C14772p.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new C14772p.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new C14772p.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            hashSet2.add(new C14772p.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            C14772p c14772p = new C14772p("Dependency", map, hashSet, hashSet2);
            C14772p c14772pM76559a = C14772p.m76559a(interfaceC15907c, "Dependency");
            if (!c14772p.equals(c14772pM76559a)) {
                return new C1209m0.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c14772p + "\n Found:\n" + c14772pM76559a);
            }
            HashMap map2 = new HashMap(25);
            map2.put("id", new C14772p.a("id", "TEXT", true, 1, null, 1));
            map2.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, new C14772p.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new C14772p.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new C14772p.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new C14772p.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new C14772p.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new C14772p.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new C14772p.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new C14772p.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new C14772p.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new C14772p.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new C14772p.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("period_start_time", new C14772p.a("period_start_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new C14772p.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new C14772p.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new C14772p.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new C14772p.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("required_network_type", new C14772p.a("required_network_type", "INTEGER", false, 0, null, 1));
            map2.put("requires_charging", new C14772p.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new C14772p.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new C14772p.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new C14772p.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new C14772p.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new C14772p.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new C14772p.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new C14772p.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
            hashSet4.add(new C14772p.d("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
            C14772p c14772p2 = new C14772p("WorkSpec", map2, hashSet3, hashSet4);
            C14772p c14772pM76559a2 = C14772p.m76559a(interfaceC15907c, "WorkSpec");
            if (!c14772p2.equals(c14772pM76559a2)) {
                return new C1209m0.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c14772p2 + "\n Found:\n" + c14772pM76559a2);
            }
            HashMap map3 = new HashMap(2);
            map3.put(MapItem.KEY_CLICK_TAG, new C14772p.a(MapItem.KEY_CLICK_TAG, "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new C14772p.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new C14772p.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new C14772p.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
            C14772p c14772p3 = new C14772p("WorkTag", map3, hashSet5, hashSet6);
            C14772p c14772pM76559a3 = C14772p.m76559a(interfaceC15907c, "WorkTag");
            if (!c14772p3.equals(c14772pM76559a3)) {
                return new C1209m0.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c14772p3 + "\n Found:\n" + c14772pM76559a3);
            }
            HashMap map4 = new HashMap(2);
            map4.put("work_spec_id", new C14772p.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("system_id", new C14772p.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new C14772p.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            C14772p c14772p4 = new C14772p("SystemIdInfo", map4, hashSet7, new HashSet(0));
            C14772p c14772pM76559a4 = C14772p.m76559a(interfaceC15907c, "SystemIdInfo");
            if (!c14772p4.equals(c14772pM76559a4)) {
                return new C1209m0.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c14772p4 + "\n Found:\n" + c14772pM76559a4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new C14772p.a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new C14772p.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new C14772p.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new C14772p.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
            C14772p c14772p5 = new C14772p("WorkName", map5, hashSet8, hashSet9);
            C14772p c14772pM76559a5 = C14772p.m76559a(interfaceC15907c, "WorkName");
            if (!c14772p5.equals(c14772pM76559a5)) {
                return new C1209m0.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c14772p5 + "\n Found:\n" + c14772pM76559a5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new C14772p.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put("progress", new C14772p.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new C14772p.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            C14772p c14772p6 = new C14772p("WorkProgress", map6, hashSet10, new HashSet(0));
            C14772p c14772pM76559a6 = C14772p.m76559a(interfaceC15907c, "WorkProgress");
            if (!c14772p6.equals(c14772pM76559a6)) {
                return new C1209m0.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c14772p6 + "\n Found:\n" + c14772pM76559a6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new C14772p.a("key", "TEXT", true, 1, null, 1));
            map7.put("long_value", new C14772p.a("long_value", "INTEGER", false, 0, null, 1));
            C14772p c14772p7 = new C14772p("Preference", map7, new HashSet(0), new HashSet(0));
            C14772p c14772pM76559a7 = C14772p.m76559a(interfaceC15907c, "Preference");
            if (c14772p7.equals(c14772pM76559a7)) {
                return new C1209m0.c(true, null);
            }
            return new C1209m0.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c14772p7 + "\n Found:\n" + c14772pM76559a7);
        }
    }

    @Override // androidx.room.AbstractC1189c0
    public void clearAllTables() {
        super.assertNotMainThread();
        InterfaceC15907c interfaceC15907cMo75780V0 = super.getOpenHelper().mo75780V0();
        try {
            super.beginTransaction();
            interfaceC15907cMo75780V0.mo75800z("PRAGMA defer_foreign_keys = TRUE");
            interfaceC15907cMo75780V0.mo75800z("DELETE FROM `Dependency`");
            interfaceC15907cMo75780V0.mo75800z("DELETE FROM `WorkSpec`");
            interfaceC15907cMo75780V0.mo75800z("DELETE FROM `WorkTag`");
            interfaceC15907cMo75780V0.mo75800z("DELETE FROM `SystemIdInfo`");
            interfaceC15907cMo75780V0.mo75800z("DELETE FROM `WorkName`");
            interfaceC15907cMo75780V0.mo75800z("DELETE FROM `WorkProgress`");
            interfaceC15907cMo75780V0.mo75800z("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            interfaceC15907cMo75780V0.mo75792W0("PRAGMA wal_checkpoint(FULL)").close();
            if (!interfaceC15907cMo75780V0.mo75795t()) {
                interfaceC15907cMo75780V0.mo75800z("VACUUM");
            }
        }
    }

    @Override // androidx.room.AbstractC1189c0
    public C1214p createInvalidationTracker() {
        return new C1214p(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.AbstractC1189c0
    public InterfaceC15908d createOpenHelper(C1188c c1188c) {
        return c1188c.f5503c.mo6859a(InterfaceC15908d.b.m81348a(c1188c.f5501a).m81351c(c1188c.f5502b).m81350b(new C1209m0(c1188c, new C1288a(12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6")).m81349a());
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: f */
    public InterfaceC14156b mo6852f() {
        InterfaceC14156b interfaceC14156b;
        if (this.f6029c != null) {
            return this.f6029c;
        }
        synchronized (this) {
            try {
                if (this.f6029c == null) {
                    this.f6029c = new C14157c(this);
                }
                interfaceC14156b = this.f6029c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC14156b;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: j */
    public InterfaceC14159e mo6853j() {
        InterfaceC14159e interfaceC14159e;
        if (this.f6034h != null) {
            return this.f6034h;
        }
        synchronized (this) {
            try {
                if (this.f6034h == null) {
                    this.f6034h = new C14160f(this);
                }
                interfaceC14159e = this.f6034h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC14159e;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: k */
    public InterfaceC14162h mo6854k() {
        InterfaceC14162h interfaceC14162h;
        if (this.f6031e != null) {
            return this.f6031e;
        }
        synchronized (this) {
            try {
                if (this.f6031e == null) {
                    this.f6031e = new C14163i(this);
                }
                interfaceC14162h = this.f6031e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC14162h;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: l */
    public InterfaceC14165k mo6855l() {
        InterfaceC14165k interfaceC14165k;
        if (this.f6032f != null) {
            return this.f6032f;
        }
        synchronized (this) {
            try {
                if (this.f6032f == null) {
                    this.f6032f = new C14166l(this);
                }
                interfaceC14165k = this.f6032f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC14165k;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: m */
    public InterfaceC14168n mo6856m() {
        InterfaceC14168n interfaceC14168n;
        if (this.f6033g != null) {
            return this.f6033g;
        }
        synchronized (this) {
            try {
                if (this.f6033g == null) {
                    this.f6033g = new C14169o(this);
                }
                interfaceC14168n = this.f6033g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC14168n;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: n */
    public InterfaceC14171q mo6857n() {
        InterfaceC14171q interfaceC14171q;
        if (this.f6028b != null) {
            return this.f6028b;
        }
        synchronized (this) {
            try {
                if (this.f6028b == null) {
                    this.f6028b = new C14172r(this);
                }
                interfaceC14171q = this.f6028b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC14171q;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: o */
    public InterfaceC14174t mo6858o() {
        InterfaceC14174t interfaceC14174t;
        if (this.f6030d != null) {
            return this.f6030d;
        }
        synchronized (this) {
            try {
                if (this.f6030d == null) {
                    this.f6030d = new C14175u(this);
                }
                interfaceC14174t = this.f6030d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC14174t;
    }
}
