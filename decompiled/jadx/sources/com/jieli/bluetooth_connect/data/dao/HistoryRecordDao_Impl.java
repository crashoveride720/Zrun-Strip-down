package com.jieli.bluetooth_connect.data.dao;

import android.database.Cursor;
import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1194f;
import androidx.room.AbstractC1198h;
import androidx.room.C1211n0;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p406j5.C14757a;
import p406j5.C14758b;
import p474m5.InterfaceC15911g;

/* JADX INFO: loaded from: classes4.dex */
public final class HistoryRecordDao_Impl implements HistoryRecordDao {
    private final AbstractC1189c0 __db;
    private final AbstractC1194f<HistoryRecord> __deletionAdapterOfHistoryRecord;
    private final AbstractC1198h<HistoryRecord> __insertionAdapterOfHistoryRecord;
    private final AbstractC1194f<HistoryRecord> __updateAdapterOfHistoryRecord;

    public HistoryRecordDao_Impl(AbstractC1189c0 abstractC1189c0) {
        this.__db = abstractC1189c0;
        this.__insertionAdapterOfHistoryRecord = new AbstractC1198h<HistoryRecord>(abstractC1189c0) { // from class: com.jieli.bluetooth_connect.data.dao.HistoryRecordDao_Impl.1
            @Override // androidx.room.AbstractC1198h
            public void bind(InterfaceC15911g interfaceC15911g, HistoryRecord historyRecord) {
                interfaceC15911g.mo6540i(1, historyRecord.getId());
                if (historyRecord.getName() == null) {
                    interfaceC15911g.mo6544s(2);
                } else {
                    interfaceC15911g.mo6535C0(2, historyRecord.getName());
                }
                if (historyRecord.getAddress() == null) {
                    interfaceC15911g.mo6544s(3);
                } else {
                    interfaceC15911g.mo6535C0(3, historyRecord.getAddress());
                }
                if (historyRecord.getMappedAddress() == null) {
                    interfaceC15911g.mo6544s(4);
                } else {
                    interfaceC15911g.mo6535C0(4, historyRecord.getMappedAddress());
                }
                interfaceC15911g.mo6540i(5, historyRecord.getDevType());
                interfaceC15911g.mo6540i(6, historyRecord.getConnectType());
                interfaceC15911g.mo6540i(7, historyRecord.getSdkFlag());
                if (historyRecord.getIrkValue() == null) {
                    interfaceC15911g.mo6544s(8);
                } else {
                    interfaceC15911g.mo6535C0(8, historyRecord.getIrkValue());
                }
                interfaceC15911g.mo6540i(9, historyRecord.getVid());
                interfaceC15911g.mo6540i(10, historyRecord.getUid());
                interfaceC15911g.mo6540i(11, historyRecord.getPid());
                interfaceC15911g.mo6537b(12, historyRecord.getLeftDevLatitude());
                interfaceC15911g.mo6537b(13, historyRecord.getLeftDevLongitude());
                interfaceC15911g.mo6540i(14, historyRecord.getLeftDevUpdateTime());
                interfaceC15911g.mo6537b(15, historyRecord.getRightDevLatitude());
                interfaceC15911g.mo6537b(16, historyRecord.getRightDevLongitude());
                interfaceC15911g.mo6540i(17, historyRecord.getRightDevUpdateTime());
                interfaceC15911g.mo6540i(18, historyRecord.getOnlineTime());
                if (historyRecord.getUpdateAddress() == null) {
                    interfaceC15911g.mo6544s(19);
                } else {
                    interfaceC15911g.mo6535C0(19, historyRecord.getUpdateAddress());
                }
            }

            @Override // androidx.room.AbstractC1215p0
            public String createQuery() {
                return "INSERT OR ABORT INTO `HistoryRecord` (`id`,`name`,`address`,`mapped_address`,`dev_type`,`connect_type`,`sdk_flag`,`irk_value`,`vid`,`uid`,`pid`,`left_dev_lat`,`left_dev_lon`,`left_dev_update_time`,`right_dev_lat`,`right_dev_lon`,`right_dev_update_time`,`online_time`,`update_address`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deletionAdapterOfHistoryRecord = new AbstractC1194f<HistoryRecord>(abstractC1189c0) { // from class: com.jieli.bluetooth_connect.data.dao.HistoryRecordDao_Impl.2
            @Override // androidx.room.AbstractC1194f
            public void bind(InterfaceC15911g interfaceC15911g, HistoryRecord historyRecord) {
                interfaceC15911g.mo6540i(1, historyRecord.getId());
            }

            @Override // androidx.room.AbstractC1194f, androidx.room.AbstractC1215p0
            public String createQuery() {
                return "DELETE FROM `HistoryRecord` WHERE `id` = ?";
            }
        };
        this.__updateAdapterOfHistoryRecord = new AbstractC1194f<HistoryRecord>(abstractC1189c0) { // from class: com.jieli.bluetooth_connect.data.dao.HistoryRecordDao_Impl.3
            @Override // androidx.room.AbstractC1194f
            public void bind(InterfaceC15911g interfaceC15911g, HistoryRecord historyRecord) {
                interfaceC15911g.mo6540i(1, historyRecord.getId());
                if (historyRecord.getName() == null) {
                    interfaceC15911g.mo6544s(2);
                } else {
                    interfaceC15911g.mo6535C0(2, historyRecord.getName());
                }
                if (historyRecord.getAddress() == null) {
                    interfaceC15911g.mo6544s(3);
                } else {
                    interfaceC15911g.mo6535C0(3, historyRecord.getAddress());
                }
                if (historyRecord.getMappedAddress() == null) {
                    interfaceC15911g.mo6544s(4);
                } else {
                    interfaceC15911g.mo6535C0(4, historyRecord.getMappedAddress());
                }
                interfaceC15911g.mo6540i(5, historyRecord.getDevType());
                interfaceC15911g.mo6540i(6, historyRecord.getConnectType());
                interfaceC15911g.mo6540i(7, historyRecord.getSdkFlag());
                if (historyRecord.getIrkValue() == null) {
                    interfaceC15911g.mo6544s(8);
                } else {
                    interfaceC15911g.mo6535C0(8, historyRecord.getIrkValue());
                }
                interfaceC15911g.mo6540i(9, historyRecord.getVid());
                interfaceC15911g.mo6540i(10, historyRecord.getUid());
                interfaceC15911g.mo6540i(11, historyRecord.getPid());
                interfaceC15911g.mo6537b(12, historyRecord.getLeftDevLatitude());
                interfaceC15911g.mo6537b(13, historyRecord.getLeftDevLongitude());
                interfaceC15911g.mo6540i(14, historyRecord.getLeftDevUpdateTime());
                interfaceC15911g.mo6537b(15, historyRecord.getRightDevLatitude());
                interfaceC15911g.mo6537b(16, historyRecord.getRightDevLongitude());
                interfaceC15911g.mo6540i(17, historyRecord.getRightDevUpdateTime());
                interfaceC15911g.mo6540i(18, historyRecord.getOnlineTime());
                if (historyRecord.getUpdateAddress() == null) {
                    interfaceC15911g.mo6544s(19);
                } else {
                    interfaceC15911g.mo6535C0(19, historyRecord.getUpdateAddress());
                }
                interfaceC15911g.mo6540i(20, historyRecord.getId());
            }

            @Override // androidx.room.AbstractC1194f, androidx.room.AbstractC1215p0
            public String createQuery() {
                return "UPDATE OR ABORT `HistoryRecord` SET `id` = ?,`name` = ?,`address` = ?,`mapped_address` = ?,`dev_type` = ?,`connect_type` = ?,`sdk_flag` = ?,`irk_value` = ?,`vid` = ?,`uid` = ?,`pid` = ?,`left_dev_lat` = ?,`left_dev_lon` = ?,`left_dev_update_time` = ?,`right_dev_lat` = ?,`right_dev_lon` = ?,`right_dev_update_time` = ?,`online_time` = ?,`update_address` = ? WHERE `id` = ?";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void addHistoryRecord(HistoryRecord historyRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfHistoryRecord.insert(historyRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public HistoryRecord getHistoryRecord(String str) {
        C1211n0 c1211n0;
        HistoryRecord historyRecord;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT * FROM HistoryRecord WHERE address LIKE ? OR mapped_address LIKE ? OR update_address LIKE ? ORDER BY online_time DESC LIMIT 1", 3);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        if (str == null) {
            c1211n0M6534d.mo6544s(2);
        } else {
            c1211n0M6534d.mo6535C0(2, str);
        }
        if (str == null) {
            c1211n0M6534d.mo6544s(3);
        } else {
            c1211n0M6534d.mo6535C0(3, str);
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorM76511g = C14758b.m76511g(this.__db, c1211n0M6534d, false, null);
            try {
                int iM76504d = C14757a.m76504d(cursorM76511g, "id");
                int iM76504d2 = C14757a.m76504d(cursorM76511g, "name");
                int iM76504d3 = C14757a.m76504d(cursorM76511g, "address");
                int iM76504d4 = C14757a.m76504d(cursorM76511g, "mapped_address");
                int iM76504d5 = C14757a.m76504d(cursorM76511g, "dev_type");
                int iM76504d6 = C14757a.m76504d(cursorM76511g, "connect_type");
                int iM76504d7 = C14757a.m76504d(cursorM76511g, "sdk_flag");
                int iM76504d8 = C14757a.m76504d(cursorM76511g, "irk_value");
                int iM76504d9 = C14757a.m76504d(cursorM76511g, "vid");
                int iM76504d10 = C14757a.m76504d(cursorM76511g, "uid");
                int iM76504d11 = C14757a.m76504d(cursorM76511g, MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                int iM76504d12 = C14757a.m76504d(cursorM76511g, "left_dev_lat");
                int iM76504d13 = C14757a.m76504d(cursorM76511g, "left_dev_lon");
                c1211n0 = c1211n0M6534d;
                try {
                    int iM76504d14 = C14757a.m76504d(cursorM76511g, "left_dev_update_time");
                    try {
                        int iM76504d15 = C14757a.m76504d(cursorM76511g, "right_dev_lat");
                        int iM76504d16 = C14757a.m76504d(cursorM76511g, "right_dev_lon");
                        int iM76504d17 = C14757a.m76504d(cursorM76511g, "right_dev_update_time");
                        int iM76504d18 = C14757a.m76504d(cursorM76511g, "online_time");
                        int iM76504d19 = C14757a.m76504d(cursorM76511g, "update_address");
                        if (cursorM76511g.moveToFirst()) {
                            HistoryRecord historyRecord2 = new HistoryRecord();
                            historyRecord2.setId(cursorM76511g.getInt(iM76504d));
                            historyRecord2.setName(cursorM76511g.isNull(iM76504d2) ? null : cursorM76511g.getString(iM76504d2));
                            historyRecord2.setAddress(cursorM76511g.isNull(iM76504d3) ? null : cursorM76511g.getString(iM76504d3));
                            historyRecord2.setMappedAddress(cursorM76511g.isNull(iM76504d4) ? null : cursorM76511g.getString(iM76504d4));
                            historyRecord2.setDevType(cursorM76511g.getInt(iM76504d5));
                            historyRecord2.setConnectType(cursorM76511g.getInt(iM76504d6));
                            historyRecord2.setSdkFlag(cursorM76511g.getInt(iM76504d7));
                            historyRecord2.setIrkValue(cursorM76511g.isNull(iM76504d8) ? null : cursorM76511g.getString(iM76504d8));
                            historyRecord2.setVid(cursorM76511g.getInt(iM76504d9));
                            historyRecord2.setUid(cursorM76511g.getInt(iM76504d10));
                            historyRecord2.setPid(cursorM76511g.getInt(iM76504d11));
                            historyRecord2.setLeftDevLatitude(cursorM76511g.getDouble(iM76504d12));
                            historyRecord2.setLeftDevLongitude(cursorM76511g.getDouble(iM76504d13));
                            historyRecord2.setLeftDevUpdateTime(cursorM76511g.getLong(iM76504d14));
                            historyRecord2.setRightDevLatitude(cursorM76511g.getDouble(iM76504d15));
                            historyRecord2.setRightDevLongitude(cursorM76511g.getDouble(iM76504d16));
                            historyRecord2.setRightDevUpdateTime(cursorM76511g.getLong(iM76504d17));
                            historyRecord2.setOnlineTime(cursorM76511g.getLong(iM76504d18));
                            historyRecord2.setUpdateAddress(cursorM76511g.isNull(iM76504d19) ? null : cursorM76511g.getString(iM76504d19));
                            historyRecord = historyRecord2;
                        } else {
                            historyRecord = null;
                        }
                        this.__db.setTransactionSuccessful();
                        cursorM76511g.close();
                        c1211n0.m6543l();
                        this.__db.endTransaction();
                        return historyRecord;
                    } catch (Throwable th2) {
                        th = th2;
                        cursorM76511g.close();
                        c1211n0.m6543l();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                c1211n0 = c1211n0M6534d;
            }
        } catch (Throwable th5) {
            this.__db.endTransaction();
            throw th5;
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public List<HistoryRecord> getHistoryRecordList() {
        C1211n0 c1211n0;
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT * FROM HistoryRecord ORDER BY online_time DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorM76511g = C14758b.m76511g(this.__db, c1211n0M6534d, false, null);
            try {
                int iM76504d = C14757a.m76504d(cursorM76511g, "id");
                int iM76504d2 = C14757a.m76504d(cursorM76511g, "name");
                int iM76504d3 = C14757a.m76504d(cursorM76511g, "address");
                int iM76504d4 = C14757a.m76504d(cursorM76511g, "mapped_address");
                int iM76504d5 = C14757a.m76504d(cursorM76511g, "dev_type");
                int iM76504d6 = C14757a.m76504d(cursorM76511g, "connect_type");
                int iM76504d7 = C14757a.m76504d(cursorM76511g, "sdk_flag");
                int iM76504d8 = C14757a.m76504d(cursorM76511g, "irk_value");
                int iM76504d9 = C14757a.m76504d(cursorM76511g, "vid");
                int iM76504d10 = C14757a.m76504d(cursorM76511g, "uid");
                int iM76504d11 = C14757a.m76504d(cursorM76511g, MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                int iM76504d12 = C14757a.m76504d(cursorM76511g, "left_dev_lat");
                int iM76504d13 = C14757a.m76504d(cursorM76511g, "left_dev_lon");
                c1211n0 = c1211n0M6534d;
                try {
                    int iM76504d14 = C14757a.m76504d(cursorM76511g, "left_dev_update_time");
                    try {
                        int iM76504d15 = C14757a.m76504d(cursorM76511g, "right_dev_lat");
                        int iM76504d16 = C14757a.m76504d(cursorM76511g, "right_dev_lon");
                        int iM76504d17 = C14757a.m76504d(cursorM76511g, "right_dev_update_time");
                        int iM76504d18 = C14757a.m76504d(cursorM76511g, "online_time");
                        int iM76504d19 = C14757a.m76504d(cursorM76511g, "update_address");
                        int i10 = iM76504d14;
                        ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
                        while (cursorM76511g.moveToNext()) {
                            HistoryRecord historyRecord = new HistoryRecord();
                            ArrayList arrayList2 = arrayList;
                            historyRecord.setId(cursorM76511g.getInt(iM76504d));
                            historyRecord.setName(cursorM76511g.isNull(iM76504d2) ? null : cursorM76511g.getString(iM76504d2));
                            historyRecord.setAddress(cursorM76511g.isNull(iM76504d3) ? null : cursorM76511g.getString(iM76504d3));
                            historyRecord.setMappedAddress(cursorM76511g.isNull(iM76504d4) ? null : cursorM76511g.getString(iM76504d4));
                            historyRecord.setDevType(cursorM76511g.getInt(iM76504d5));
                            historyRecord.setConnectType(cursorM76511g.getInt(iM76504d6));
                            historyRecord.setSdkFlag(cursorM76511g.getInt(iM76504d7));
                            historyRecord.setIrkValue(cursorM76511g.isNull(iM76504d8) ? null : cursorM76511g.getString(iM76504d8));
                            historyRecord.setVid(cursorM76511g.getInt(iM76504d9));
                            historyRecord.setUid(cursorM76511g.getInt(iM76504d10));
                            historyRecord.setPid(cursorM76511g.getInt(iM76504d11));
                            int i11 = iM76504d;
                            historyRecord.setLeftDevLatitude(cursorM76511g.getDouble(iM76504d12));
                            historyRecord.setLeftDevLongitude(cursorM76511g.getDouble(iM76504d13));
                            int i12 = iM76504d2;
                            int i13 = i10;
                            int i14 = iM76504d13;
                            historyRecord.setLeftDevUpdateTime(cursorM76511g.getLong(i13));
                            int i15 = iM76504d15;
                            historyRecord.setRightDevLatitude(cursorM76511g.getDouble(i15));
                            int i16 = iM76504d16;
                            historyRecord.setRightDevLongitude(cursorM76511g.getDouble(i16));
                            int i17 = iM76504d17;
                            historyRecord.setRightDevUpdateTime(cursorM76511g.getLong(i17));
                            int i18 = iM76504d18;
                            historyRecord.setOnlineTime(cursorM76511g.getLong(i18));
                            int i19 = iM76504d19;
                            historyRecord.setUpdateAddress(cursorM76511g.isNull(i19) ? null : cursorM76511g.getString(i19));
                            arrayList2.add(historyRecord);
                            iM76504d17 = i17;
                            arrayList = arrayList2;
                            iM76504d2 = i12;
                            iM76504d15 = i15;
                            iM76504d19 = i19;
                            iM76504d13 = i14;
                            i10 = i13;
                            iM76504d16 = i16;
                            iM76504d18 = i18;
                            iM76504d = i11;
                        }
                        ArrayList arrayList3 = arrayList;
                        this.__db.setTransactionSuccessful();
                        cursorM76511g.close();
                        c1211n0.m6543l();
                        this.__db.endTransaction();
                        return arrayList3;
                    } catch (Throwable th2) {
                        th = th2;
                        cursorM76511g.close();
                        c1211n0.m6543l();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                c1211n0 = c1211n0M6534d;
            }
        } catch (Throwable th5) {
            this.__db.endTransaction();
            throw th5;
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void removeHistoryRecord(HistoryRecord historyRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfHistoryRecord.handle(historyRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void removeHistoryRecords(List<HistoryRecord> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfHistoryRecord.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void updateHistoryRecord(HistoryRecord historyRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfHistoryRecord.handle(historyRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void updateHistoryRecords(List<HistoryRecord> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfHistoryRecord.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
