package com.mithrilmania.blocktopograph;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;

import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * Logger. Firebase Analytics and Fabric/Crashlytics were removed (Fabric was shut
 * down and the io.fabric Gradle plugin no longer resolves). The public API is kept
 * intact so the rest of the app compiles unchanged; analytics/crash methods are now
 * no-ops that only write to logcat.
 */
public class Log {

    public static final String ANA_PARAM_CREATE_WORLD_TYPE = "cw_type";
    public static final String ANA_PARAM_MAINACT_MENU_TYPE = "mam_type";
    public static final int ANA_PARAM_MAINACT_MENU_TYPE_OPEN = 123;
    public static final int ANA_PARAM_MAINACT_MENU_TYPE_HELP = 130;
    public static final int ANA_PARAM_MAINACT_MENU_TYPE_ABOUT = 199;

    private static final String LOG_TAG = "Blocktopo";

    private static String concat(@NonNull Object caller, @NonNull String msg) {
        Class clazz;
        if (caller instanceof Class) clazz = (Class) caller;
        else clazz = caller.getClass();
        return clazz.getSimpleName() + ": " + msg;
    }

    public static void enableFirebaseAnalytics(@NonNull Context context) {
        // no-op: analytics removed
    }

    public static void enableCrashlytics(@NonNull Context context) {
        // no-op: Crashlytics/Fabric removed
    }

    public static void d(@NonNull Object caller, @NonNull String msg) {
        android.util.Log.d(LOG_TAG, concat(caller, msg));
    }

    public static void d(@NonNull Object caller, @NonNull Throwable throwable) {
        StringWriter sw = new StringWriter(4096);
        PrintWriter pw = new PrintWriter(sw);
        throwable.printStackTrace(pw);
        android.util.Log.e(LOG_TAG, concat(caller, sw.toString()));
    }

    public static void e(@NonNull Object caller, @NonNull String msg) {
        android.util.Log.e(LOG_TAG, concat(caller, msg));
    }

    public static void e(@NonNull Object caller, @NonNull Throwable throwable) {
        StringWriter sw = new StringWriter(4096);
        PrintWriter pw = new PrintWriter(sw);
        throwable.printStackTrace(pw);
        android.util.Log.e(LOG_TAG, concat(caller, sw.toString()));
    }

    public static void logFirebaseEvent(@NonNull Context context, @NonNull CustomFirebaseEvent firebaseEvent) {
        // no-op: analytics removed
    }

    public static void logFirebaseEvent(@NonNull Context context, @NonNull CustomFirebaseEvent firebaseEvent, @NonNull Bundle eventContent) {
        // no-op: analytics removed
    }

    public enum CustomFirebaseEvent {

        MAPFRAGMENT_OPEN("map_fragment_open"),
        MAPFRAGMENT_RESUME("map_fragment_resume"),
        MAPFRAGMENT_RESET("map_fragment_reset"),
        NBT_EDITOR_OPEN("nbt_editor_open"),
        NBT_EDITOR_SAVE("nbt_editor_save"),
        WORLD_OPEN("world_open"),
        WORLD_RESUME("world_resume"),
        GPS_LOCATE("gps_player"),
        MAINACT_MENU_OPEN("mainact_menu"),
        CREATE_WORLD_OPEN("create_world_open"),
        CREATE_WORLD_SAVE("create_world_save"),
        SELECTION("selection_begin"),
        SNR_OPEN("snr_open"),
        SNR_EXEC("snr_exec"),
        DCHUNK("dchunk_open"),
        CH_BIOME("ch_biome_open");

        public final String eventID;

        CustomFirebaseEvent(String eventID) {
            this.eventID = eventID;
        }
    }

}
