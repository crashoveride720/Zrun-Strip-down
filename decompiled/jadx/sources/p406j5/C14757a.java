package p406j5;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import jo.C15099c;
import p765yn.C20796n;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: j5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C14757a {
    /* JADX INFO: renamed from: a */
    public static final Cursor m76501a(Cursor cursor) throws IllegalAccessException, IOException, InvocationTargetException {
        cursor.getClass();
        Cursor cursor2 = cursor;
        try {
            Cursor cursor3 = cursor2;
            MatrixCursor matrixCursor = new MatrixCursor(cursor3.getColumnNames(), cursor3.getCount());
            while (cursor3.moveToNext()) {
                Object[] objArr = new Object[cursor3.getColumnCount()];
                int columnCount = cursor.getColumnCount();
                for (int i10 = 0; i10 < columnCount; i10++) {
                    int type = cursor3.getType(i10);
                    if (type == 0) {
                        objArr[i10] = null;
                    } else if (type == 1) {
                        objArr[i10] = Long.valueOf(cursor3.getLong(i10));
                    } else if (type == 2) {
                        objArr[i10] = Double.valueOf(cursor3.getDouble(i10));
                    } else if (type == 3) {
                        objArr[i10] = cursor3.getString(i10);
                    } else {
                        if (type != 4) {
                            throw new IllegalStateException();
                        }
                        objArr[i10] = cursor3.getBlob(i10);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            C15099c.m78093a(cursor2, null);
            return matrixCursor;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(cursor2, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m76502b(Cursor cursor, String str) {
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m76503c(Cursor cursor, String str) {
        cursor.getClass();
        str.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        return columnIndex2 >= 0 ? columnIndex2 : m76502b(cursor, str);
    }

    /* JADX INFO: renamed from: d */
    public static final int m76504d(Cursor cursor, String str) {
        String strM97686b0;
        cursor.getClass();
        str.getClass();
        int iM76503c = m76503c(cursor, str);
        if (iM76503c >= 0) {
            return iM76503c;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            columnNames.getClass();
            strM97686b0 = C20796n.m97686b0(columnNames, null, null, null, 0, null, null, 63, null);
        } catch (Exception e10) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e10);
            strM97686b0 = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        C18113c0.m88308a("column '", str, "' does not exist. Available columns: ", strM97686b0);
        return 0;
    }
}
