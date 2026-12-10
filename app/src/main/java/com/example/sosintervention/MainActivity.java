package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// الشاشة الرئيسية للتطبيق: تعرض قائمة الخبراء وتتيح تصفيتهم حسب التوفر
public class MainActivity extends AppCompatActivity {

    private CheckBox cbDisponibles;
    private ListView lvExperts;

    // قائمة تحتوي على جميع الخبراء، وقائمة ثانية للعرض والتصفية
    private ArrayList<Expert> tousLesExperts;
    private ArrayList<Expert> expertsAffiches;
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط مكونات الواجهة باستعمال الـ IDs الخاصة بك
        cbDisponibles = findViewById(R.id.filtreDispo);
        lvExperts = findViewById(R.id.listeExpert);

        // تهيئة القوائم وتعبئة بيانات 12 خبيراً
        tousLesExperts = new ArrayList<>();
        remplirListeExperts();

        // في البداية نعرض جميع الخبراء
        expertsAffiches = new ArrayList<>(tousLesExperts);

        // إنشاء المحول وربطه بالقائمة
        adapter = new ExpertAdapter(this, expertsAffiches);
        lvExperts.setAdapter(adapter);

        // برمجة التصفية عند تغيير حالة خانة الاختيار دون إنشاء محول جديد
        cbDisponibles.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                filtrerExperts(isChecked);
            }
        });

        // الانتقال إلى شاشة التفاصيل عند الضغط على خبير (Explicit Intent)
        lvExperts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Expert expertSelectionne = expertsAffiches.get(position);
                // نبحث عن الترتيب الحقيقي للخبير داخل القائمة الأصلية المكونة من 12 خبيراً
                int positionReelle = tousLesExperts.indexOf(expertSelectionne) + 1;

                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                // إرسال جميع البيانات بمفاتيح تبدأ بـ RS_ حسب تعليمات الأستاذ
                intent.putExtra("RS_NOM", expertSelectionne.getNom());
                intent.putExtra("RS_SPECIALITE", expertSelectionne.getSpecialite());
                intent.putExtra("RS_TARIF", expertSelectionne.getTarifHoraire());
                intent.putExtra("RS_TELEPHONE", expertSelectionne.getTelephone());
                intent.putExtra("RS_EMAIL", expertSelectionne.getEmail());
                intent.putExtra("RS_LATITUDE", expertSelectionne.getLatitude());
                intent.putExtra("RS_LONGITUDE", expertSelectionne.getLongitude());
                intent.putExtra("RS_DISPONIBLE", expertSelectionne.isEstDisponible());
                intent.putExtra("RS_POSITION", positionReelle);
                intent.putExtra("RS_TOTAL", tousLesExperts.size());

                startActivity(intent);
            }
        });
    }

    // دالة لتحديث القائمة المعروضة دون إعادة إنشاء الـ Adapter
    private void filtrerExperts(boolean uniquementDisponibles) {
        expertsAffiches.clear();
        for (Expert e : tousLesExperts) {
            if (!uniquementDisponibles || e.isEstDisponible()) {
                expertsAffiches.add(e);
            }
        }
        adapter.notifyDataSetChanged();
    }

    // تعبئة قائمة تضم 12 خبيراً في اختصاصات متنوعة بإحداثيات حقيقية في تونس
    private void remplirListeExperts() {
        tousLesExperts.add(new Expert("Ahmed Ben Ali", "Électricien", 45.0, "20111222", "ahmed.elec@email.tn", 36.8065, 10.1815, true, android.R.drawable.ic_menu_manage));
        tousLesExperts.add(new Expert("Sami Trabelsi", "Plombier", 40.0, "21333444", "sami.plombier@email.tn", 36.8189, 10.1658, true, android.R.drawable.ic_menu_compass));
        tousLesExperts.add(new Expert("Karim Gharbi", "Serrurier", 65.0, "22555666", "karim.serrurier@email.tn", 36.8450, 10.1970, false, android.R.drawable.ic_lock_lock));
        tousLesExperts.add(new Expert("Youssef Mansouri", "Technicien Internet / Telecom", 50.0, "23777888", "youssef.telecom@email.tn", 36.8510, 10.2050, true, android.R.drawable.ic_menu_share));
        tousLesExperts.add(new Expert("Mohamed Jaziri", "Réparateur machines à café", 70.0, "24999000", "mohamed.cafe@email.tn", 36.7980, 10.1750, false, android.R.drawable.ic_menu_preferences));
        tousLesExperts.add(new Expert("Walid Mejri", "Climatisation", 55.0, "25123456", "walid.clim@email.tn", 36.8320, 10.1480, true, android.R.drawable.ic_menu_rotate));
        tousLesExperts.add(new Expert("Amine Khelifi", "Réparateur électroménager", 60.0, "26654321", "amine.electro@email.tn", 36.8620, 10.1820, false, android.R.drawable.ic_menu_edit));
        tousLesExperts.add(new Expert("Nizar Bouazizi", "Électricien", 35.0, "27112233", "nizar.elec@email.tn", 36.7850, 10.1620, true, android.R.drawable.ic_menu_manage));
        tousLesExperts.add(new Expert("Houssem Hammami", "Plombier", 55.0, "28445566", "houssem.plomb@email.tn", 36.8100, 10.2200, false, android.R.drawable.ic_menu_compass));
        tousLesExperts.add(new Expert("Bilel Dridi", "Serrurier", 45.0, "29778899", "bilel.serrure@email.tn", 36.8750, 10.2400, true, android.R.drawable.ic_lock_lock));
        tousLesExperts.add(new Expert("Tarek Ayari", "Climatisation", 80.0, "50123987", "tarek.clim@email.tn", 36.8400, 10.1600, false, android.R.drawable.ic_menu_rotate));
        tousLesExperts.add(new Expert("Mehdi Chaabane", "Réparateur électroménager", 40.0, "52987654", "mehdi.electro@email.tn", 36.8010, 10.1550, true, android.R.drawable.ic_menu_edit));
    }
}