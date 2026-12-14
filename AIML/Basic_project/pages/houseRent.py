import streamlit as st
import pandas as pd
import matplotlib.pyplot as plt
from config import Config

df = pd.read_excel(Config.HOUSE_RENT_FILE)
dfPrediction = pd.read_excel(Config.DATA_PREDICTION)
st.title("House Rental Dashboard")

city_count = df["City"].value_counts()
st.subheader("City-wise Available Houses")
st.bar_chart(city_count)

# create 
avg_rent = df.groupby("City")["Monthly_Rent_INR"].mean()
st.subheader("Average Rent by City")
st.bar_chart(avg_rent)

rent_by_type = df.groupby("House_Type")["Monthly_Rent_INR"].mean()
st.subheader("Average Rent by House Type")
st.line_chart(rent_by_type)

furnishing_count = df["Furnishing"].value_counts()

fig, ax = plt.subplots()

ax.pie(
    furnishing_count,
    labels=furnishing_count.index,
    autopct="%1.1f%%",
    startangle=90
)

ax.set_title("Furnishing Distribution")
st.pyplot(fig)

st.subheader("Average Rent by City")
rent_by_type1 = dfPrediction.groupby("City")["Rent"].mean()
st.line_chart(rent_by_type1)
