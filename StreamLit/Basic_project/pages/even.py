import streamlit as st
import pandas as pd
from config import Config

st.set_page_config(
    page_title="Even Number",
    page_icon="🐯",
    layout="wide"
)

st.title("Even Number Page")

if st.button("Go to Home"):
    st.switch_page("app.py")

st.success("You entered an Even Number!")

st.write("This is the Even Number page.")
# print("King: {Config.BASE_DIR}")
# print(Config.HOUSE_RENT_FILE.exists())

if st.button("Rent Details"):
    st.switch_page("pages/houseRent.py")

house_df = pd.read_excel(Config.HOUSE_RENT_FILE)
st.subheader("House Rent")

# st.dataframe(house_df)
st.table(house_df)

