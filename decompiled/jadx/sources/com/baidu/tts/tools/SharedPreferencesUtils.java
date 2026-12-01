package com.baidu.tts.tools;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public class SharedPreferencesUtils {
    public static final String LICENSE_EXPIRES = "getLicense_expires";
    public static final String LICENSE_IS_REGISTER = "isRegister";
    public static final String LICENSE_LAST_ERROR_NO = "getLicense_err_no";
    public static final String LICENSE_LAST_SN = "SN";
    public static final String LICENSE_TIME = "getLicense_time";
    public static String PREFERENCE_NAME = "AndroidTTS";

    public SharedPreferencesUtils() {
        throw new AssertionError();
    }

    public static boolean getBoolean(Context context, String str, boolean z10) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getBoolean(str, z10);
    }

    public static float getFloat(Context context, String str, float f10) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getFloat(str, f10);
    }

    public static int getInt(Context context, String str, int i10) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getInt(str, i10);
    }

    public static long getLong(Context context, String str, long j10) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getLong(str, j10);
    }

    public static String getString(Context context, String str, String str2) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getString(str, str2);
    }

    public static boolean putBoolean(Context context, String str, boolean z10) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putBoolean(str, z10);
        return editorEdit.commit();
    }

    public static boolean putFloat(Context context, String str, float f10) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putFloat(str, f10);
        return editorEdit.commit();
    }

    public static boolean putInt(Context context, String str, int i10) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putInt(str, i10);
        return editorEdit.commit();
    }

    public static boolean putLong(Context context, String str, long j10) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putLong(str, j10);
        return editorEdit.commit();
    }

    public static boolean putString(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putString(str, str2);
        return editorEdit.commit();
    }

    public static boolean getBoolean(Context context, String str) {
        return getBoolean(context, str, false);
    }

    public static float getFloat(Context context, String str) {
        return getFloat(context, str, -1.0f);
    }

    public static int getInt(Context context, String str) {
        return getInt(context, str, -1);
    }

    public static long getLong(Context context, String str) {
        return getLong(context, str, -1L);
    }

    public static String getString(Context context, String str) {
        return getString(context, str, null);
    }
}
