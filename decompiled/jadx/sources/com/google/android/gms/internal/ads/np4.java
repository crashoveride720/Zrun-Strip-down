package com.google.android.gms.internal.ads;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class np4 {

    /* JADX INFO: renamed from: a */
    public static final long[] f53458a;

    /* JADX INFO: renamed from: b */
    public static final long[] f53459b;

    /* JADX INFO: renamed from: c */
    public static final long[] f53460c;

    /* JADX INFO: renamed from: d */
    public static final fp4[][] f53461d;

    /* JADX INFO: renamed from: e */
    public static final fp4[] f53462e;

    /* JADX INFO: renamed from: f */
    public static final BigInteger f53463f;

    /* JADX INFO: renamed from: g */
    public static final BigInteger f53464g;

    /* JADX INFO: renamed from: h */
    public static final BigInteger f53465h;

    /* JADX INFO: renamed from: i */
    public static final BigInteger f53466i;

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        f53463f = bigIntegerSubtract;
        BigInteger bigIntegerMod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        f53464g = bigIntegerMod;
        BigInteger bigIntegerMod2 = BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        f53465h = bigIntegerMod2;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerModPow = bigIntegerValueOf.modPow(bigIntegerSubtract.subtract(bigInteger).divide(BigInteger.valueOf(4L)), bigIntegerSubtract);
        f53466i = bigIntegerModPow;
        lp4 lp4Var = new lp4(null);
        lp4Var.m52404d(BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract));
        BigInteger bigIntegerM52403c = lp4Var.m52403c();
        BigInteger bigIntegerMultiply = bigIntegerM52403c.pow(2).subtract(bigInteger).multiply(bigIntegerMod.multiply(bigIntegerM52403c.pow(2)).add(bigInteger).modInverse(bigIntegerSubtract));
        BigInteger bigIntegerModPow2 = bigIntegerMultiply.modPow(bigIntegerSubtract.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), bigIntegerSubtract);
        if (!bigIntegerModPow2.pow(2).subtract(bigIntegerMultiply).mod(bigIntegerSubtract).equals(BigInteger.ZERO)) {
            bigIntegerModPow2 = bigIntegerModPow2.multiply(bigIntegerModPow).mod(bigIntegerSubtract);
        }
        if (bigIntegerModPow2.testBit(0)) {
            bigIntegerModPow2 = bigIntegerSubtract.subtract(bigIntegerModPow2);
        }
        lp4Var.m52402b(bigIntegerModPow2);
        f53458a = sp4.m55796g(m53586b(bigIntegerMod));
        f53459b = sp4.m55796g(m53586b(bigIntegerMod2));
        f53460c = sp4.m55796g(m53586b(bigIntegerModPow));
        f53461d = (fp4[][]) Array.newInstance((Class<?>) fp4.class, 32, 8);
        lp4 lp4VarM53585a = lp4Var;
        for (int i10 = 0; i10 < 32; i10++) {
            lp4 lp4VarM53585a2 = lp4VarM53585a;
            for (int i11 = 0; i11 < 8; i11++) {
                f53461d[i10][i11] = m53587c(lp4VarM53585a2);
                lp4VarM53585a2 = m53585a(lp4VarM53585a2, lp4VarM53585a);
            }
            for (int i12 = 0; i12 < 8; i12++) {
                lp4VarM53585a = m53585a(lp4VarM53585a, lp4VarM53585a);
            }
        }
        lp4 lp4VarM53585a3 = m53585a(lp4Var, lp4Var);
        f53462e = new fp4[8];
        for (int i13 = 0; i13 < 8; i13++) {
            f53462e[i13] = m53587c(lp4Var);
            lp4Var = m53585a(lp4Var, lp4VarM53585a3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static lp4 m53585a(lp4 lp4Var, lp4 lp4Var2) {
        lp4 lp4Var3 = new lp4(null);
        BigInteger bigIntegerMultiply = f53464g.multiply(lp4Var.m52401a().multiply(lp4Var2.m52401a()).multiply(lp4Var.m52403c()).multiply(lp4Var2.m52403c()));
        BigInteger bigInteger = f53463f;
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger);
        BigInteger bigIntegerAdd = lp4Var.m52401a().multiply(lp4Var2.m52403c()).add(lp4Var2.m52401a().multiply(lp4Var.m52403c()));
        BigInteger bigInteger2 = BigInteger.ONE;
        lp4Var3.m52402b(bigIntegerAdd.multiply(bigInteger2.add(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger));
        lp4Var3.m52404d(lp4Var.m52403c().multiply(lp4Var2.m52403c()).add(lp4Var.m52401a().multiply(lp4Var2.m52401a())).multiply(bigInteger2.subtract(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger));
        return lp4Var3;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m53586b(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        System.arraycopy(byteArray, 0, bArr, 32 - length, length);
        for (int i10 = 0; i10 < 16; i10++) {
            byte b10 = bArr[i10];
            int i11 = 31 - i10;
            bArr[i10] = bArr[i11];
            bArr[i11] = b10;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static fp4 m53587c(lp4 lp4Var) {
        BigInteger bigIntegerAdd = lp4Var.m52403c().add(lp4Var.m52401a());
        BigInteger bigInteger = f53463f;
        return new fp4(sp4.m55796g(m53586b(bigIntegerAdd.mod(bigInteger))), sp4.m55796g(m53586b(lp4Var.m52403c().subtract(lp4Var.m52401a()).mod(bigInteger))), sp4.m55796g(m53586b(f53465h.multiply(lp4Var.m52401a()).multiply(lp4Var.m52403c()).mod(bigInteger))));
    }
}
