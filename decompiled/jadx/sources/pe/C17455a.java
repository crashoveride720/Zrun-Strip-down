package pe;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* JADX INFO: renamed from: pe.a */
/* JADX INFO: loaded from: classes3.dex */
public class C17455a {

    /* JADX INFO: renamed from: pe.a$a */
    public static class a extends RuntimeException {
        public a(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb2.append(str);
            sb2.append(" Parcel: pos=");
            sb2.append(iDataPosition);
            sb2.append(" size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: A */
    public static IBinder m85336A(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return strongBinder;
    }

    /* JADX INFO: renamed from: B */
    public static int m85337B(Parcel parcel, int i10) {
        m85343H(parcel, i10, 4);
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: C */
    public static Integer m85338C(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        if (iM85340E == 0) {
            return null;
        }
        m85344I(parcel, i10, iM85340E, 4);
        return Integer.valueOf(parcel.readInt());
    }

    /* JADX INFO: renamed from: D */
    public static long m85339D(Parcel parcel, int i10) {
        m85343H(parcel, i10, 8);
        return parcel.readLong();
    }

    /* JADX INFO: renamed from: E */
    public static int m85340E(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: F */
    public static void m85341F(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + m85340E(parcel, i10));
    }

    /* JADX INFO: renamed from: G */
    public static int m85342G(Parcel parcel) {
        int iM85370z = m85370z(parcel);
        int iM85340E = m85340E(parcel, iM85370z);
        int iM85366v = m85366v(iM85370z);
        int iDataPosition = parcel.dataPosition();
        if (iM85366v != 20293) {
            throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iM85370z))), parcel);
        }
        int i10 = iM85340E + iDataPosition;
        if (i10 >= iDataPosition && i10 <= parcel.dataSize()) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i10).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i10);
        throw new a(sb2.toString(), parcel);
    }

    /* JADX INFO: renamed from: H */
    public static void m85343H(Parcel parcel, int i10, int i11) {
        int iM85340E = m85340E(parcel, i10);
        if (iM85340E == i11) {
            return;
        }
        String hexString = Integer.toHexString(iM85340E);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(iM85340E).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(iM85340E);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new a(sb2.toString(), parcel);
    }

    /* JADX INFO: renamed from: I */
    public static void m85344I(Parcel parcel, int i10, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        String hexString = Integer.toHexString(i11);
        int length = String.valueOf(i12).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(i11).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i12);
        sb2.append(" got ");
        sb2.append(i11);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new a(sb2.toString(), parcel);
    }

    /* JADX INFO: renamed from: a */
    public static BigDecimal m85345a(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i11 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i11);
    }

    /* JADX INFO: renamed from: b */
    public static BigDecimal[] m85346b(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i12] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iM85340E);
        return bigDecimalArr;
    }

    /* JADX INFO: renamed from: c */
    public static BigInteger m85347c(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return new BigInteger(bArrCreateByteArray);
    }

    /* JADX INFO: renamed from: d */
    public static BigInteger[] m85348d(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bigIntegerArr[i12] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iM85340E);
        return bigIntegerArr;
    }

    /* JADX INFO: renamed from: e */
    public static boolean[] m85349e(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return zArrCreateBooleanArray;
    }

    /* JADX INFO: renamed from: f */
    public static Bundle m85350f(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m85351g(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return bArrCreateByteArray;
    }

    /* JADX INFO: renamed from: h */
    public static double[] m85352h(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return dArrCreateDoubleArray;
    }

    /* JADX INFO: renamed from: i */
    public static float[] m85353i(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return fArrCreateFloatArray;
    }

    /* JADX INFO: renamed from: j */
    public static int[] m85354j(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return iArrCreateIntArray;
    }

    /* JADX INFO: renamed from: k */
    public static ArrayList<Integer> m85355k(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i11 = parcel.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iM85340E);
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public static long[] m85356l(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return jArrCreateLongArray;
    }

    /* JADX INFO: renamed from: m */
    public static Parcel m85357m(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iM85340E);
        parcel.setDataPosition(iDataPosition + iM85340E);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: n */
    public static Parcel[] m85358n(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = parcel.readInt();
            if (i13 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i13);
                parcelArr[i12] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i13);
            } else {
                parcelArr[i12] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iM85340E);
        return parcelArr;
    }

    /* JADX INFO: renamed from: o */
    public static <T extends Parcelable> T m85359o(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM85340E);
        return tCreateFromParcel;
    }

    /* JADX INFO: renamed from: p */
    public static String m85360p(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return string;
    }

    /* JADX INFO: renamed from: q */
    public static String[] m85361q(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return strArrCreateStringArray;
    }

    /* JADX INFO: renamed from: r */
    public static ArrayList<String> m85362r(Parcel parcel, int i10) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM85340E);
        return arrayListCreateStringArrayList;
    }

    /* JADX INFO: renamed from: s */
    public static <T> T[] m85363s(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM85340E);
        return tArr;
    }

    /* JADX INFO: renamed from: t */
    public static <T> ArrayList<T> m85364t(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iM85340E = m85340E(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM85340E == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM85340E);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: u */
    public static void m85365u(Parcel parcel, int i10) {
        if (parcel.dataPosition() == i10) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 26);
        sb2.append("Overread allowed size end=");
        sb2.append(i10);
        throw new a(sb2.toString(), parcel);
    }

    /* JADX INFO: renamed from: v */
    public static int m85366v(int i10) {
        return (char) i10;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m85367w(Parcel parcel, int i10) {
        m85343H(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: x */
    public static double m85368x(Parcel parcel, int i10) {
        m85343H(parcel, i10, 8);
        return parcel.readDouble();
    }

    /* JADX INFO: renamed from: y */
    public static float m85369y(Parcel parcel, int i10) {
        m85343H(parcel, i10, 4);
        return parcel.readFloat();
    }

    /* JADX INFO: renamed from: z */
    public static int m85370z(Parcel parcel) {
        return parcel.readInt();
    }
}
