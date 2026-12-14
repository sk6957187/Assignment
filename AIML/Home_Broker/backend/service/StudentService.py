
from backend.model.student import Student


class StudentService:

    def __init__(self):
        self.students = []

    def add_student(self, student_id, name, age, course):

        student = Student(student_id, name, age, course)

        self.students.append(student)

        return student.to_dict()

    def get_all_students(self):

        return [
            student.to_dict()
            for student in self.students
        ]

    def get_student_by_id(self, student_id):

        for student in self.students:
            if student.student_id == student_id:
                return student.to_dict()

        return None

    def delete_student(self, student_id):

        for student in self.students:
            if student.student_id == student_id:
                self.students.remove(student)
                return True

        return False
