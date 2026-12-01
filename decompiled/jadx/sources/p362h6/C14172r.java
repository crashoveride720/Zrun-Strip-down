package p362h6;

import android.database.Cursor;
import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1198h;
import androidx.room.AbstractC1215p0;
import androidx.room.C1211n0;
import androidx.work.C1285b;
import com.baidu.location.LocationConst;
import java.util.ArrayList;
import java.util.List;
import p406j5.C14757a;
import p406j5.C14758b;
import p406j5.C14771o;
import p474m5.InterfaceC15911g;
import p748y5.C20534b;
import p748y5.C20550r;

/* JADX INFO: renamed from: h6.r */
/* JADX INFO: loaded from: classes.dex */
public final class C14172r implements InterfaceC14171q {

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f78249a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1198h<C14170p> f78250b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1215p0 f78251c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1215p0 f78252d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1215p0 f78253e;

    /* JADX INFO: renamed from: f */
    public final AbstractC1215p0 f78254f;

    /* JADX INFO: renamed from: g */
    public final AbstractC1215p0 f78255g;

    /* JADX INFO: renamed from: h */
    public final AbstractC1215p0 f78256h;

    /* JADX INFO: renamed from: i */
    public final AbstractC1215p0 f78257i;

    /* JADX INFO: renamed from: j */
    public final AbstractC1215p0 f78258j;

    /* JADX INFO: renamed from: h6.r$a */
    public class a extends AbstractC1198h<C14170p> {
        public a(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1198h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC15911g interfaceC15911g, C14170p c14170p) throws Throwable {
            String str = c14170p.f78223a;
            if (str == null) {
                interfaceC15911g.mo6544s(1);
            } else {
                interfaceC15911g.mo6535C0(1, str);
            }
            interfaceC15911g.mo6540i(2, C14176v.m74601j(c14170p.f78224b));
            String str2 = c14170p.f78225c;
            if (str2 == null) {
                interfaceC15911g.mo6544s(3);
            } else {
                interfaceC15911g.mo6535C0(3, str2);
            }
            String str3 = c14170p.f78226d;
            if (str3 == null) {
                interfaceC15911g.mo6544s(4);
            } else {
                interfaceC15911g.mo6535C0(4, str3);
            }
            byte[] bArrM6840k = C1285b.m6840k(c14170p.f78227e);
            if (bArrM6840k == null) {
                interfaceC15911g.mo6544s(5);
            } else {
                interfaceC15911g.mo6536S0(5, bArrM6840k);
            }
            byte[] bArrM6840k2 = C1285b.m6840k(c14170p.f78228f);
            if (bArrM6840k2 == null) {
                interfaceC15911g.mo6544s(6);
            } else {
                interfaceC15911g.mo6536S0(6, bArrM6840k2);
            }
            interfaceC15911g.mo6540i(7, c14170p.f78229g);
            interfaceC15911g.mo6540i(8, c14170p.f78230h);
            interfaceC15911g.mo6540i(9, c14170p.f78231i);
            interfaceC15911g.mo6540i(10, c14170p.f78233k);
            interfaceC15911g.mo6540i(11, C14176v.m74592a(c14170p.f78234l));
            interfaceC15911g.mo6540i(12, c14170p.f78235m);
            interfaceC15911g.mo6540i(13, c14170p.f78236n);
            interfaceC15911g.mo6540i(14, c14170p.f78237o);
            interfaceC15911g.mo6540i(15, c14170p.f78238p);
            interfaceC15911g.mo6540i(16, c14170p.f78239q ? 1L : 0L);
            interfaceC15911g.mo6540i(17, C14176v.m74600i(c14170p.f78240r));
            C20534b c20534b = c14170p.f78232j;
            if (c20534b == null) {
                interfaceC15911g.mo6544s(18);
                interfaceC15911g.mo6544s(19);
                interfaceC15911g.mo6544s(20);
                interfaceC15911g.mo6544s(21);
                interfaceC15911g.mo6544s(22);
                interfaceC15911g.mo6544s(23);
                interfaceC15911g.mo6544s(24);
                interfaceC15911g.mo6544s(25);
                return;
            }
            interfaceC15911g.mo6540i(18, C14176v.m74599h(c20534b.m96906b()));
            interfaceC15911g.mo6540i(19, c20534b.m96911g() ? 1L : 0L);
            interfaceC15911g.mo6540i(20, c20534b.m96912h() ? 1L : 0L);
            interfaceC15911g.mo6540i(21, c20534b.m96910f() ? 1L : 0L);
            interfaceC15911g.mo6540i(22, c20534b.m96913i() ? 1L : 0L);
            interfaceC15911g.mo6540i(23, c20534b.m96907c());
            interfaceC15911g.mo6540i(24, c20534b.m96908d());
            byte[] bArrM74594c = C14176v.m74594c(c20534b.m96905a());
            if (bArrM74594c == null) {
                interfaceC15911g.mo6544s(25);
            } else {
                interfaceC15911g.mo6536S0(25, bArrM74594c);
            }
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: h6.r$b */
    public class b extends AbstractC1215p0 {
        public b(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: h6.r$c */
    public class c extends AbstractC1215p0 {
        public c(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: h6.r$d */
    public class d extends AbstractC1215p0 {
        public d(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: h6.r$e */
    public class e extends AbstractC1215p0 {
        public e(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: h6.r$f */
    public class f extends AbstractC1215p0 {
        public f(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: h6.r$g */
    public class g extends AbstractC1215p0 {
        public g(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: h6.r$h */
    public class h extends AbstractC1215p0 {
        public h(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: renamed from: h6.r$i */
    public class i extends AbstractC1215p0 {
        public i(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public C14172r(AbstractC1189c0 abstractC1189c0) {
        this.f78249a = abstractC1189c0;
        this.f78250b = new a(abstractC1189c0);
        this.f78251c = new b(abstractC1189c0);
        this.f78252d = new c(abstractC1189c0);
        this.f78253e = new d(abstractC1189c0);
        this.f78254f = new e(abstractC1189c0);
        this.f78255g = new f(abstractC1189c0);
        this.f78256h = new g(abstractC1189c0);
        this.f78257i = new h(abstractC1189c0);
        this.f78258j = new i(abstractC1189c0);
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: a */
    public void mo74567a(String str) {
        this.f78249a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78251c.acquire();
        if (str == null) {
            interfaceC15911gAcquire.mo6544s(1);
        } else {
            interfaceC15911gAcquire.mo6535C0(1, str);
        }
        this.f78249a.beginTransaction();
        try {
            interfaceC15911gAcquire.mo75807B();
            this.f78249a.setTransactionSuccessful();
        } finally {
            this.f78249a.endTransaction();
            this.f78251c.release(interfaceC15911gAcquire);
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: b */
    public int mo74568b(C20550r.a aVar, String... strArr) {
        this.f78249a.assertNotSuspendingTransaction();
        StringBuilder sbM76558b = C14771o.m76558b();
        sbM76558b.append("UPDATE workspec SET state=");
        sbM76558b.append("?");
        sbM76558b.append(" WHERE id IN (");
        C14771o.m76557a(sbM76558b, strArr.length);
        sbM76558b.append(")");
        InterfaceC15911g interfaceC15911gCompileStatement = this.f78249a.compileStatement(sbM76558b.toString());
        interfaceC15911gCompileStatement.mo6540i(1, C14176v.m74601j(aVar));
        int i10 = 2;
        for (String str : strArr) {
            if (str == null) {
                interfaceC15911gCompileStatement.mo6544s(i10);
            } else {
                interfaceC15911gCompileStatement.mo6535C0(i10, str);
            }
            i10++;
        }
        this.f78249a.beginTransaction();
        try {
            int iMo75807B = interfaceC15911gCompileStatement.mo75807B();
            this.f78249a.setTransactionSuccessful();
            return iMo75807B;
        } finally {
            this.f78249a.endTransaction();
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: c */
    public List<C14170p> mo74569c(long j10) throws Throwable {
        C1211n0 c1211n0;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        c1211n0M6534d.mo6540i(1, j10);
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            int iM76504d = C14757a.m76504d(cursorM76511g, "required_network_type");
            int iM76504d2 = C14757a.m76504d(cursorM76511g, "requires_charging");
            int iM76504d3 = C14757a.m76504d(cursorM76511g, "requires_device_idle");
            int iM76504d4 = C14757a.m76504d(cursorM76511g, "requires_battery_not_low");
            int iM76504d5 = C14757a.m76504d(cursorM76511g, "requires_storage_not_low");
            int iM76504d6 = C14757a.m76504d(cursorM76511g, "trigger_content_update_delay");
            int iM76504d7 = C14757a.m76504d(cursorM76511g, "trigger_max_content_delay");
            int iM76504d8 = C14757a.m76504d(cursorM76511g, "content_uri_triggers");
            int iM76504d9 = C14757a.m76504d(cursorM76511g, "id");
            int iM76504d10 = C14757a.m76504d(cursorM76511g, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            int iM76504d11 = C14757a.m76504d(cursorM76511g, "worker_class_name");
            int iM76504d12 = C14757a.m76504d(cursorM76511g, "input_merger_class_name");
            int iM76504d13 = C14757a.m76504d(cursorM76511g, "input");
            int iM76504d14 = C14757a.m76504d(cursorM76511g, "output");
            c1211n0 = c1211n0M6534d;
            try {
                int iM76504d15 = C14757a.m76504d(cursorM76511g, "initial_delay");
                int iM76504d16 = C14757a.m76504d(cursorM76511g, "interval_duration");
                int iM76504d17 = C14757a.m76504d(cursorM76511g, "flex_duration");
                int iM76504d18 = C14757a.m76504d(cursorM76511g, "run_attempt_count");
                int iM76504d19 = C14757a.m76504d(cursorM76511g, "backoff_policy");
                int iM76504d20 = C14757a.m76504d(cursorM76511g, "backoff_delay_duration");
                int iM76504d21 = C14757a.m76504d(cursorM76511g, "period_start_time");
                int iM76504d22 = C14757a.m76504d(cursorM76511g, "minimum_retention_duration");
                int iM76504d23 = C14757a.m76504d(cursorM76511g, "schedule_requested_at");
                int iM76504d24 = C14757a.m76504d(cursorM76511g, "run_in_foreground");
                int iM76504d25 = C14757a.m76504d(cursorM76511g, "out_of_quota_policy");
                int i10 = iM76504d14;
                ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
                while (cursorM76511g.moveToNext()) {
                    String string = cursorM76511g.getString(iM76504d9);
                    int i11 = iM76504d9;
                    String string2 = cursorM76511g.getString(iM76504d11);
                    int i12 = iM76504d11;
                    C20534b c20534b = new C20534b();
                    int i13 = iM76504d;
                    c20534b.m96915k(C14176v.m74596e(cursorM76511g.getInt(iM76504d)));
                    c20534b.m96917m(cursorM76511g.getInt(iM76504d2) != 0);
                    c20534b.m96918n(cursorM76511g.getInt(iM76504d3) != 0);
                    c20534b.m96916l(cursorM76511g.getInt(iM76504d4) != 0);
                    c20534b.m96919o(cursorM76511g.getInt(iM76504d5) != 0);
                    int i14 = iM76504d2;
                    int i15 = iM76504d3;
                    c20534b.m96920p(cursorM76511g.getLong(iM76504d6));
                    c20534b.m96921q(cursorM76511g.getLong(iM76504d7));
                    c20534b.m96914j(C14176v.m74593b(cursorM76511g.getBlob(iM76504d8)));
                    C14170p c14170p = new C14170p(string, string2);
                    c14170p.f78224b = C14176v.m74598g(cursorM76511g.getInt(iM76504d10));
                    c14170p.f78226d = cursorM76511g.getString(iM76504d12);
                    c14170p.f78227e = C1285b.m6839g(cursorM76511g.getBlob(iM76504d13));
                    int i16 = i10;
                    c14170p.f78228f = C1285b.m6839g(cursorM76511g.getBlob(i16));
                    int i17 = iM76504d15;
                    i10 = i16;
                    c14170p.f78229g = cursorM76511g.getLong(i17);
                    int i18 = iM76504d12;
                    int i19 = iM76504d16;
                    c14170p.f78230h = cursorM76511g.getLong(i19);
                    int i20 = iM76504d4;
                    int i21 = iM76504d17;
                    c14170p.f78231i = cursorM76511g.getLong(i21);
                    int i22 = iM76504d18;
                    c14170p.f78233k = cursorM76511g.getInt(i22);
                    int i23 = iM76504d19;
                    c14170p.f78234l = C14176v.m74595d(cursorM76511g.getInt(i23));
                    iM76504d17 = i21;
                    int i24 = iM76504d20;
                    c14170p.f78235m = cursorM76511g.getLong(i24);
                    int i25 = iM76504d21;
                    c14170p.f78236n = cursorM76511g.getLong(i25);
                    iM76504d21 = i25;
                    int i26 = iM76504d22;
                    c14170p.f78237o = cursorM76511g.getLong(i26);
                    int i27 = iM76504d23;
                    c14170p.f78238p = cursorM76511g.getLong(i27);
                    int i28 = iM76504d24;
                    c14170p.f78239q = cursorM76511g.getInt(i28) != 0;
                    int i29 = iM76504d25;
                    c14170p.f78240r = C14176v.m74597f(cursorM76511g.getInt(i29));
                    c14170p.f78232j = c20534b;
                    arrayList.add(c14170p);
                    iM76504d20 = i24;
                    iM76504d4 = i20;
                    iM76504d19 = i23;
                    iM76504d2 = i14;
                    iM76504d25 = i29;
                    iM76504d12 = i18;
                    iM76504d15 = i17;
                    iM76504d16 = i19;
                    iM76504d18 = i22;
                    iM76504d23 = i27;
                    iM76504d9 = i11;
                    iM76504d11 = i12;
                    iM76504d = i13;
                    iM76504d24 = i28;
                    iM76504d22 = i26;
                    iM76504d3 = i15;
                }
                cursorM76511g.close();
                c1211n0.m6543l();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorM76511g.close();
                c1211n0.m6543l();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            c1211n0 = c1211n0M6534d;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: d */
    public List<C14170p> mo74570d() throws Throwable {
        C1211n0 c1211n0;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            int iM76504d = C14757a.m76504d(cursorM76511g, "required_network_type");
            int iM76504d2 = C14757a.m76504d(cursorM76511g, "requires_charging");
            int iM76504d3 = C14757a.m76504d(cursorM76511g, "requires_device_idle");
            int iM76504d4 = C14757a.m76504d(cursorM76511g, "requires_battery_not_low");
            int iM76504d5 = C14757a.m76504d(cursorM76511g, "requires_storage_not_low");
            int iM76504d6 = C14757a.m76504d(cursorM76511g, "trigger_content_update_delay");
            int iM76504d7 = C14757a.m76504d(cursorM76511g, "trigger_max_content_delay");
            int iM76504d8 = C14757a.m76504d(cursorM76511g, "content_uri_triggers");
            int iM76504d9 = C14757a.m76504d(cursorM76511g, "id");
            int iM76504d10 = C14757a.m76504d(cursorM76511g, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            int iM76504d11 = C14757a.m76504d(cursorM76511g, "worker_class_name");
            int iM76504d12 = C14757a.m76504d(cursorM76511g, "input_merger_class_name");
            int iM76504d13 = C14757a.m76504d(cursorM76511g, "input");
            int iM76504d14 = C14757a.m76504d(cursorM76511g, "output");
            c1211n0 = c1211n0M6534d;
            try {
                int iM76504d15 = C14757a.m76504d(cursorM76511g, "initial_delay");
                int iM76504d16 = C14757a.m76504d(cursorM76511g, "interval_duration");
                int iM76504d17 = C14757a.m76504d(cursorM76511g, "flex_duration");
                int iM76504d18 = C14757a.m76504d(cursorM76511g, "run_attempt_count");
                int iM76504d19 = C14757a.m76504d(cursorM76511g, "backoff_policy");
                int iM76504d20 = C14757a.m76504d(cursorM76511g, "backoff_delay_duration");
                int iM76504d21 = C14757a.m76504d(cursorM76511g, "period_start_time");
                int iM76504d22 = C14757a.m76504d(cursorM76511g, "minimum_retention_duration");
                int iM76504d23 = C14757a.m76504d(cursorM76511g, "schedule_requested_at");
                int iM76504d24 = C14757a.m76504d(cursorM76511g, "run_in_foreground");
                int iM76504d25 = C14757a.m76504d(cursorM76511g, "out_of_quota_policy");
                int i10 = iM76504d14;
                ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
                while (cursorM76511g.moveToNext()) {
                    String string = cursorM76511g.getString(iM76504d9);
                    int i11 = iM76504d9;
                    String string2 = cursorM76511g.getString(iM76504d11);
                    int i12 = iM76504d11;
                    C20534b c20534b = new C20534b();
                    int i13 = iM76504d;
                    c20534b.m96915k(C14176v.m74596e(cursorM76511g.getInt(iM76504d)));
                    c20534b.m96917m(cursorM76511g.getInt(iM76504d2) != 0);
                    c20534b.m96918n(cursorM76511g.getInt(iM76504d3) != 0);
                    c20534b.m96916l(cursorM76511g.getInt(iM76504d4) != 0);
                    c20534b.m96919o(cursorM76511g.getInt(iM76504d5) != 0);
                    int i14 = iM76504d2;
                    int i15 = iM76504d3;
                    c20534b.m96920p(cursorM76511g.getLong(iM76504d6));
                    c20534b.m96921q(cursorM76511g.getLong(iM76504d7));
                    c20534b.m96914j(C14176v.m74593b(cursorM76511g.getBlob(iM76504d8)));
                    C14170p c14170p = new C14170p(string, string2);
                    c14170p.f78224b = C14176v.m74598g(cursorM76511g.getInt(iM76504d10));
                    c14170p.f78226d = cursorM76511g.getString(iM76504d12);
                    c14170p.f78227e = C1285b.m6839g(cursorM76511g.getBlob(iM76504d13));
                    int i16 = i10;
                    c14170p.f78228f = C1285b.m6839g(cursorM76511g.getBlob(i16));
                    i10 = i16;
                    int i17 = iM76504d15;
                    c14170p.f78229g = cursorM76511g.getLong(i17);
                    int i18 = iM76504d13;
                    int i19 = iM76504d16;
                    c14170p.f78230h = cursorM76511g.getLong(i19);
                    int i20 = iM76504d4;
                    int i21 = iM76504d17;
                    c14170p.f78231i = cursorM76511g.getLong(i21);
                    int i22 = iM76504d18;
                    c14170p.f78233k = cursorM76511g.getInt(i22);
                    int i23 = iM76504d19;
                    c14170p.f78234l = C14176v.m74595d(cursorM76511g.getInt(i23));
                    iM76504d17 = i21;
                    int i24 = iM76504d20;
                    c14170p.f78235m = cursorM76511g.getLong(i24);
                    int i25 = iM76504d21;
                    c14170p.f78236n = cursorM76511g.getLong(i25);
                    iM76504d21 = i25;
                    int i26 = iM76504d22;
                    c14170p.f78237o = cursorM76511g.getLong(i26);
                    int i27 = iM76504d23;
                    c14170p.f78238p = cursorM76511g.getLong(i27);
                    int i28 = iM76504d24;
                    c14170p.f78239q = cursorM76511g.getInt(i28) != 0;
                    int i29 = iM76504d25;
                    c14170p.f78240r = C14176v.m74597f(cursorM76511g.getInt(i29));
                    c14170p.f78232j = c20534b;
                    arrayList.add(c14170p);
                    iM76504d20 = i24;
                    iM76504d4 = i20;
                    iM76504d19 = i23;
                    iM76504d25 = i29;
                    iM76504d2 = i14;
                    iM76504d13 = i18;
                    iM76504d15 = i17;
                    iM76504d16 = i19;
                    iM76504d18 = i22;
                    iM76504d23 = i27;
                    iM76504d9 = i11;
                    iM76504d11 = i12;
                    iM76504d = i13;
                    iM76504d24 = i28;
                    iM76504d22 = i26;
                    iM76504d3 = i15;
                }
                cursorM76511g.close();
                c1211n0.m6543l();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorM76511g.close();
                c1211n0.m6543l();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            c1211n0 = c1211n0M6534d;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: e */
    public void mo74571e(C14170p c14170p) {
        this.f78249a.assertNotSuspendingTransaction();
        this.f78249a.beginTransaction();
        try {
            this.f78250b.insert(c14170p);
            this.f78249a.setTransactionSuccessful();
        } finally {
            this.f78249a.endTransaction();
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: f */
    public List<String> mo74572f(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
            while (cursorM76511g.moveToNext()) {
                arrayList.add(cursorM76511g.getString(0));
            }
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            return arrayList;
        } catch (Throwable th2) {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            throw th2;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: g */
    public C20550r.a mo74573g(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            return cursorM76511g.moveToFirst() ? C14176v.m74598g(cursorM76511g.getInt(0)) : null;
        } finally {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: h */
    public C14170p mo74574h(String str) throws Throwable {
        C1211n0 c1211n0;
        C14170p c14170p;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            int iM76504d = C14757a.m76504d(cursorM76511g, "required_network_type");
            int iM76504d2 = C14757a.m76504d(cursorM76511g, "requires_charging");
            int iM76504d3 = C14757a.m76504d(cursorM76511g, "requires_device_idle");
            int iM76504d4 = C14757a.m76504d(cursorM76511g, "requires_battery_not_low");
            int iM76504d5 = C14757a.m76504d(cursorM76511g, "requires_storage_not_low");
            int iM76504d6 = C14757a.m76504d(cursorM76511g, "trigger_content_update_delay");
            int iM76504d7 = C14757a.m76504d(cursorM76511g, "trigger_max_content_delay");
            int iM76504d8 = C14757a.m76504d(cursorM76511g, "content_uri_triggers");
            int iM76504d9 = C14757a.m76504d(cursorM76511g, "id");
            int iM76504d10 = C14757a.m76504d(cursorM76511g, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            int iM76504d11 = C14757a.m76504d(cursorM76511g, "worker_class_name");
            int iM76504d12 = C14757a.m76504d(cursorM76511g, "input_merger_class_name");
            int iM76504d13 = C14757a.m76504d(cursorM76511g, "input");
            int iM76504d14 = C14757a.m76504d(cursorM76511g, "output");
            c1211n0 = c1211n0M6534d;
            try {
                int iM76504d15 = C14757a.m76504d(cursorM76511g, "initial_delay");
                int iM76504d16 = C14757a.m76504d(cursorM76511g, "interval_duration");
                int iM76504d17 = C14757a.m76504d(cursorM76511g, "flex_duration");
                int iM76504d18 = C14757a.m76504d(cursorM76511g, "run_attempt_count");
                int iM76504d19 = C14757a.m76504d(cursorM76511g, "backoff_policy");
                int iM76504d20 = C14757a.m76504d(cursorM76511g, "backoff_delay_duration");
                int iM76504d21 = C14757a.m76504d(cursorM76511g, "period_start_time");
                int iM76504d22 = C14757a.m76504d(cursorM76511g, "minimum_retention_duration");
                int iM76504d23 = C14757a.m76504d(cursorM76511g, "schedule_requested_at");
                int iM76504d24 = C14757a.m76504d(cursorM76511g, "run_in_foreground");
                int iM76504d25 = C14757a.m76504d(cursorM76511g, "out_of_quota_policy");
                if (cursorM76511g.moveToFirst()) {
                    String string = cursorM76511g.getString(iM76504d9);
                    String string2 = cursorM76511g.getString(iM76504d11);
                    C20534b c20534b = new C20534b();
                    c20534b.m96915k(C14176v.m74596e(cursorM76511g.getInt(iM76504d)));
                    c20534b.m96917m(cursorM76511g.getInt(iM76504d2) != 0);
                    c20534b.m96918n(cursorM76511g.getInt(iM76504d3) != 0);
                    c20534b.m96916l(cursorM76511g.getInt(iM76504d4) != 0);
                    c20534b.m96919o(cursorM76511g.getInt(iM76504d5) != 0);
                    c20534b.m96920p(cursorM76511g.getLong(iM76504d6));
                    c20534b.m96921q(cursorM76511g.getLong(iM76504d7));
                    c20534b.m96914j(C14176v.m74593b(cursorM76511g.getBlob(iM76504d8)));
                    C14170p c14170p2 = new C14170p(string, string2);
                    c14170p2.f78224b = C14176v.m74598g(cursorM76511g.getInt(iM76504d10));
                    c14170p2.f78226d = cursorM76511g.getString(iM76504d12);
                    c14170p2.f78227e = C1285b.m6839g(cursorM76511g.getBlob(iM76504d13));
                    c14170p2.f78228f = C1285b.m6839g(cursorM76511g.getBlob(iM76504d14));
                    c14170p2.f78229g = cursorM76511g.getLong(iM76504d15);
                    c14170p2.f78230h = cursorM76511g.getLong(iM76504d16);
                    c14170p2.f78231i = cursorM76511g.getLong(iM76504d17);
                    c14170p2.f78233k = cursorM76511g.getInt(iM76504d18);
                    c14170p2.f78234l = C14176v.m74595d(cursorM76511g.getInt(iM76504d19));
                    c14170p2.f78235m = cursorM76511g.getLong(iM76504d20);
                    c14170p2.f78236n = cursorM76511g.getLong(iM76504d21);
                    c14170p2.f78237o = cursorM76511g.getLong(iM76504d22);
                    c14170p2.f78238p = cursorM76511g.getLong(iM76504d23);
                    c14170p2.f78239q = cursorM76511g.getInt(iM76504d24) != 0;
                    c14170p2.f78240r = C14176v.m74597f(cursorM76511g.getInt(iM76504d25));
                    c14170p2.f78232j = c20534b;
                    c14170p = c14170p2;
                } else {
                    c14170p = null;
                }
                cursorM76511g.close();
                c1211n0.m6543l();
                return c14170p;
            } catch (Throwable th2) {
                th = th2;
                cursorM76511g.close();
                c1211n0.m6543l();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            c1211n0 = c1211n0M6534d;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: i */
    public List<String> mo74575i(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
            while (cursorM76511g.moveToNext()) {
                arrayList.add(cursorM76511g.getString(0));
            }
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            return arrayList;
        } catch (Throwable th2) {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            throw th2;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: j */
    public List<C1285b> mo74576j(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
            while (cursorM76511g.moveToNext()) {
                arrayList.add(C1285b.m6839g(cursorM76511g.getBlob(0)));
            }
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            return arrayList;
        } catch (Throwable th2) {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            throw th2;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: k */
    public List<C14170p> mo74577k(int i10) throws Throwable {
        C1211n0 c1211n0;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        c1211n0M6534d.mo6540i(1, i10);
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            int iM76504d = C14757a.m76504d(cursorM76511g, "required_network_type");
            int iM76504d2 = C14757a.m76504d(cursorM76511g, "requires_charging");
            int iM76504d3 = C14757a.m76504d(cursorM76511g, "requires_device_idle");
            int iM76504d4 = C14757a.m76504d(cursorM76511g, "requires_battery_not_low");
            int iM76504d5 = C14757a.m76504d(cursorM76511g, "requires_storage_not_low");
            int iM76504d6 = C14757a.m76504d(cursorM76511g, "trigger_content_update_delay");
            int iM76504d7 = C14757a.m76504d(cursorM76511g, "trigger_max_content_delay");
            int iM76504d8 = C14757a.m76504d(cursorM76511g, "content_uri_triggers");
            int iM76504d9 = C14757a.m76504d(cursorM76511g, "id");
            int iM76504d10 = C14757a.m76504d(cursorM76511g, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            int iM76504d11 = C14757a.m76504d(cursorM76511g, "worker_class_name");
            int iM76504d12 = C14757a.m76504d(cursorM76511g, "input_merger_class_name");
            int iM76504d13 = C14757a.m76504d(cursorM76511g, "input");
            int iM76504d14 = C14757a.m76504d(cursorM76511g, "output");
            c1211n0 = c1211n0M6534d;
            try {
                int iM76504d15 = C14757a.m76504d(cursorM76511g, "initial_delay");
                int iM76504d16 = C14757a.m76504d(cursorM76511g, "interval_duration");
                int iM76504d17 = C14757a.m76504d(cursorM76511g, "flex_duration");
                int iM76504d18 = C14757a.m76504d(cursorM76511g, "run_attempt_count");
                int iM76504d19 = C14757a.m76504d(cursorM76511g, "backoff_policy");
                int iM76504d20 = C14757a.m76504d(cursorM76511g, "backoff_delay_duration");
                int iM76504d21 = C14757a.m76504d(cursorM76511g, "period_start_time");
                int iM76504d22 = C14757a.m76504d(cursorM76511g, "minimum_retention_duration");
                int iM76504d23 = C14757a.m76504d(cursorM76511g, "schedule_requested_at");
                int iM76504d24 = C14757a.m76504d(cursorM76511g, "run_in_foreground");
                int iM76504d25 = C14757a.m76504d(cursorM76511g, "out_of_quota_policy");
                int i11 = iM76504d14;
                ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
                while (cursorM76511g.moveToNext()) {
                    String string = cursorM76511g.getString(iM76504d9);
                    int i12 = iM76504d9;
                    String string2 = cursorM76511g.getString(iM76504d11);
                    int i13 = iM76504d11;
                    C20534b c20534b = new C20534b();
                    int i14 = iM76504d;
                    c20534b.m96915k(C14176v.m74596e(cursorM76511g.getInt(iM76504d)));
                    c20534b.m96917m(cursorM76511g.getInt(iM76504d2) != 0);
                    c20534b.m96918n(cursorM76511g.getInt(iM76504d3) != 0);
                    c20534b.m96916l(cursorM76511g.getInt(iM76504d4) != 0);
                    c20534b.m96919o(cursorM76511g.getInt(iM76504d5) != 0);
                    int i15 = iM76504d2;
                    int i16 = iM76504d3;
                    c20534b.m96920p(cursorM76511g.getLong(iM76504d6));
                    c20534b.m96921q(cursorM76511g.getLong(iM76504d7));
                    c20534b.m96914j(C14176v.m74593b(cursorM76511g.getBlob(iM76504d8)));
                    C14170p c14170p = new C14170p(string, string2);
                    c14170p.f78224b = C14176v.m74598g(cursorM76511g.getInt(iM76504d10));
                    c14170p.f78226d = cursorM76511g.getString(iM76504d12);
                    c14170p.f78227e = C1285b.m6839g(cursorM76511g.getBlob(iM76504d13));
                    int i17 = i11;
                    c14170p.f78228f = C1285b.m6839g(cursorM76511g.getBlob(i17));
                    i11 = i17;
                    int i18 = iM76504d15;
                    c14170p.f78229g = cursorM76511g.getLong(i18);
                    int i19 = iM76504d12;
                    int i20 = iM76504d16;
                    c14170p.f78230h = cursorM76511g.getLong(i20);
                    int i21 = iM76504d4;
                    int i22 = iM76504d17;
                    c14170p.f78231i = cursorM76511g.getLong(i22);
                    int i23 = iM76504d18;
                    c14170p.f78233k = cursorM76511g.getInt(i23);
                    int i24 = iM76504d19;
                    c14170p.f78234l = C14176v.m74595d(cursorM76511g.getInt(i24));
                    iM76504d17 = i22;
                    int i25 = iM76504d20;
                    c14170p.f78235m = cursorM76511g.getLong(i25);
                    int i26 = iM76504d21;
                    c14170p.f78236n = cursorM76511g.getLong(i26);
                    iM76504d21 = i26;
                    int i27 = iM76504d22;
                    c14170p.f78237o = cursorM76511g.getLong(i27);
                    int i28 = iM76504d23;
                    c14170p.f78238p = cursorM76511g.getLong(i28);
                    int i29 = iM76504d24;
                    c14170p.f78239q = cursorM76511g.getInt(i29) != 0;
                    int i30 = iM76504d25;
                    c14170p.f78240r = C14176v.m74597f(cursorM76511g.getInt(i30));
                    c14170p.f78232j = c20534b;
                    arrayList.add(c14170p);
                    iM76504d20 = i25;
                    iM76504d4 = i21;
                    iM76504d19 = i24;
                    iM76504d25 = i30;
                    iM76504d2 = i15;
                    iM76504d12 = i19;
                    iM76504d15 = i18;
                    iM76504d16 = i20;
                    iM76504d18 = i23;
                    iM76504d23 = i28;
                    iM76504d9 = i12;
                    iM76504d11 = i13;
                    iM76504d = i14;
                    iM76504d24 = i29;
                    iM76504d22 = i27;
                    iM76504d3 = i16;
                }
                cursorM76511g.close();
                c1211n0.m6543l();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorM76511g.close();
                c1211n0.m6543l();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            c1211n0 = c1211n0M6534d;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: l */
    public int mo74578l() {
        this.f78249a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78257i.acquire();
        this.f78249a.beginTransaction();
        try {
            int iMo75807B = interfaceC15911gAcquire.mo75807B();
            this.f78249a.setTransactionSuccessful();
            return iMo75807B;
        } finally {
            this.f78249a.endTransaction();
            this.f78257i.release(interfaceC15911gAcquire);
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: m */
    public int mo74579m(String str, long j10) {
        this.f78249a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78256h.acquire();
        interfaceC15911gAcquire.mo6540i(1, j10);
        if (str == null) {
            interfaceC15911gAcquire.mo6544s(2);
        } else {
            interfaceC15911gAcquire.mo6535C0(2, str);
        }
        this.f78249a.beginTransaction();
        try {
            int iMo75807B = interfaceC15911gAcquire.mo75807B();
            this.f78249a.setTransactionSuccessful();
            return iMo75807B;
        } finally {
            this.f78249a.endTransaction();
            this.f78256h.release(interfaceC15911gAcquire);
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: n */
    public List<C14170p.b> mo74580n(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            int iM76504d = C14757a.m76504d(cursorM76511g, "id");
            int iM76504d2 = C14757a.m76504d(cursorM76511g, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
            while (cursorM76511g.moveToNext()) {
                C14170p.b bVar = new C14170p.b();
                bVar.f78241a = cursorM76511g.getString(iM76504d);
                bVar.f78242b = C14176v.m74598g(cursorM76511g.getInt(iM76504d2));
                arrayList.add(bVar);
            }
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            return arrayList;
        } catch (Throwable th2) {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            throw th2;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: o */
    public List<C14170p> mo74581o(int i10) throws Throwable {
        C1211n0 c1211n0;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        c1211n0M6534d.mo6540i(1, i10);
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            int iM76504d = C14757a.m76504d(cursorM76511g, "required_network_type");
            int iM76504d2 = C14757a.m76504d(cursorM76511g, "requires_charging");
            int iM76504d3 = C14757a.m76504d(cursorM76511g, "requires_device_idle");
            int iM76504d4 = C14757a.m76504d(cursorM76511g, "requires_battery_not_low");
            int iM76504d5 = C14757a.m76504d(cursorM76511g, "requires_storage_not_low");
            int iM76504d6 = C14757a.m76504d(cursorM76511g, "trigger_content_update_delay");
            int iM76504d7 = C14757a.m76504d(cursorM76511g, "trigger_max_content_delay");
            int iM76504d8 = C14757a.m76504d(cursorM76511g, "content_uri_triggers");
            int iM76504d9 = C14757a.m76504d(cursorM76511g, "id");
            int iM76504d10 = C14757a.m76504d(cursorM76511g, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            int iM76504d11 = C14757a.m76504d(cursorM76511g, "worker_class_name");
            int iM76504d12 = C14757a.m76504d(cursorM76511g, "input_merger_class_name");
            int iM76504d13 = C14757a.m76504d(cursorM76511g, "input");
            int iM76504d14 = C14757a.m76504d(cursorM76511g, "output");
            c1211n0 = c1211n0M6534d;
            try {
                int iM76504d15 = C14757a.m76504d(cursorM76511g, "initial_delay");
                int iM76504d16 = C14757a.m76504d(cursorM76511g, "interval_duration");
                int iM76504d17 = C14757a.m76504d(cursorM76511g, "flex_duration");
                int iM76504d18 = C14757a.m76504d(cursorM76511g, "run_attempt_count");
                int iM76504d19 = C14757a.m76504d(cursorM76511g, "backoff_policy");
                int iM76504d20 = C14757a.m76504d(cursorM76511g, "backoff_delay_duration");
                int iM76504d21 = C14757a.m76504d(cursorM76511g, "period_start_time");
                int iM76504d22 = C14757a.m76504d(cursorM76511g, "minimum_retention_duration");
                int iM76504d23 = C14757a.m76504d(cursorM76511g, "schedule_requested_at");
                int iM76504d24 = C14757a.m76504d(cursorM76511g, "run_in_foreground");
                int iM76504d25 = C14757a.m76504d(cursorM76511g, "out_of_quota_policy");
                int i11 = iM76504d14;
                ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
                while (cursorM76511g.moveToNext()) {
                    String string = cursorM76511g.getString(iM76504d9);
                    int i12 = iM76504d9;
                    String string2 = cursorM76511g.getString(iM76504d11);
                    int i13 = iM76504d11;
                    C20534b c20534b = new C20534b();
                    int i14 = iM76504d;
                    c20534b.m96915k(C14176v.m74596e(cursorM76511g.getInt(iM76504d)));
                    c20534b.m96917m(cursorM76511g.getInt(iM76504d2) != 0);
                    c20534b.m96918n(cursorM76511g.getInt(iM76504d3) != 0);
                    c20534b.m96916l(cursorM76511g.getInt(iM76504d4) != 0);
                    c20534b.m96919o(cursorM76511g.getInt(iM76504d5) != 0);
                    int i15 = iM76504d2;
                    int i16 = iM76504d3;
                    c20534b.m96920p(cursorM76511g.getLong(iM76504d6));
                    c20534b.m96921q(cursorM76511g.getLong(iM76504d7));
                    c20534b.m96914j(C14176v.m74593b(cursorM76511g.getBlob(iM76504d8)));
                    C14170p c14170p = new C14170p(string, string2);
                    c14170p.f78224b = C14176v.m74598g(cursorM76511g.getInt(iM76504d10));
                    c14170p.f78226d = cursorM76511g.getString(iM76504d12);
                    c14170p.f78227e = C1285b.m6839g(cursorM76511g.getBlob(iM76504d13));
                    int i17 = i11;
                    c14170p.f78228f = C1285b.m6839g(cursorM76511g.getBlob(i17));
                    i11 = i17;
                    int i18 = iM76504d15;
                    c14170p.f78229g = cursorM76511g.getLong(i18);
                    int i19 = iM76504d12;
                    int i20 = iM76504d16;
                    c14170p.f78230h = cursorM76511g.getLong(i20);
                    int i21 = iM76504d4;
                    int i22 = iM76504d17;
                    c14170p.f78231i = cursorM76511g.getLong(i22);
                    int i23 = iM76504d18;
                    c14170p.f78233k = cursorM76511g.getInt(i23);
                    int i24 = iM76504d19;
                    c14170p.f78234l = C14176v.m74595d(cursorM76511g.getInt(i24));
                    iM76504d17 = i22;
                    int i25 = iM76504d20;
                    c14170p.f78235m = cursorM76511g.getLong(i25);
                    int i26 = iM76504d21;
                    c14170p.f78236n = cursorM76511g.getLong(i26);
                    iM76504d21 = i26;
                    int i27 = iM76504d22;
                    c14170p.f78237o = cursorM76511g.getLong(i27);
                    int i28 = iM76504d23;
                    c14170p.f78238p = cursorM76511g.getLong(i28);
                    int i29 = iM76504d24;
                    c14170p.f78239q = cursorM76511g.getInt(i29) != 0;
                    int i30 = iM76504d25;
                    c14170p.f78240r = C14176v.m74597f(cursorM76511g.getInt(i30));
                    c14170p.f78232j = c20534b;
                    arrayList.add(c14170p);
                    iM76504d20 = i25;
                    iM76504d4 = i21;
                    iM76504d19 = i24;
                    iM76504d25 = i30;
                    iM76504d2 = i15;
                    iM76504d12 = i19;
                    iM76504d15 = i18;
                    iM76504d16 = i20;
                    iM76504d18 = i23;
                    iM76504d23 = i28;
                    iM76504d9 = i12;
                    iM76504d11 = i13;
                    iM76504d = i14;
                    iM76504d24 = i29;
                    iM76504d22 = i27;
                    iM76504d3 = i16;
                }
                cursorM76511g.close();
                c1211n0.m6543l();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorM76511g.close();
                c1211n0.m6543l();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            c1211n0 = c1211n0M6534d;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: p */
    public void mo74582p(String str, C1285b c1285b) throws Throwable {
        this.f78249a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78252d.acquire();
        byte[] bArrM6840k = C1285b.m6840k(c1285b);
        if (bArrM6840k == null) {
            interfaceC15911gAcquire.mo6544s(1);
        } else {
            interfaceC15911gAcquire.mo6536S0(1, bArrM6840k);
        }
        if (str == null) {
            interfaceC15911gAcquire.mo6544s(2);
        } else {
            interfaceC15911gAcquire.mo6535C0(2, str);
        }
        this.f78249a.beginTransaction();
        try {
            interfaceC15911gAcquire.mo75807B();
            this.f78249a.setTransactionSuccessful();
        } finally {
            this.f78249a.endTransaction();
            this.f78252d.release(interfaceC15911gAcquire);
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: q */
    public List<C14170p> mo74583q() throws Throwable {
        C1211n0 c1211n0;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            int iM76504d = C14757a.m76504d(cursorM76511g, "required_network_type");
            int iM76504d2 = C14757a.m76504d(cursorM76511g, "requires_charging");
            int iM76504d3 = C14757a.m76504d(cursorM76511g, "requires_device_idle");
            int iM76504d4 = C14757a.m76504d(cursorM76511g, "requires_battery_not_low");
            int iM76504d5 = C14757a.m76504d(cursorM76511g, "requires_storage_not_low");
            int iM76504d6 = C14757a.m76504d(cursorM76511g, "trigger_content_update_delay");
            int iM76504d7 = C14757a.m76504d(cursorM76511g, "trigger_max_content_delay");
            int iM76504d8 = C14757a.m76504d(cursorM76511g, "content_uri_triggers");
            int iM76504d9 = C14757a.m76504d(cursorM76511g, "id");
            int iM76504d10 = C14757a.m76504d(cursorM76511g, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            int iM76504d11 = C14757a.m76504d(cursorM76511g, "worker_class_name");
            int iM76504d12 = C14757a.m76504d(cursorM76511g, "input_merger_class_name");
            int iM76504d13 = C14757a.m76504d(cursorM76511g, "input");
            int iM76504d14 = C14757a.m76504d(cursorM76511g, "output");
            c1211n0 = c1211n0M6534d;
            try {
                int iM76504d15 = C14757a.m76504d(cursorM76511g, "initial_delay");
                int iM76504d16 = C14757a.m76504d(cursorM76511g, "interval_duration");
                int iM76504d17 = C14757a.m76504d(cursorM76511g, "flex_duration");
                int iM76504d18 = C14757a.m76504d(cursorM76511g, "run_attempt_count");
                int iM76504d19 = C14757a.m76504d(cursorM76511g, "backoff_policy");
                int iM76504d20 = C14757a.m76504d(cursorM76511g, "backoff_delay_duration");
                int iM76504d21 = C14757a.m76504d(cursorM76511g, "period_start_time");
                int iM76504d22 = C14757a.m76504d(cursorM76511g, "minimum_retention_duration");
                int iM76504d23 = C14757a.m76504d(cursorM76511g, "schedule_requested_at");
                int iM76504d24 = C14757a.m76504d(cursorM76511g, "run_in_foreground");
                int iM76504d25 = C14757a.m76504d(cursorM76511g, "out_of_quota_policy");
                int i10 = iM76504d14;
                ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
                while (cursorM76511g.moveToNext()) {
                    String string = cursorM76511g.getString(iM76504d9);
                    int i11 = iM76504d9;
                    String string2 = cursorM76511g.getString(iM76504d11);
                    int i12 = iM76504d11;
                    C20534b c20534b = new C20534b();
                    int i13 = iM76504d;
                    c20534b.m96915k(C14176v.m74596e(cursorM76511g.getInt(iM76504d)));
                    c20534b.m96917m(cursorM76511g.getInt(iM76504d2) != 0);
                    c20534b.m96918n(cursorM76511g.getInt(iM76504d3) != 0);
                    c20534b.m96916l(cursorM76511g.getInt(iM76504d4) != 0);
                    c20534b.m96919o(cursorM76511g.getInt(iM76504d5) != 0);
                    int i14 = iM76504d2;
                    int i15 = iM76504d3;
                    c20534b.m96920p(cursorM76511g.getLong(iM76504d6));
                    c20534b.m96921q(cursorM76511g.getLong(iM76504d7));
                    c20534b.m96914j(C14176v.m74593b(cursorM76511g.getBlob(iM76504d8)));
                    C14170p c14170p = new C14170p(string, string2);
                    c14170p.f78224b = C14176v.m74598g(cursorM76511g.getInt(iM76504d10));
                    c14170p.f78226d = cursorM76511g.getString(iM76504d12);
                    c14170p.f78227e = C1285b.m6839g(cursorM76511g.getBlob(iM76504d13));
                    int i16 = i10;
                    c14170p.f78228f = C1285b.m6839g(cursorM76511g.getBlob(i16));
                    i10 = i16;
                    int i17 = iM76504d15;
                    c14170p.f78229g = cursorM76511g.getLong(i17);
                    int i18 = iM76504d13;
                    int i19 = iM76504d16;
                    c14170p.f78230h = cursorM76511g.getLong(i19);
                    int i20 = iM76504d4;
                    int i21 = iM76504d17;
                    c14170p.f78231i = cursorM76511g.getLong(i21);
                    int i22 = iM76504d18;
                    c14170p.f78233k = cursorM76511g.getInt(i22);
                    int i23 = iM76504d19;
                    c14170p.f78234l = C14176v.m74595d(cursorM76511g.getInt(i23));
                    iM76504d17 = i21;
                    int i24 = iM76504d20;
                    c14170p.f78235m = cursorM76511g.getLong(i24);
                    int i25 = iM76504d21;
                    c14170p.f78236n = cursorM76511g.getLong(i25);
                    iM76504d21 = i25;
                    int i26 = iM76504d22;
                    c14170p.f78237o = cursorM76511g.getLong(i26);
                    int i27 = iM76504d23;
                    c14170p.f78238p = cursorM76511g.getLong(i27);
                    int i28 = iM76504d24;
                    c14170p.f78239q = cursorM76511g.getInt(i28) != 0;
                    int i29 = iM76504d25;
                    c14170p.f78240r = C14176v.m74597f(cursorM76511g.getInt(i29));
                    c14170p.f78232j = c20534b;
                    arrayList.add(c14170p);
                    iM76504d20 = i24;
                    iM76504d4 = i20;
                    iM76504d19 = i23;
                    iM76504d25 = i29;
                    iM76504d2 = i14;
                    iM76504d13 = i18;
                    iM76504d15 = i17;
                    iM76504d16 = i19;
                    iM76504d18 = i22;
                    iM76504d23 = i27;
                    iM76504d9 = i11;
                    iM76504d11 = i12;
                    iM76504d = i13;
                    iM76504d24 = i28;
                    iM76504d22 = i26;
                    iM76504d3 = i15;
                }
                cursorM76511g.close();
                c1211n0.m6543l();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorM76511g.close();
                c1211n0.m6543l();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            c1211n0 = c1211n0M6534d;
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: r */
    public boolean mo74584r() {
        boolean z10 = false;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f78249a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78249a, c1211n0M6534d, false, null);
        try {
            if (cursorM76511g.moveToFirst() && cursorM76511g.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: s */
    public int mo74585s(String str) {
        this.f78249a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78255g.acquire();
        if (str == null) {
            interfaceC15911gAcquire.mo6544s(1);
        } else {
            interfaceC15911gAcquire.mo6535C0(1, str);
        }
        this.f78249a.beginTransaction();
        try {
            int iMo75807B = interfaceC15911gAcquire.mo75807B();
            this.f78249a.setTransactionSuccessful();
            return iMo75807B;
        } finally {
            this.f78249a.endTransaction();
            this.f78255g.release(interfaceC15911gAcquire);
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: t */
    public int mo74586t(String str) {
        this.f78249a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78254f.acquire();
        if (str == null) {
            interfaceC15911gAcquire.mo6544s(1);
        } else {
            interfaceC15911gAcquire.mo6535C0(1, str);
        }
        this.f78249a.beginTransaction();
        try {
            int iMo75807B = interfaceC15911gAcquire.mo75807B();
            this.f78249a.setTransactionSuccessful();
            return iMo75807B;
        } finally {
            this.f78249a.endTransaction();
            this.f78254f.release(interfaceC15911gAcquire);
        }
    }

    @Override // p362h6.InterfaceC14171q
    /* JADX INFO: renamed from: u */
    public void mo74587u(String str, long j10) {
        this.f78249a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78253e.acquire();
        interfaceC15911gAcquire.mo6540i(1, j10);
        if (str == null) {
            interfaceC15911gAcquire.mo6544s(2);
        } else {
            interfaceC15911gAcquire.mo6535C0(2, str);
        }
        this.f78249a.beginTransaction();
        try {
            interfaceC15911gAcquire.mo75807B();
            this.f78249a.setTransactionSuccessful();
        } finally {
            this.f78249a.endTransaction();
            this.f78253e.release(interfaceC15911gAcquire);
        }
    }
}
