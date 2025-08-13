package com.example.whatdoicook;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Toast;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void buttonPressed(View view) {
        Context context = getApplicationContext();
        CharSequence text = "LETSGOOOOOOO";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText(context, text, duration);
        toast.show();
    }

    public void omgPressed(View view) {
        Context context = getApplicationContext();
        CharSequence text = "OMG";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText(context, text, duration);
        toast.show();
    }

    @SuppressLint("SetWorldReadable")
    private File writeToFile(String text) throws IOException {
        Context context = getApplicationContext();
        String path = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Documents/RecipeFolder/";
        File file = new File(path, "test_file.txt");
        file.setReadable(true, false);
        file.setExecutable(true, false);
        file.setWritable(true, false);
        FileOutputStream stream = new FileOutputStream(file);
        try {
            stream.write(text.getBytes());
        } finally {
            stream.close();
        }
        return file;
    }

    private String readFromFile(File file) throws IOException {
        int length = (int) file.length();
        byte[] bytes = new byte[length];
        FileInputStream input = new FileInputStream(file);
        try {
            input.read(bytes);
        } finally {
            input.close();
        }
        String contents = new String(bytes);
        return contents;
    }

    public void main(View view) throws IOException {
        String first_text = new String("let's see if this works.");
        File created_file = writeToFile(first_text);
        String file_content = readFromFile(created_file);
        Context context = getApplicationContext();
        Toast toast = Toast.makeText(context, file_content, Toast.LENGTH_LONG);
        toast.show();
    }
}