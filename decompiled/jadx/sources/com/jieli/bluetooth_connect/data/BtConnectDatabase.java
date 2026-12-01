package com.jieli.bluetooth_connect.data;

import android.content.Context;
import androidx.room.AbstractC1189c0;
import androidx.room.C1226v;
import com.jieli.bluetooth_connect.data.dao.HistoryRecordDao;
import p361h5.AbstractC14154a;
import p474m5.InterfaceC15907c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BtConnectDatabase extends AbstractC1189c0 {
    public static final String DATABASE_NAME = "bt_data.db";
    static final AbstractC14154a MIGRATION_1_2;
    static final AbstractC14154a MIGRATION_2_3;
    static final AbstractC14154a MIGRATION_3_4;

    static {
        int i10 = 3;
        MIGRATION_3_4 = new AbstractC14154a(i10, 4) { // from class: com.jieli.bluetooth_connect.data.BtConnectDatabase.1
            @Override // p361h5.AbstractC14154a
            public void migrate(InterfaceC15907c interfaceC15907c) {
                interfaceC15907c.mo75800z("ALTER TABLE HistoryRecord ADD COLUMN `irk_value` TEXT DEFAULT \"\"");
            }
        };
        int i11 = 2;
        MIGRATION_2_3 = new AbstractC14154a(i11, i10) { // from class: com.jieli.bluetooth_connect.data.BtConnectDatabase.2
            @Override // p361h5.AbstractC14154a
            public void migrate(InterfaceC15907c interfaceC15907c) {
                interfaceC15907c.mo75800z("ALTER TABLE HistoryRecord ADD COLUMN `update_address` TEXT DEFAULT \"\"");
            }
        };
        MIGRATION_1_2 = new AbstractC14154a(1, i11) { // from class: com.jieli.bluetooth_connect.data.BtConnectDatabase.3
            @Override // p361h5.AbstractC14154a
            public void migrate(InterfaceC15907c interfaceC15907c) {
                interfaceC15907c.mo75800z("ALTER TABLE HistoryRecord RENAME TO __HistoryRecord_old");
                interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `HistoryRecord` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `address` TEXT NOT NULL, `mapped_address` TEXT, `dev_type` INTEGER NOT NULL, `connect_type` INTEGER NOT NULL, `sdk_flag` INTEGER NOT NULL, `vid` INTEGER NOT NULL, `uid` INTEGER NOT NULL, `pid` INTEGER NOT NULL, `left_dev_lat` REAL NOT NULL, `left_dev_lon` REAL NOT NULL, `left_dev_update_time` INTEGER NOT NULL, `right_dev_lat` REAL NOT NULL, `right_dev_lon` REAL NOT NULL, `right_dev_update_time` INTEGER NOT NULL, `online_time` INTEGER NOT NULL)");
                interfaceC15907c.mo75800z("INSERT INTO `HistoryRecord`(`name`, `address`, `mapped_address`, `dev_type`, `connect_type`, `sdk_flag`, `vid`, `uid`, `pid`, `left_dev_lat`, `left_dev_lon`, `left_dev_update_time`, `right_dev_lat`, `right_dev_lon`, `right_dev_update_time`, `online_time`) SELECT `name`, `address`, `mapped_address`, `dev_type`, `connect_type`, `sdk_flag`, `vid`, `uid`, `pid`, `left_dev_lat`, `left_dev_lon`, `left_dev_update_time`, `right_dev_lat`, `right_dev_lon`, `right_dev_update_time`, `online_time` FROM __HistoryRecord_old");
                interfaceC15907c.mo75800z("DROP TABLE __HistoryRecord_old;");
            }
        };
    }

    public static BtConnectDatabase buildDatabase(Context context) {
        return (BtConnectDatabase) C1226v.m6615a(context, BtConnectDatabase.class, DATABASE_NAME).m6453c().m6452b(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4).m6454d();
    }

    public abstract HistoryRecordDao historyRecordDao();
}
