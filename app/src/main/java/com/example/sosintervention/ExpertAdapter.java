package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

// une ListView héritant obligatoirement de ArrayAdapter<Expert>.
public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
        }

        // nchoufou w njibou l'expert selon position mte3ou f liste
        Expert expert = getItem(position);

        LinearLayout container = convertView.findViewById(R.id.itemContainer);
        ImageView imgSpecialite = convertView.findViewById(R.id.imgSpecialite);
        TextView tvNom = convertView.findViewById(R.id.nomExp);
        TextView tvSpecialite = convertView.findViewById(R.id.specialisteExp);
        TextView tvTarif = convertView.findViewById(R.id.tarifExp);
        View viewPastille = convertView.findViewById(R.id.viewPastilleDispo);

        if (expert != null) {
            // bch n3abew les donnes d'expert ken mafamech
            imgSpecialite.setImageResource(expert.getIconeResId());
            tvNom.setText(expert.getNom());
            tvSpecialite.setText(expert.getSpecialite());
            tvTarif.setText(expert.getTarifHoraire() + " DT/h");

            // nbadlou loun selon disponibilité ta3 l'expet
            if (expert.isEstDisponible()) {
                viewPastille.setBackgroundColor(Color.parseColor("#22C55E"));
            } else {
                viewPastille.setBackgroundColor(Color.parseColor("#EF4444"));
            }

            // si l exepert non dispo et tarif >50 lounl fond ywali gris feteh w loun lktiba mta3 soum ywalli rouge
            if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
                container.setBackgroundColor(Color.parseColor("#E2E8F0"));
                tvTarif.setTextColor(Color.RED);
                tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                container.setBackgroundColor(Color.WHITE);
                tvTarif.setTextColor(Color.parseColor("#0F172A"));
                tvTarif.setPaintFlags(tvTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            }
        }

        return convertView;
    }
}