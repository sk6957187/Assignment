import streamlit as st
import pandas as pd
import numpy as np

st.set_page_config(
    page_title = "Home",
    page_icon="asset/favicon.ico",
    layout = "wide"
)

# home_page = st.Page(
#     "pages/home.py",
#     title="Home",
#     icon="🏠"
# )

odd_page = st.Page(
    "pages/odd.py",
    title="Odd Number",
    icon="🔴"
)

even_page = st.Page(
    "pages/even.py",
    title="Even Number",
    icon="🟢"
)

houseRent = st.Page(
    "pages/houseRent.py",
    title = "House Rent",
    icon= "🏠"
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


def check_number():
    number = st.session_state.number

    if number % 2 != 0:
        st.switch_page("pages/odd.py")
    else:
        st.switch_page("pages/even.py")
st.number_input(
    label="Enter a number",
    step=1,
    key="number",
    on_change=check_number
)


with st.container(key="king_button"):
    st.button("King")

df = pd.DataFrame({
  'first column': [1, 2, 3, 4],
  'second column': [10, 20, 30, 40]
})
df
# st.table(df)
new_location = pd.DataFrame({
    'lat': [25.214865065923217],
    'lon': [85.59900540179076]
})
map_data = pd.DataFrame(
    np.random.randn(1000, 2) / [2, 2] + [25.60, 85.14],
    columns=['lat', 'lon'])
map_data = pd.concat([map_data, new_location], ignore_index=True)
map_data
st.map(map_data)