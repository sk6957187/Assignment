
import streamlit as st

st.set_page_config(
    page_title="Even Number",
    page_icon="🟢",
    layout="wide"
)

st.title("Even Number Page")

st.success("You entered an Even Number!")

st.write("This is the Even Number page.")

if st.button("Go to Home"):
    st.switch_page("app.py")
