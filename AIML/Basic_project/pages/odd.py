import streamlit as st

st.set_page_config(
    page_title="Odd Number",
    page_icon="0️⃣",
    layout="wide"
)

if st.button("Go to Home"):
    st.switch_page("app.py")

st.title("Odd Number Page")

st.subheader("You entered an Odd Number!")

st.write("This is the Odd Number page.")


st.title("Number Counter")
number = st.text_input("Enter the number")

if number.strip():
    if number.strip().isdigit():

        if "num" not in st.session_state:
            st.session_state.num = int(number)

        col1, col2, col3 = st.columns([2, 2, 1])

        with col1:
            if st.button("⬆️"):
                st.session_state.num += 1

        with col2:
            st.subheader(f"{st.session_state.num}")

        with col3:
            if st.button("⬇️"):
                st.session_state.num -= 1
    else:
        st.error(f"Please enter the number not String {number}")
 



