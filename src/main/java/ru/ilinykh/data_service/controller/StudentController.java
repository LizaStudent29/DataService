package ru.ilinykh.data_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import ru.ilinykh.dataservice.api.StudentDataApi;
import ru.ilinykh.dataservice.model.StudentDataCreateRequest;
import ru.ilinykh.dataservice.model.StudentDataResponse;

import ru.ilinykh.data_service.data.Student;
import ru.ilinykh.data_service.data.StudentRepository;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class StudentController implements StudentDataApi {

    private final StudentRepository studentRepository;

    @Override
    public ResponseEntity<StudentDataResponse> createStudentDataInData(
            @Valid @RequestBody StudentDataCreateRequest request) {

        Student student = new Student();
        student.setName(request.getFullName());
        student.setPassport(request.getPassport());
        student = studentRepository.save(student);

        StudentDataResponse response = new StudentDataResponse();
        response.setId(student.getId());
        response.setFullName(student.getName());
        response.setPassport(student.getPassport());

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<StudentDataResponse> getStudentDataByIdFromData(Long id) {
        // Ищем студента по ID
        Optional<Student> studentOptional = studentRepository.findById(id);

        if (studentOptional.isEmpty()) {
            // Если не нашли — возвращаем 404
            return ResponseEntity.notFound().build();
        }

        Student student = studentOptional.get();

        // Формируем ответ
        StudentDataResponse response = new StudentDataResponse();
        response.setId(student.getId());
        response.setFullName(student.getName());
        response.setPassport(student.getPassport());

        return ResponseEntity.ok(response);
    }
}



