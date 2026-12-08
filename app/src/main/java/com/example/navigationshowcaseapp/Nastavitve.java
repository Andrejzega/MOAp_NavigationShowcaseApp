package com.example.navigationshowcaseapp;

import android.content.Context;
import android.content.SharedPreferences;

public class Nastavitve {

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences("nastavitve", Context.MODE_PRIVATE);
    }

    public static boolean temnaTema(Context context) {
        return prefs(context).getBoolean("temna_tema", false);
    }

    public static void shraniTemnaTema(Context context, boolean vrednost) {
        prefs(context).edit().putBoolean("temna_tema", vrednost).apply();
    }

    public static int pisava(Context context) {
        return prefs(context).getInt("pisava", 1);
    }

    public static void shraniPisava(Context context, int vrednost) {
        prefs(context).edit().putInt("pisava", vrednost).apply();
    }

    public static float velikostPisave(Context context) {
        float[] velikosti = {13f, 15f, 18f};
        return velikosti[pisava(context)];
    }

    public static boolean mreza(Context context) {
        return prefs(context).getBoolean("mreza", false);
    }

    public static void shraniMreza(Context context, boolean vrednost) {
        prefs(context).edit().putBoolean("mreza", vrednost).apply();
    }

    public static int razvrstitev(Context context) {
        return prefs(context).getInt("razvrstitev", 2);
    }

    public static void shraniRazvrstitev(Context context, int vrednost) {
        prefs(context).edit().putInt("razvrstitev", vrednost).apply();
    }
}
