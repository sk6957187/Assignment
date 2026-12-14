import sys
from pathlib import Path

ROOT_DIR = Path(__file__).resolve().parent.parent

sys.path.insert(0, str(ROOT_DIR))


import streamlit as st
import pandas as pd

from backend.controller.StudentController import StudentController

st.set_page_config(
    page_title="Student Management",
    page_icon="🎓",
    layout="wide"
)

if "controller" not in st.session_state:
    st.session_state.controller = StudentController()

controller = st.session_state.controller

st.title("Student Management System")

with st.form("student_form"):

    student_id = st.number_input("Student ID", min_value=1)
    name = st.text_input("Student Name")
    age = st.number_input("Age", min_value=1)
    course = st.text_input("Course")

    submit = st.form_submit_button("Add Student")

    if submit:
        if name and course:
            result = controller.add_student(
                int(student_id), name, int(age), course
            )
            st.success("Student added successfully!")
        else:
            st.error("Please enter all details.")

st.subheader("All Students")

students = controller.get_all_students()

if students:
    st.dataframe(students, width='stretch')
else:
    st.info("No students found.")

