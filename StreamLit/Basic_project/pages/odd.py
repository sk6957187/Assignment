
import streamlit as st

st.set_page_config(
    page_title="Odd Number",
    page_icon="🔴",
    layout="wide"
)

st.title("Odd Number Page")

st.success("You entered an Odd Number!")

st.write("This is the Odd Number page.")

if st.button("Go to Home"):
    st.switch_page("app.py")
