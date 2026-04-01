package com.example.androidlr3

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment

class InputFragment : Fragment() {

    private val fileName = "students_data.txt"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rgFaculty = view.findViewById<RadioGroup>(R.id.rgFaculty)
        val rgCourse = view.findViewById<RadioGroup>(R.id.rgCourse)
        val btnOk = view.findViewById<Button>(R.id.btnOk)
        val btnOpen = view.findViewById<Button>(R.id.btnOpen)

        btnOk.setOnClickListener {
            val facultyId = rgFaculty.checkedRadioButtonId
            val courseId = rgCourse.checkedRadioButtonId

            if (facultyId == -1 || courseId == -1) {
                Toast.makeText(requireContext(), "Завершіть введення всіх даних!", Toast.LENGTH_SHORT).show()
            } else {
                val faculty = view.findViewById<RadioButton>(facultyId).text.toString()
                val course = view.findViewById<RadioButton>(courseId).text.toString()

                val resultText = "Факультет: $faculty\nКурс: $course\n"

                try {
                    requireContext().openFileOutput(fileName, android.content.Context.MODE_APPEND).use {
                        it.write((resultText + "\n").toByteArray())
                    }
                    Toast.makeText(requireContext(), "Дані успішно збережено", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Помилка збереження", Toast.LENGTH_SHORT).show()
                }

                val resultFragment = ResultFragment()
                val bundle = Bundle()
                bundle.putString("result_text", resultText)
                resultFragment.arguments = bundle

                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, resultFragment)
                    .addToBackStack(null)
                    .commit()
            }
        }

        btnOpen.setOnClickListener {
            val intent = Intent(requireContext(), StorageActivity::class.java)
            startActivity(intent)
        }
    }
}