package com.example.retrylab7;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    TextView etName, etAge, etEyeColor, etSearch, tvOutput, tvSelected;
     int SelectedPersonIndex = 0;
    public final int MAX_PEOPLE = 100;
    int peopleCount = 0;
    Person[] person = new Person[MAX_PEOPLE];;
    int currentPerson = 0;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        onInIt();
    }

    public void onAddPerson(View view){
        if(!etName.getText().toString().isEmpty() && !etAge.getText().toString().isEmpty() && !etEyeColor.getText().toString().isEmpty() ){
            for(Eye eye: Eye.values()) {
                if(eye.toString().toLowerCase().matches(etEyeColor.getText().toString().toLowerCase())) {
                    Person person = new Person(etName.getText().toString(), Integer.parseInt(etAge.getText().toString()), eye);
                    this.person[peopleCount++] = person;
                    updateSelectedPerson();
                }
            }
        }
    }

    public void onSearch(View v){
    String searchPerson = etSearch.getText().toString();

        for (int index = 0; index < peopleCount  ; index++) {
          // System.out.println(currentPerson);

            if(person[index].getName().toLowerCase().contains(etSearch.getText().toString().toLowerCase())){
                //tvOutput.setText("Name: " + person[index].getName() + "\nAge: " + person[index].getAge() + "\nEye: " + person[index].getEye().toString());
                tvOutput.setText(person[index].getName());
//                peopleCount = index;
                tvSelected.setText(" Current Person: " + (peopleCount + 1) + "/" +currentPerson );
            } else {
                tvOutput.setText(" you are not able to enter anymore people.");
            }


        }









    }


    public void OnPrevious(View v){
        if (currentPerson == 0){
            currentPerson = peopleCount;
            tvOutput.setText(person[currentPerson].toString());
        }else {
            tvOutput.setText(person[currentPerson--].toString());
        }


    }

    public void onNext(View v){
        if(currentPerson == peopleCount){
            currentPerson = 0;
            tvOutput.setText(person[currentPerson].toString());
        } else {
            tvOutput.setText(person[currentPerson++].toString());
        }
    }

    public void onClear(View v) {
        person = new Person[MAX_PEOPLE];
        currentPerson = 0;
//        for (int i = 0; i < peopleCount; i++) {
//            person[i] = null;
//        }
    }




    private void onInIt(){
        person = new Person[MAX_PEOPLE];
        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etEyeColor = findViewById(R.id.etEyeColor);
        etSearch = findViewById(R.id.btnSearch);
        tvOutput = findViewById(R.id.tvOutput);
        tvSelected = findViewById(R.id.tvSelected);
    }

    private void updateSelectedPerson(){
        tvSelected.setText("Selected Person: " + peopleCount + "/" + MAX_PEOPLE);
    }

}
