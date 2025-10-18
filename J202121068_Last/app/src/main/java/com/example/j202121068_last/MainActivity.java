package com.example.j202121068_last;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    ListView list, list2;
    myDBHelper myHelper;
    EditText edtName, edtPhone;
    SQLiteDatabase sqlDB;
    Button btnadd;
    String name, phone;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        MenuInflater mInflater = getMenuInflater();
        mInflater.inflate(R.menu.menu1, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId() == R.id.reset){
            View dialogView = (View) View.inflate(MainActivity.this, R.layout.dialog, null);
            AlertDialog.Builder dlg = new AlertDialog.Builder(MainActivity.this);
            dlg.setTitle("데이터베이스 초기화");
            dlg.setView(dialogView);
            dlg.setPositiveButton("확인", null);
            dlg.setNegativeButton("취소", null);
            dlg.show();
            return true;
        } else if (item.getItemId() == R.id.backup){

            
            Toast.makeText(getApplicationContext(), "202121068.txt에 백업하였습니다.", Toast.LENGTH_SHORT).show();
            return true;
        }
        return false;
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        setTitle("202121068 정진영");
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        final ArrayList<String> namelist = new ArrayList<String>();
        final ArrayList<String> numberlist = new ArrayList<String>();
        namelist.add("홍길동");
        numberlist.add("010-1234-5678");
        namelist.add("정진영");
        numberlist.add("010-5351-1302");


        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, namelist);
        ArrayAdapter<String> adapter2 = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, numberlist);

        list = (ListView) findViewById(R.id.list);
        list2 = (ListView) findViewById(R.id.list2);
        list.setAdapter(adapter);
        list2.setAdapter(adapter2);

//        Intent intent = getIntent();
//        if(intent != null){
//            name = intent.getStringExtra("name");
//            phone = intent.getStringExtra("phone");
//            namelist.add(name);
//            numberlist.add(phone);
//            adapter.notifyDataSetChanged();
//            adapter2.notifyDataSetChanged();
//        }
        btnadd = (Button) findViewById(R.id.btnadd);

        btnadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), addnumber.class);
                startActivity(intent);

            }

        });




        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Uri uri = Uri.parse("tel:" + numberlist.get(i));
                Intent intent = new Intent(Intent.ACTION_DIAL, uri);
                startActivity(intent);
            }
        });
        list2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Uri uri = Uri.parse("tel:" + numberlist.get(i));
                Intent intent = new Intent(Intent.ACTION_DIAL, uri);
                startActivity(intent);
            }
        });

        list.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent = new Intent(getApplicationContext(), sujung.class);
                startActivity(intent);
                return true;
            }
        });
        list2.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent = new Intent(getApplicationContext(), sujung.class);
                startActivity(intent);
                return true;
            }
        });






    }


}