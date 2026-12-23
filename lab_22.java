package com.example.janvi_105;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

public class lab_22 extends AppCompatActivity {

    ListView listView;

    ArrayList<String> contactList = new ArrayList<>();
    ArrayList<String> phoneList = new ArrayList<>();

    private static final int CONTACT_PERMISSION = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab_22);

        listView = findViewById(R.id.listView);

        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.READ_CONTACTS)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.READ_CONTACTS},
                    CONTACT_PERMISSION);

        } else {
            loadContacts();
        }

        listView.setOnItemClickListener((parent, view, position, id) -> {

            String phone = phoneList.get(position);

            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + Uri.encode(phone)));

            startActivity(intent);
        });
    }

    private void loadContacts() {

        contactList.clear();
        phoneList.clear();

        Cursor cursor = getContentResolver().query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                null,
                null,
                null,
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
        );

        if (cursor != null) {

            int nameIndex = cursor.getColumnIndex(
                    ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME);

            int numberIndex = cursor.getColumnIndex(
                    ContactsContract.CommonDataKinds.Phone.NUMBER);

            while (cursor.moveToNext()) {

                String name = cursor.getString(nameIndex);
                String phone = cursor.getString(numberIndex);

                contactList.add(name + "\n" + phone);
                phoneList.add(phone);
            }

            cursor.close();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                contactList
        );

        listView.setAdapter(adapter);

        if (contactList.isEmpty()) {
            Toast.makeText(this, "No contacts found",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions, int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults);

        if (requestCode == CONTACT_PERMISSION) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                loadContacts();

            } else {
                Toast.makeText(this,
                        "Contact permission is required",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
}
