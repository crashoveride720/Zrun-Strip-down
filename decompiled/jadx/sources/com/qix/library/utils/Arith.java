package com.qix.library.utils;

import java.math.BigDecimal;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public class Arith {
    private static final int DEF_DIV_SCALE = 6;

    private Arith() {
    }

    public static double add(double d10, double d11) {
        return new BigDecimal(Double.toString(d10)).add(new BigDecimal(Double.toString(d11))).doubleValue();
    }

    public static float convertsToFloat(double d10) {
        return new BigDecimal(d10).floatValue();
    }

    public static int convertsToInt(double d10) {
        return new BigDecimal(d10).intValue();
    }

    public static long convertsToLong(double d10) {
        return new BigDecimal(d10).longValue();
    }

    public static double div(double d10, double d11, int i10) {
        if (i10 >= 0) {
            try {
                return new BigDecimal(Double.toString(d10)).divide(new BigDecimal(Double.toString(d11)), i10, 4).doubleValue();
            } catch (ArithmeticException unused) {
                return 0.0d;
            }
        }
        C16412h0.m82600a("The scale must be a positive integer or zero");
        return 0.0d;
    }

    public static double mul(double d10, double d11) {
        return new BigDecimal(Double.toString(d10)).multiply(new BigDecimal(Double.toString(d11))).doubleValue();
    }

    public static double returnMax(double d10, double d11) {
        return new BigDecimal(d10).max(new BigDecimal(d11)).doubleValue();
    }

    public static double returnMin(double d10, double d11) {
        return new BigDecimal(d10).min(new BigDecimal(d11)).doubleValue();
    }

    public static double round(double d10, int i10) {
        if (i10 >= 0) {
            return new BigDecimal(Double.toString(d10)).divide(new BigDecimal("1"), i10, 4).doubleValue();
        }
        C16412h0.m82600a("The scale must be a positive integer or zero");
        return 0.0d;
    }

    public static double sub(double d10, double d11) {
        return new BigDecimal(Double.toString(d10)).subtract(new BigDecimal(Double.toString(d11))).doubleValue();
    }

    public static double div(double d10, double d11) {
        return div(d10, d11, 6);
    }
}
