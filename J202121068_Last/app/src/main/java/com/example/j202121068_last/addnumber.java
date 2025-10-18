package com.example.j202121068_last;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class addnumber extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.addnumber);
        setTitle("연락처 추가");

        Button btnadd, btncancel;
        EditText edtName, edtPhone;
        btnadd = (Button) findViewById(R.id.btnadd2);
        btncancel = (Button) findViewById(R.id.btncancel);
        edtName = (EditText) findViewById(R.id.editTextText);
        edtPhone = (EditText) findViewById(R.id.editTextText2);

        btncancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        btnadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = edtName.getText().toString();
                String phone = edtPhone.getText().toString();
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("phone", phone);
                startActivityForResult(intent, 0);

            }
        });


    }


}
