package com.example.navigationshowcaseapp;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

public class Akcije {

    public static boolean izvedi(Activity activity, int id, Termin termin, Runnable osvezi) {
        if (id == R.id.kontekst_uredi) {
            Intent intent = new Intent(activity, ObrazecActivity.class);
            intent.putExtra(ObrazecActivity.ID, termin.id);
            activity.startActivity(intent);
            return true;
        } else if (id == R.id.kontekst_deli) {
            deli(activity, termin);
            return true;
        } else if (id == R.id.kontekst_izbrisi) {
            izbrisi(activity, termin, osvezi);
            return true;
        } else if (id == R.id.kontekst_priljubljeno) {
            BazaPodatkov baza = new BazaPodatkov(activity);
            baza.nastaviPriljubljen(termin.id, !termin.priljubljen);
            int sporocilo = termin.priljubljen ? R.string.sporocilo_odstranjeno_priljubljeno : R.string.sporocilo_dodano_priljubljeno;
            Toast.makeText(activity, sporocilo, Toast.LENGTH_SHORT).show();
            osvezi.run();
            return true;
        } else if (id == R.id.kontekst_kopiraj) {
            ClipboardManager odlozisce = (ClipboardManager) activity.getSystemService(Context.CLIPBOARD_SERVICE);
            odlozisce.setPrimaryClip(ClipData.newPlainText(termin.naslov, termin.naslov + "\n" + termin.opis));
            Toast.makeText(activity, R.string.sporocilo_kopirano, Toast.LENGTH_SHORT).show();
            return true;
        }
        return false;
    }

    public static void deli(Activity activity, Termin termin) {
        String[] kategorije = activity.getResources().getStringArray(R.array.kategorije);
        String besedilo = termin.naslov + "\n"
                + kategorije[termin.kategorija] + "\n"
                + activity.getString(R.string.podrobnosti_stranka) + ": " + termin.stranka + "\n"
                + activity.getString(R.string.polje_termin) + ": " + activity.getString(R.string.termin_cas, Termin.lepDatum(termin.datum), termin.ura) + "\n\n"
                + termin.opis;
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, termin.naslov);
        intent.putExtra(Intent.EXTRA_TEXT, besedilo);
        activity.startActivity(Intent.createChooser(intent, activity.getString(R.string.deli_z)));
    }

    public static void izbrisi(Activity activity, Termin termin, Runnable osvezi) {
        new AlertDialog.Builder(activity)
                .setTitle(R.string.kontekst_izbrisi)
                .setMessage(activity.getString(R.string.izbrisi_vprasanje, termin.naslov))
                .setPositiveButton(R.string.gumb_izbrisi, (dialog, which) -> {
                    new BazaPodatkov(activity).izbrisi(termin.id);
                    Toast.makeText(activity, R.string.sporocilo_izbrisano, Toast.LENGTH_SHORT).show();
                    osvezi.run();
                })
                .setNegativeButton(R.string.gumb_preklici, null)
                .show();
    }

    public static void deliAplikacijo(Activity activity) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, activity.getString(R.string.deli_aplikacijo_besedilo));
        activity.startActivity(Intent.createChooser(intent, activity.getString(R.string.deli_z)));
    }

    public static void oAplikaciji(Activity activity) {
        String verzija = "1.0";
        try {
            verzija = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            verzija = "1.0";
        }
        new AlertDialog.Builder(activity)
                .setTitle(R.string.naslov_o_aplikaciji)
                .setIcon(R.mipmap.ic_launcher_round)
                .setMessage(activity.getString(R.string.o_aplikaciji_besedilo, verzija, activity.getString(R.string.avtor)))
                .setPositiveButton(R.string.gumb_v_redu, null)
                .show();
    }
}
