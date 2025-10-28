package com.example.student_management.controller;

import com.example.student_management.entity.Student;
import com.example.student_management.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

/**
 * Classe de tests unitaires avancés pour StudentController
 * Cette classe démontre des techniques de test plus sophistiquées
 */
@SpringBootTest
@DisplayName("Tests avancés du StudentController")
class StudentControllerAdvancedTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    private Student testStudent;

    @BeforeEach
    void setUp() {
        // Initialisation d'un étudiant de test
        testStudent = new Student();
        testStudent.setId(1);
        testStudent.setNom("Dupont");
        testStudent.setPrenom("Jean");
        testStudent.setDateNaissance(new Date());
    }

    @Test
    @DisplayName("Test de sauvegarde d'un étudiant avec vérification complète")
    void testSaveStudentComplete() {
        // Arrange
        when(studentService.save(any(Student.class))).thenReturn(testStudent);

        // Act
        ResponseEntity<Student> response = studentController.save(testStudent);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());
        assertEquals("Dupont", response.getBody().getNom());
        assertEquals("Jean", response.getBody().getPrenom());

        // Vérifier que la méthode save a bien été appelée une fois
        verify(studentService, times(1)).save(any(Student.class));
    }

    @Test
    @DisplayName("Test de suppression réussie d'un étudiant")
    void testDeleteStudentSuccess() {
        // Arrange
        when(studentService.delete(1)).thenReturn(true);

        // Act
        ResponseEntity<Void> response = studentController.delete(1);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());

        // Vérifier que la méthode delete a été appelée avec le bon ID
        verify(studentService, times(1)).delete(1);
    }

    @Test
    @DisplayName("Test de suppression échouée d'un étudiant inexistant")
    void testDeleteStudentNotFound() {
        // Arrange
        when(studentService.delete(999)).thenReturn(false);

        // Act
        ResponseEntity<Void> response = studentController.delete(999);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(studentService, times(1)).delete(999);
    }

    @Test
    @DisplayName("Test de récupération de tous les étudiants avec une liste vide")
    void testFindAllStudentsEmpty() {
        // Arrange
        when(studentService.findAll()).thenReturn(List.of());

        // Act
        ResponseEntity<List<Student>> response = studentController.findAll();

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    @DisplayName("Test de récupération de tous les étudiants avec plusieurs étudiants")
    void testFindAllStudentsMultiple() {
        // Arrange
        Student student1 = new Student();
        student1.setId(1);
        student1.setNom("Martin");

        Student student2 = new Student();
        student2.setId(2);
        student2.setNom("Bernard");

        Student student3 = new Student();
        student3.setId(3);
        student3.setNom("Dubois");

        when(studentService.findAll()).thenReturn(Arrays.asList(student1, student2, student3));

        // Act
        ResponseEntity<List<Student>> response = studentController.findAll();

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(3, response.getBody().size());
        assertEquals("Martin", response.getBody().get(0).getNom());
        assertEquals("Bernard", response.getBody().get(1).getNom());
        assertEquals("Dubois", response.getBody().get(2).getNom());
    }

    @Test
    @DisplayName("Test du comptage avec zéro étudiant")
    void testCountStudentsZero() {
        // Arrange
        when(studentService.countStudents()).thenReturn(0L);

        // Act
        ResponseEntity<Long> response = studentController.countStudent();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(0L, response.getBody());
    }

    @Test
    @DisplayName("Test du comptage avec un grand nombre d'étudiants")
    void testCountStudentsLarge() {
        // Arrange
        when(studentService.countStudents()).thenReturn(1000L);

        // Act
        ResponseEntity<Long> response = studentController.countStudent();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1000L, response.getBody());
        verify(studentService, times(1)).countStudents();
    }

    @Test
    @DisplayName("Test de recherche par année avec des résultats")
    void testFindByYearWithResults() {
        // Arrange
        List<Object> yearData = Arrays.asList(
            Map.entry(2020, 15L),
            Map.entry(2021, 20L),
            Map.entry(2022, 25L)
        );

        when(studentService.findNbrStudentByYear()).thenReturn((Collection) yearData);

        // Act
        ResponseEntity<Collection<?>> response = studentController.findByYear();

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(3, response.getBody().size());
    }

    @Test
    @DisplayName("Test de sauvegarde avec des valeurs nulles")
    void testSaveStudentWithNullValues() {
        // Arrange
        Student studentWithNulls = new Student();
        studentWithNulls.setId(5);
        // nom, prenom et dateNaissance sont null

        when(studentService.save(any(Student.class))).thenReturn(studentWithNulls);

        // Act
        ResponseEntity<Student> response = studentController.save(studentWithNulls);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNull(response.getBody().getNom());
        assertNull(response.getBody().getPrenom());
    }

    @Test
    @DisplayName("Test de suppression avec différents IDs")
    void testDeleteMultipleIds() {
        // Test avec plusieurs IDs
        when(studentService.delete(1)).thenReturn(true);
        when(studentService.delete(2)).thenReturn(true);
        when(studentService.delete(3)).thenReturn(false);

        // Test ID 1
        ResponseEntity<Void> response1 = studentController.delete(1);
        assertEquals(HttpStatus.NO_CONTENT, response1.getStatusCode());

        // Test ID 2
        ResponseEntity<Void> response2 = studentController.delete(2);
        assertEquals(HttpStatus.NO_CONTENT, response2.getStatusCode());

        // Test ID 3 (non trouvé)
        ResponseEntity<Void> response3 = studentController.delete(3);
        assertEquals(HttpStatus.NOT_FOUND, response3.getStatusCode());

        // Vérifier que delete a été appelé 3 fois
        verify(studentService, times(3)).delete(anyInt());
    }
}

