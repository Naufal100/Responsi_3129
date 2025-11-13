package com.example.responsi_3129

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val editTextTitle: EditText = findViewById(R.id.edit_text_title)
        val editTextContent: EditText = findViewById(R.id.edit_text_content)
        val radioGroupPriority: RadioGroup = findViewById(R.id.radio_group_priority)
        val buttonSave: Button = findViewById(R.id.button_save)

        buttonSave.setOnClickListener {
            val title = editTextTitle.text.toString()
            val content = editTextContent.text.toString()
            val selectedPriorityId = radioGroupPriority.checkedRadioButtonId
            val radioButton: RadioButton = findViewById(selectedPriorityId)
            val priority = radioButton.text.toString()

            NoteRepository.notes.add(Note(title, content, priority))

            finish()
        }
    }
}