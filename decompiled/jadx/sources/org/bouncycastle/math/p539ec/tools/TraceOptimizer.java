package org.bouncycastle.math.p539ec.tools;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.TreeSet;
import org.bouncycastle.asn1.p532x9.ECNamedCurveTable;
import org.bouncycastle.asn1.p532x9.X9ECParameters;
import org.bouncycastle.crypto.p533ec.CustomNamedCurves;
import org.bouncycastle.math.p539ec.ECAlgorithms;
import org.bouncycastle.math.p539ec.ECCurve;
import org.bouncycastle.math.p539ec.ECFieldElement;
import org.bouncycastle.util.Integers;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class TraceOptimizer {
    private static final BigInteger ONE = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: R */
    private static final SecureRandom f88455R = new SecureRandom();

    private static int calculateTrace(ECFieldElement eCFieldElement) {
        int fieldSize = eCFieldElement.getFieldSize();
        int iNumberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(fieldSize);
        ECFieldElement eCFieldElementAdd = eCFieldElement;
        int i10 = 1;
        while (iNumberOfLeadingZeros > 0) {
            eCFieldElementAdd = eCFieldElementAdd.squarePow(i10).add(eCFieldElementAdd);
            iNumberOfLeadingZeros--;
            i10 = fieldSize >>> iNumberOfLeadingZeros;
            if ((i10 & 1) != 0) {
                eCFieldElementAdd = eCFieldElementAdd.square().add(eCFieldElement);
            }
        }
        if (eCFieldElementAdd.isZero()) {
            return 0;
        }
        if (eCFieldElementAdd.isOne()) {
            return 1;
        }
        C18248r0.m88772a("Internal error in trace calculation");
        return 0;
    }

    private static ArrayList enumToList(Enumeration enumeration) {
        ArrayList arrayList = new ArrayList();
        while (enumeration.hasMoreElements()) {
            arrayList.add(enumeration.nextElement());
        }
        return arrayList;
    }

    public static void implPrintNonZeroTraceBits(X9ECParameters x9ECParameters) {
        PrintStream printStream;
        StringBuilder sb2;
        ECCurve curve = x9ECParameters.getCurve();
        int fieldSize = curve.getFieldSize();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < fieldSize; i10++) {
            if ((i10 & 1) != 0 || i10 == 0) {
                if (calculateTrace(curve.fromBigInteger(ONE.shiftLeft(i10))) != 0) {
                    arrayList.add(Integers.valueOf(i10));
                    printStream = System.out;
                    sb2 = new StringBuilder(" ");
                    sb2.append(i10);
                    printStream.print(sb2.toString());
                }
            } else if (arrayList.contains(Integers.valueOf(i10 >>> 1))) {
                arrayList.add(Integers.valueOf(i10));
                printStream = System.out;
                sb2 = new StringBuilder(" ");
                sb2.append(i10);
                printStream.print(sb2.toString());
            }
        }
        System.out.println();
        for (int i11 = 0; i11 < 1000; i11++) {
            BigInteger bigInteger = new BigInteger(fieldSize, f88455R);
            int iCalculateTrace = calculateTrace(curve.fromBigInteger(bigInteger));
            int i12 = 0;
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                if (bigInteger.testBit(((Integer) arrayList.get(i13)).intValue())) {
                    i12 ^= 1;
                }
            }
            if (iCalculateTrace != i12) {
                C18248r0.m88772a("Optimized-trace sanity check failed");
                return;
            }
        }
    }

    public static void main(String[] strArr) {
        TreeSet<String> treeSet = new TreeSet(enumToList(ECNamedCurveTable.getNames()));
        treeSet.addAll(enumToList(CustomNamedCurves.getNames()));
        for (String str : treeSet) {
            X9ECParameters byName = CustomNamedCurves.getByName(str);
            if (byName == null) {
                byName = ECNamedCurveTable.getByName(str);
            }
            if (byName != null && ECAlgorithms.isF2mCurve(byName.getCurve())) {
                System.out.print(str + SystemInfoUtil.COLON);
                implPrintNonZeroTraceBits(byName);
            }
        }
    }

    public static void printNonZeroTraceBits(X9ECParameters x9ECParameters) {
        if (ECAlgorithms.isF2mCurve(x9ECParameters.getCurve())) {
            implPrintNonZeroTraceBits(x9ECParameters);
        } else {
            C16412h0.m82600a("Trace only defined over characteristic-2 fields");
        }
    }
}
