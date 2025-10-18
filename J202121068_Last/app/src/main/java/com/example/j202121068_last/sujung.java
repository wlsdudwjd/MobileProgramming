package com.example.j202121068_last;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;

public class sujung extends Activity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sujung);
        setTitle("연락처 수정 및 삭제");


        Button sujung, sakje, chiso;

        sujung = (Button) findViewById(R.id.sujung);
        sakje = (Button) findViewById(R.id.sakje);
        chiso = (Button) findViewById(R.id.chiso);

        sujung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                View dialogView = (View) View.inflate(sujung.this, R.layout.a, null);
                AlertDialog.Builder dlg = new AlertDialog.Builder(sujung.this);
                dlg.setTitle("수정 여부 확인");
                dlg.setView(dialogView);
                dlg.setPositiveButton("수정", null);
                dlg.setNegativeButton("취소", null);
                dlg.show();
            }
        });

        sakje.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                View dialogView = (View) View.inflate(sujung.this, R.layout.a, null);
                AlertDialog.Builder dlg = new AlertDialog.Builder(sujung.this);
                dlg.setTitle("삭제 여부 확인");
                dlg.setView(dialogView);
                dlg.setPositiveButton("삭제", null);
                dlg.setNegativeButton("취소", null);
                dlg.show();
            }
        });

        chiso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
