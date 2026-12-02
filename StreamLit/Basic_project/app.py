import streamlit as st
st.set_page_config(
    page_title = "My First Page",
    layout = "wide"
)


def load_css(file_name):
    with open(file_name) as f:
        st.markdown(
            f"<style>{f.read()}</style>",
            unsafe_allow_html=True
        )
load_css("app.css")

st.title("Welcome to my 1st Stremlit page.")

name = st.text_input(
    "Name",
    placeholder="Enter your name"
)
# name = st.text_input(
#     label="",
#     placeholder="Enter your name"
# )

with st.container(key="submit_button"):
    if st.button("Submit"):
        st.success(f"Welcome, {name}!")

with st.container(key="king_button"):
    st.button("King")