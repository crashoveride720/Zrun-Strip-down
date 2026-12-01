package p566q1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import java.io.Serializable;
import p739xn.C20232n;

/* JADX INFO: renamed from: q1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C17535e {
    /* JADX INFO: renamed from: a */
    public static final Bundle m85572a(C20232n<String, ? extends Object>... c20232nArr) {
        Bundle bundle = new Bundle(c20232nArr.length);
        for (C20232n<String, ? extends Object> c20232n : c20232nArr) {
            String strM95606a = c20232n.m95606a();
            Object objM95607b = c20232n.m95607b();
            if (objM95607b == null) {
                bundle.putString(strM95606a, null);
            } else if (objM95607b instanceof Boolean) {
                bundle.putBoolean(strM95606a, ((Boolean) objM95607b).booleanValue());
            } else if (objM95607b instanceof Byte) {
                bundle.putByte(strM95606a, ((Number) objM95607b).byteValue());
            } else if (objM95607b instanceof Character) {
                bundle.putChar(strM95606a, ((Character) objM95607b).charValue());
            } else if (objM95607b instanceof Double) {
                bundle.putDouble(strM95606a, ((Number) objM95607b).doubleValue());
            } else if (objM95607b instanceof Float) {
                bundle.putFloat(strM95606a, ((Number) objM95607b).floatValue());
            } else if (objM95607b instanceof Integer) {
                bundle.putInt(strM95606a, ((Number) objM95607b).intValue());
            } else if (objM95607b instanceof Long) {
                bundle.putLong(strM95606a, ((Number) objM95607b).longValue());
            } else if (objM95607b instanceof Short) {
                bundle.putShort(strM95606a, ((Number) objM95607b).shortValue());
            } else if (objM95607b instanceof Bundle) {
                bundle.putBundle(strM95606a, (Bundle) objM95607b);
            } else if (objM95607b instanceof CharSequence) {
                bundle.putCharSequence(strM95606a, (CharSequence) objM95607b);
            } else if (objM95607b instanceof Parcelable) {
                bundle.putParcelable(strM95606a, (Parcelable) objM95607b);
            } else if (objM95607b instanceof boolean[]) {
                bundle.putBooleanArray(strM95606a, (boolean[]) objM95607b);
            } else if (objM95607b instanceof byte[]) {
                bundle.putByteArray(strM95606a, (byte[]) objM95607b);
            } else if (objM95607b instanceof char[]) {
                bundle.putCharArray(strM95606a, (char[]) objM95607b);
            } else if (objM95607b instanceof double[]) {
                bundle.putDoubleArray(strM95606a, (double[]) objM95607b);
            } else if (objM95607b instanceof float[]) {
                bundle.putFloatArray(strM95606a, (float[]) objM95607b);
            } else if (objM95607b instanceof int[]) {
                bundle.putIntArray(strM95606a, (int[]) objM95607b);
            } else if (objM95607b instanceof long[]) {
                bundle.putLongArray(strM95606a, (long[]) objM95607b);
            } else if (objM95607b instanceof short[]) {
                bundle.putShortArray(strM95606a, (short[]) objM95607b);
            } else if (objM95607b instanceof Object[]) {
                Class<?> componentType = objM95607b.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(strM95606a, (Parcelable[]) objM95607b);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(strM95606a, (String[]) objM95607b);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(strM95606a, (CharSequence[]) objM95607b);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        C17534d.m85571a("Illegal value array type ", componentType.getCanonicalName(), " for key \"", strM95606a, 34);
                        return null;
                    }
                    bundle.putSerializable(strM95606a, (Serializable) objM95607b);
                }
            } else if (objM95607b instanceof Serializable) {
                bundle.putSerializable(strM95606a, (Serializable) objM95607b);
            } else if (objM95607b instanceof IBinder) {
                bundle.putBinder(strM95606a, (IBinder) objM95607b);
            } else if (objM95607b instanceof Size) {
                C17532b.m85567a(bundle, strM95606a, (Size) objM95607b);
            } else {
                if (!(objM95607b instanceof SizeF)) {
                    C17534d.m85571a("Illegal value type ", objM95607b.getClass().getCanonicalName(), " for key \"", strM95606a, 34);
                    return null;
                }
                C17532b.m85568b(bundle, strM95606a, (SizeF) objM95607b);
            }
        }
        return bundle;
    }
}
