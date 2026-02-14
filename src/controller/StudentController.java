package controller;

import exception.StudentException;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.dto.StudentUpdateDto;
import model.service.StudentService;
import view.StudentView;

public class StudentController {

    private final StudentView view;
    private final StudentService service;

    public StudentController(StudentView view, StudentService service) {
        this.view = view;
        this.service = service;
    }

    public void create() {
        try {
            StudentRequestDto request = view.displayStudentCreateDto();
            StudentResponseDto response = service.createStudent(request);

            System.out.println("Student created successfully!");
            view.displaySingleStudent(response);
        } catch (StudentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error occurred: " + e.getMessage());
        }
    }

    public void showAll() {
        try {
            view.displayStudentList(service.getAllStudents(0, 10));

        } catch (StudentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error occurred: " + e.getMessage());
        }
    }

    public void delete() {
        try {
            Long id = view.showIdInput();

            if (service.deleteById(id)) {
                System.out.println("Student removed successfully!");
            } else {
                System.out.println("Failed to remove student.");
            }

        } catch (StudentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error occurred: " + e.getMessage());
        }
    }

    public void update() {
        try {
            Long id = view.showIdInput();
            StudentUpdateDto updateDto = view.displayStudentUpdateDto();
            StudentResponseDto response = service.updateById(id, updateDto);

            System.out.println("Student updated successfully!");
            view.displaySingleStudent(response);

        } catch (StudentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error occurred: " + e.getMessage());
        }
    }

    public void run() {
        while (true) {
            int option = view.showMenuAndGetOption();

            switch (option) {
                case 1 -> create();
                case 2 -> showAll();
                case 3 -> delete();
                case 4 -> update();
                case 0 -> {
                    System.out.println("Exiting.....");
                    System.exit(0);
                }
            }
        }
    }

}
